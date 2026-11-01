<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;
use Symfony\Component\HttpFoundation\Response;

class VerifyJwt
{
    public function handle(Request $request, Closure $next): Response
    {
        $header = (string) $request->header('Authorization', '');
        if (! str_starts_with($header, 'Bearer ')) {
            return response()->json(['auth' => false, 'message' => 'Token no proporcionado'], 401);
        }

        $payload = $this->decode(substr($header, 7));
        if ($payload === null) {
            return response()->json(['auth' => false, 'message' => 'Token invalido o expirado'], 401);
        }

        $request->attributes->set('auth_user', $payload);
        return $next($request);
    }

    private function decode(string $token): ?array
    {
        $parts = explode('.', $token);
        if (count($parts) !== 3) return null;
        [$header64, $payload64, $signature64] = $parts;
        $header = json_decode($this->decodePart($header64), true);
        if (!is_array($header) || ($header['alg'] ?? null) !== 'HS256') return null;

        $signature = $this->decodePart($signature64);
        $expected = hash_hmac('sha256', "$header64.$payload64", (string) config('delivery.jwt_secret'), true);
        if ($signature === '' || !hash_equals($expected, $signature)) return null;

        $payload = json_decode($this->decodePart($payload64), true);
        if (!is_array($payload) || empty($payload['id']) || empty($payload['role'])) return null;
        if (isset($payload['exp']) && (!is_numeric($payload['exp']) || (int) $payload['exp'] < time())) return null;
        return $payload;
    }

    private function decodePart(string $part): string
    {
        $decoded = base64_decode(strtr($part, '-_', '+/').str_repeat('=', (4 - strlen($part) % 4) % 4), true);
        return $decoded === false ? '' : $decoded;
    }
}
