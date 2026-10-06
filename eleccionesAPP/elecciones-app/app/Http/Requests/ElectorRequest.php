<?php

namespace App\Http\Requests;

use Illuminate\Foundation\Http\FormRequest;
use Illuminate\Validation\Rule;

class ElectorRequest extends FormRequest
{
    public function authorize(): bool
    {
        return true;
    }

    public function rules(): array
    {
        $electorId = $this->route('electore')?->id;

        return [
            'nombre'      => ['required', 'string', 'max:100', Rule::unique('electores', 'nombre')->ignore($electorId)],
            'descripcion' => ['nullable', 'string', 'max:255'],
        ];
    }

    public function messages(): array
    {
        return [
            'nombre.required' => 'El nombre del grupo de electores es obligatorio.',
            'nombre.unique'   => 'Este grupo de electores ya se encuentra registrado.',
        ];
    }
}