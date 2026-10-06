<x-layouts.app>
    <div class="py-8 px-4 sm:px-6 lg:px-8 max-w-7xl mx-auto text-zinc-100">
        {{-- Encabezado --}}
        <div class="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4 mb-8">
            <div>
                <h1 class="text-3xl font-bold tracking-tight text-white">Cargos</h1>
                <p class="text-sm text-zinc-400 mt-1">Gestiona los cargos del proceso electoral.</p>
            </div>
            <a href="{{ route('cargos.create') }}" 
               class="inline-flex items-center gap-2 px-4 py-2 bg-white text-zinc-900 hover:bg-zinc-200 text-sm font-semibold rounded-lg shadow-sm transition-colors">
                <svg class="size-4" fill="none" viewBox="0 0 24 24" stroke-width="2.5" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M12 4.5v15m7.5-7.5h-15" />
                </svg>
                Nuevo cargo
            </a>
        </div>

        @if (session('status'))
            <div class="mb-6 rounded-lg bg-emerald-950/50 border border-emerald-500/30 p-4 text-sm text-emerald-400">
                {{ session('status') }}
            </div>
        @endif

        {{-- Tabla idéntica a Candidatos --}}
        <div class="rounded-xl border border-zinc-800 bg-[#18181b]/50 overflow-hidden shadow-2xl">
            <div class="overflow-x-auto">
                <table class="w-full text-left text-sm text-zinc-300">
                    <thead class="border-b border-zinc-800 bg-transparent text-sm font-semibold text-zinc-300">
                        <tr>
                            <th scope="col" class="py-5 px-6 w-16 text-zinc-400 font-normal">#</th>
                            <th scope="col" class="py-5 px-6">Cargo</th>
                            <th scope="col" class="py-5 px-6">Descripción</th>
                            <th scope="col" class="py-5 px-6 text-right">Acciones</th>
                        </tr>
                    </thead>
                    <tbody class="divide-y divide-zinc-800/60">
                        @forelse ($cargos as $cargo)
                            @php
                                $badgeColor = match ($cargo->nombre) {
                                    'Rector' => 'bg-indigo-950/80 text-indigo-300 border-indigo-700/50',
                                    'Vicerector', 'Vicerrector' => 'bg-sky-950/80 text-sky-300 border-sky-700/50',
                                    'Decano' => 'bg-emerald-950/80 text-emerald-300 border-emerald-700/50',
                                    'Director Carrera', 'Director de Carrera' => 'bg-amber-950/80 text-amber-300 border-amber-700/50',
                                    default => 'bg-zinc-800 text-zinc-300 border-zinc-700',
                                };
                            @endphp
                            <tr class="hover:bg-zinc-800/30 transition-colors">
                                <td class="py-5 px-6 text-zinc-400 font-medium">
                                    {{ $cargo->id }}
                                </td>
                                <td class="py-5 px-6 whitespace-nowrap">
                                    <span class="inline-flex items-center px-3 py-1 rounded-md text-xs font-medium border {{ $badgeColor }}">
                                        {{ $cargo->nombre }}
                                    </span>
                                </td>
                                <td class="py-5 px-6 text-zinc-300">
                                    {{ $cargo->descripcion ?? '—' }}
                                </td>
                                <td class="py-5 px-6 text-right whitespace-nowrap">
                                    <div class="inline-flex items-center gap-3">
                                        {{-- Ver --}}
                                        <a href="{{ route('cargos.show', $cargo) }}" class="text-zinc-400 hover:text-white transition-colors" title="Ver">
                                            <svg class="size-5" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor">
                                                <path stroke-linecap="round" stroke-linejoin="round" d="M2.036 12.322a1.012 1.012 0 0 1 0-.639C3.423 7.51 7.36 4.5 12 4.5c4.638 0 8.573 3.007 9.963 7.178.07.207.07.431 0 .639C20.577 16.49 16.64 19.5 12 19.5c-4.638 0-8.573-3.007-9.963-7.178Z" />
                                                <path stroke-linecap="round" stroke-linejoin="round" d="M15 12a3 3 0 1 1-6 0 3 3 0 0 1 6 0Z" />
                                            </svg>
                                        </a>

                                        {{-- Editar --}}
                                        <a href="{{ route('cargos.edit', $cargo) }}" class="text-zinc-400 hover:text-white transition-colors" title="Editar">
                                            <svg class="size-5" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor">
                                                <path stroke-linecap="round" stroke-linejoin="round" d="m16.862 4.487 1.687-1.688a1.875 1.875 0 1 1 2.652 2.652L10.582 16.07a4.5 4.5 0 0 1-1.897 1.13L6 18l.8-2.685a4.5 4.5 0 0 1 1.13-1.897l8.932-8.931Zm0 0L19.5 7.125M18 14v4.75A2.25 2.25 0 0 1 15.75 21H5.25A2.25 2.25 0 0 1 3 18.75V8.25A2.25 2.25 0 0 1 5.25 6H10" />
                                            </svg>
                                        </a>

                                        {{-- Eliminar --}}
                                        <form action="{{ route('cargos.destroy', $cargo) }}" method="POST" class="inline" onsubmit="return confirm('¿Eliminar este cargo?')">
                                            @csrf
                                            @method('DELETE')
                                            <button type="submit" class="text-red-500 hover:text-red-400 transition-colors" title="Eliminar">
                                                <svg class="size-5" fill="none" viewBox="0 0 24 24" stroke-width="1.5" stroke="currentColor">
                                                    <path stroke-linecap="round" stroke-linejoin="round" d="m14.74 9-.346 9m-4.788 0L9.26 9m9.968-3.21c.342.052.682.107 1.022.166m-1.022-.165L18.16 19.673a2.25 2.25 0 0 1-2.244 2.077H8.084a2.25 2.25 0 0 1-2.244-2.077L4.772 5.79m14.456 0a48.108 48.108 0 0 0-3.478-.397m-12 .562c.34-.059.68-.114 1.022-.165m0 0a48.11 48.11 0 0 1 3.478-.397m7.5 0v-.916c0-1.18-.91-2.164-2.09-2.201a51.964 51.964 0 0 0-3.32 0c-1.18.037-2.09 1.022-2.09 2.201v.916m7.5 0a48.667 48.667 0 0 0-7.5 0" />
                                                </svg>
                                            </button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        @empty
                            <tr>
                                <td colspan="4" class="py-8 text-center text-zinc-500">No hay cargos registrados.</td>
                            </tr>
                        @endforelse
                    </tbody>
                </table>
            </div>

            @if ($cargos->hasPages())
                <div class="border-t border-zinc-800 p-4">
                    {{ $cargos->links() }}
                </div>
            @endif
        </div>
    </div>
</x-layouts.app>