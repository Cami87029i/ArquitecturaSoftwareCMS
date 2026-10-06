<?php

namespace App\Http\Requests;

use Illuminate\Foundation\Http\FormRequest;
use Illuminate\Validation\Rule;

class CargoRequest extends FormRequest
{
    public function authorize(): bool
    {
        return true;
    }

    public function rules(): array
    {
        $cargoId = $this->route('cargo')?->id;

        return [
            'nombre'      => ['required', 'string', 'max:100', Rule::unique('cargos', 'nombre')->ignore($cargoId)],
            'descripcion' => ['nullable', 'string', 'max:255'],
        ];
    }

    public function messages(): array
    {
        return [
            'nombre.required' => 'El nombre del cargo es obligatorio.',
            'nombre.unique'   => 'Este cargo ya se encuentra registrado.',
        ];
    }
}