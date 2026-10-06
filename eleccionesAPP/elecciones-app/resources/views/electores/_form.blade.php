@csrf
<div class="space-y-6">
    <div>
        <label for="nombre" class="block text-sm font-semibold text-zinc-200 mb-2">Tipo de Elector</label>
        <input type="text" name="nombre" id="nombre"
               value="{{ old('nombre', $elector->nombre ?? '') }}"
               class="w-full rounded-lg border border-zinc-700/80 bg-zinc-800/60 px-4 py-2.5 text-sm text-zinc-100 placeholder-zinc-500 focus:border-zinc-500 focus:outline-none focus:ring-1 focus:ring-zinc-500 transition-colors"
               placeholder="Ej. Estudiantes, Docentes, Administrativos"
               required>
        @error('nombre')
            <p class="mt-2 text-xs text-rose-500">{{ $message }}</p>
        @enderror
    </div>

    <div>
        <label for="descripcion" class="block text-sm font-semibold text-zinc-200 mb-2">Descripción (Opcional)</label>
        <textarea name="descripcion" id="descripcion" rows="4"
                  class="w-full rounded-lg border border-zinc-700/80 bg-zinc-800/60 px-4 py-2.5 text-sm text-zinc-100 placeholder-zinc-500 focus:border-zinc-500 focus:outline-none focus:ring-1 focus:ring-zinc-500 transition-colors"
                  placeholder="Detalles sobre este padrón o grupo de electores...">{{ old('descripcion', $elector->descripcion ?? '') }}</textarea>
        @error('descripcion')
            <p class="mt-2 text-xs text-rose-500">{{ $message }}</p>
        @enderror
    </div>
</div>