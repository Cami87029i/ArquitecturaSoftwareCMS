<x-layouts.app>
    <div class="py-12 max-w-4xl mx-auto sm:px-6 lg:px-8">
        <div class="bg-white dark:bg-gray-800 shadow-sm sm:rounded-lg p-6">
            <div class="flex justify-between items-center mb-4">
                <h2 class="text-2xl font-bold text-gray-900 dark:text-white">{{ $elector->nombre }}</h2>
                <div class="space-x-2">
                    <a href="{{ route('electores.edit', $elector) }}" class="bg-yellow-500 hover:bg-yellow-600 text-white px-3 py-1.5 rounded-md text-sm">Editar</a>
                    <a href="{{ route('electores.index') }}" class="bg-gray-500 hover:bg-gray-600 text-white px-3 py-1.5 rounded-md text-sm">Volver</a>
                </div>
            </div>
            <p class="text-gray-700 dark:text-gray-300"><strong>Descripción:</strong> {{ $elector->descripcion ?? 'Sin descripción' }}</p>
            <p class="text-xs text-gray-400 mt-4">Registrado: {{ $elector->created_at?->format('d/m/Y H:i') }}</p>
        </div>
    </div>
</x-layouts.app>