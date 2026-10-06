<x-layouts.app>
    <div class="py-8 px-4 sm:px-6 lg:px-8 max-w-4xl mx-auto text-zinc-100">
        <div class="flex items-center gap-2 mb-6 text-sm text-zinc-400">
            <a href="{{ route('electores.index') }}" class="inline-flex items-center gap-1.5 font-medium hover:text-white transition-colors">
                <svg class="size-4" fill="none" viewBox="0 0 24 24" stroke-width="2" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M10.5 19.5 3 12m0 0 7.5-7.5M3 12h18" />
                </svg>
                Volver al listado
            </a>
            <span>·</span>
            <span>Elecciones App en Laravel</span>
        </div>

        <div class="mb-8">
            <h1 class="text-3xl font-bold tracking-tight text-white">Editar elector</h1>
            <p class="text-sm text-zinc-400 mt-1">Actualiza los datos del grupo {{ $elector->nombre }}.</p>
        </div>

        <div class="rounded-xl border border-zinc-800 bg-zinc-900/60 backdrop-blur p-6 sm:p-8 shadow-xl">
            <form action="{{ route('electores.update', $elector) }}" method="POST">
                @method('PUT')
                @include('electores._form')

                <div class="mt-8 flex items-center justify-end gap-4">
                    <a href="{{ route('electores.index') }}" class="text-sm font-semibold text-zinc-300 hover:text-white transition-colors">
                        Cancelar
                    </a>
                    <button type="submit" 
                            class="inline-flex items-center gap-2 px-5 py-2.5 bg-white text-zinc-950 font-semibold text-sm rounded-lg hover:bg-zinc-200 transition-colors shadow-sm">
                        <svg class="size-4" fill="none" viewBox="0 0 24 24" stroke-width="2.5" stroke="currentColor">
                            <path stroke-linecap="round" stroke-linejoin="round" d="m4.5 12.75 6 6 9-13.5" />
                        </svg>
                        Guardar cambios
                    </button>
                </div>
            </form>
        </div>
    </div>
</x-layouts.app>