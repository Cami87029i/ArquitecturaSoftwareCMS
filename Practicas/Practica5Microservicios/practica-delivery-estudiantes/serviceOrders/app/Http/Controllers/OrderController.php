<?php

namespace App\Http\Controllers;

use App\Models\Order;
use App\Services\RestaurantsClient;
use Illuminate\Http\JsonResponse;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;
use Illuminate\Validation\Rule;
use Throwable;

class OrderController extends Controller
{
    public function __construct(private RestaurantsClient $restaurants) {}

    public function index(Request $request): JsonResponse
    {
        $user = $request->attributes->get('auth_user');
        $query = Order::with('items')->orderByDesc('created_at');
        if ($user['role'] === 'cliente') $query->where('user_id', $user['id']);
        if ($request->filled('status')) $query->where('status', $request->query('status'));
        return response()->json($query->get());
    }

    public function show(Request $request, int $id): JsonResponse
    {
        $order = Order::with('items')->find($id);
        if (!$order) return response()->json(['message' => 'Pedido no encontrado'], 404);
        $user = $request->attributes->get('auth_user');
        if ($user['role'] === 'cliente' && $order->user_id !== $user['id']) {
            return response()->json(['message' => 'Este pedido no es suyo'], 403);
        }
        return response()->json($order);
    }

    public function store(Request $request): JsonResponse
    {
        $user = $request->attributes->get('auth_user');
        $data = $request->validate([
            'restaurant_id' => ['required', 'integer', 'min:1'],
            'delivery_address' => ['required', 'string', 'max:200'],
            'notes' => ['nullable', 'string', 'max:255'],
            'items' => ['required', 'array', 'min:1'],
            'items.*.dish_id' => ['required', 'integer', 'min:1'],
            'items.*.quantity' => ['required', 'integer', 'min:1', 'max:50'],
        ]);
        $bearer = (string) $request->header('Authorization');

        try {
            $restaurant = $this->restaurants->restaurant((int) $data['restaurant_id'], $bearer);
            if (!$restaurant) return response()->json(['message' => 'El restaurante no existe'], 422);
            if (!(bool) $restaurant['active']) return response()->json(['message' => 'El restaurante no esta activo'], 422);

            $items = [];
            $total = 0.0;
            foreach ($data['items'] as $line) {
                $dish = $this->restaurants->dish((int) $line['dish_id'], $bearer);
                if (!$dish) return response()->json(['message' => "El plato {$line['dish_id']} no existe"], 422);
                if ((int) $dish['restaurant_id'] !== (int) $data['restaurant_id']) {
                    return response()->json(['message' => "El plato '{$dish['name']}' no pertenece a este restaurante"], 422);
                }
                if (!(bool) $dish['available'] || !(bool) $dish['restaurant_active']) {
                    return response()->json(['message' => "El plato '{$dish['name']}' no esta disponible"], 422);
                }
                $unitPrice = (float) $dish['price'];
                $subtotal = round($unitPrice * (int) $line['quantity'], 2);
                $total += $subtotal;
                $items[] = [
                    'dish_id' => (int) $dish['id'], 'dish_name' => $dish['name'],
                    'unit_price' => $unitPrice, 'quantity' => (int) $line['quantity'], 'subtotal' => $subtotal,
                ];
            }
        } catch (Throwable $e) {
            report($e);
            return response()->json(['message' => 'El servicio restaurants no esta disponible'], 502);
        }

        $order = DB::transaction(function () use ($data, $user, $restaurant, $items, $total) {
            $order = Order::create([
                'user_id' => $user['id'], 'user_name' => $user['name'] ?? 'cliente',
                'restaurant_id' => (int) $restaurant['id'], 'restaurant_name' => $restaurant['name'],
                'delivery_address' => $data['delivery_address'], 'notes' => $data['notes'] ?? null,
                'status' => 'pendiente', 'total' => $total,
            ]);
            $order->items()->createMany($items);
            return $order->load('items');
        });

        return response()->json($order, 201);
    }

    public function updateStatus(Request $request, int $id): JsonResponse
    {
        $user = $request->attributes->get('auth_user');
        $statuses = config('delivery.statuses');
        $data = $request->validate(['status' => ['required', Rule::in($statuses)]]);
        $newStatus = $data['status'];
        $order = Order::with('items')->find($id);
        if (!$order) return response()->json(['message' => 'Pedido no encontrado'], 404);
        if (in_array($order->status, ['entregado', 'cancelado'], true)) {
            return response()->json(['message' => "El pedido ya esta {$order->status}"], 409);
        }

        if ($user['role'] === 'cliente') {
            if ($newStatus !== 'cancelado' || $order->user_id !== $user['id'] || $order->status !== 'pendiente') {
                return response()->json(['message' => 'Solo puede cancelar sus pedidos pendientes'], 403);
            }
        } elseif ($user['role'] === 'admin') {
            if (!in_array($newStatus, ['confirmado', 'en_preparacion', 'en_camino', 'entregado', 'cancelado'], true)) {
                return response()->json(['message' => 'Estado no permitido para admin'], 403);
            }
        } elseif ($user['role'] === 'repartidor') {
            if (!in_array($newStatus, ['en_camino', 'entregado'], true)) {
                return response()->json(['message' => 'El repartidor solo puede marcar en_camino o entregado'], 403);
            }
        } else {
            return response()->json(['message' => 'Rol no autorizado'], 403);
        }

        // deliveries puede reenviar en_camino al pasar de recogido a en_camino.
        // Hacer la sincronizacion idempotente evita un falso conflicto en la segunda llamada.
        if ($newStatus === $order->status) return response()->json($order);

        if ($newStatus !== 'cancelado') {
            $currentIndex = array_search($order->status, $statuses, true);
            $newIndex = array_search($newStatus, $statuses, true);
            if ($newIndex !== $currentIndex + 1) {
                return response()->json(['message' => "Transicion no permitida: {$order->status} -> {$newStatus}"], 409);
            }
        }

        $order->update(['status' => $newStatus]);
        return response()->json($order->fresh()->load('items'));
    }

    public function destroy(Request $request, int $id): JsonResponse
    {
        $user = $request->attributes->get('auth_user');
        if ($user['role'] !== 'admin') return response()->json(['message' => 'Se requiere rol: admin'], 403);
        $order = Order::find($id);
        if (!$order) return response()->json(['message' => 'Pedido no encontrado'], 404);
        $order->delete();
        return response()->json(['success' => true, 'message' => 'Pedido eliminado', 'id' => $id]);
    }
}
