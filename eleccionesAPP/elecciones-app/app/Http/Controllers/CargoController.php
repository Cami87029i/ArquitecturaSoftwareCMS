<?php

namespace App\Http\Controllers;

use App\Http\Requests\CargoRequest;
use App\Models\Cargo;
use Illuminate\Http\RedirectResponse;
use Illuminate\View\View;

class CargoController extends Controller
{
    public function index(): View
    {
        $cargos = Cargo::latest()->paginate(10);
        return view('cargos.index', compact('cargos'));
    }

    public function create(): View
    {
        return view('cargos.create', ['cargo' => new Cargo()]);
    }

    public function store(CargoRequest $request): RedirectResponse
    {
        $cargo = Cargo::create($request->validated());

        return redirect()
            ->route('cargos.index')
            ->with('status', "Cargo '{$cargo->nombre}' registrado exitosamente.");
    }

    public function show(Cargo $cargo): View
    {
        return view('cargos.show', compact('cargo'));
    }

    public function edit(Cargo $cargo): View
    {
        return view('cargos.edit', compact('cargo'));
    }

    public function update(CargoRequest $request, Cargo $cargo): RedirectResponse
    {
        $cargo->update($request->validated());

        return redirect()
            ->route('cargos.index')
            ->with('status', "Cargo '{$cargo->nombre}' actualizado con éxito.");
    }

    public function destroy(Cargo $cargo): RedirectResponse
    {
        $nombre = $cargo->nombre;
        $cargo->delete();

        return redirect()
            ->route('cargos.index')
            ->with('status', "Cargo '{$nombre}' eliminado.");
    }
}