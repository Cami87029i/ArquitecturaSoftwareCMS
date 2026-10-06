@csrf
<div class="space-y-6">
    <div>
        <label for="nombre" class="block text-sm font-semibold text-zinc-200 mb-2">Nombre del Cargo</label>
        <input type="text" name="nombre" id="nombre"
               value="{{ old('nombre', $cargo->nombre ?? '') }}"
               class="w-full rounded-lg border border-zinc-700/80 bg-zinc-800/60 px-4 py-2.5 text-sm text-zinc-100 placeholder-zinc-500 focus:border-zinc-500 focus:outline-none focus:ring-1 focus:ring-zinc-500 transition-colors"
               placeholder="Ej. Rector, Decano, etc."
               required>
        @error('nombre')
            <p class="mt-2 text-xs text-rose-500">{{ $message }}</p>
        @enderror
    </div>

    <div>
        <label for="descripcion" class="block text-sm font-semibold text-zinc-200 mb-2">Descripción (Opcional)</label>
        <textarea name="descripcion" id="descripcion" rows="4"
                  class="w-full rounded-lg border border-zinc-700/80 bg-zinc-800/60 px-4 py-2.5 text-sm text-zinc-100 placeholder-zinc-500 focus:border-zinc-500 focus:outline-none focus:ring-1 focus:ring-zinc-500 transition-colors"
                  placeholder="Descripción de las funciones del cargo...">{{ old('descripcion', $cargo->descripcion ?? '') }}</textarea>
        @error('descripcion')
            <p class="mt-2 text-xs text-rose-500">{{ $message }}</p>
        @enderror
    </div>
</div>