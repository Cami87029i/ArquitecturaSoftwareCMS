<?php

namespace App\Http\Controllers;

use App\Http\Requests\ElectorRequest;
use App\Models\Elector;
use Illuminate\Http\RedirectResponse;
use Illuminate\View\View;

class ElectorController extends Controller
{
    public function index(): View
    {
        $electores = Elector::latest()->paginate(10);
        return view('electores.index', compact('electores'));
    }

    public function create(): View
    {
        return view('electores.create', ['elector' => new Elector()]);
    }

    public function store(ElectorRequest $request): RedirectResponse
    {
        $elector = Elector::create($request->validated());

        return redirect()
            ->route('electores.index')
            ->with('status', "Tipo de electores '{$elector->nombre}' registrado exitosamente.");
    }

    public function show(Elector $electore): View
    {
        return view('electores.show', ['elector' => $electore]);
    }

    public function edit(Elector $electore): View
    {
        return view('electores.edit', ['elector' => $electore]);
    }

    public function update(ElectorRequest $request, Elector $electore): RedirectResponse
    {
        $electore->update($request->validated());

        return redirect()
            ->route('electores.index')
            ->with('status', "Tipo de electores '{$electore->nombre}' actualizado.");
    }

    public function destroy(Elector $electore): RedirectResponse
    {
        $nombre = $electore->nombre;
        $electore->delete();

        return redirect()
            ->route('electores.index')
            ->with('status', "Tipo de electores '{$nombre}' eliminado.");
    }
}