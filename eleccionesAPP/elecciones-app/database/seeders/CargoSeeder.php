<?php

namespace Database\Seeders;

use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;
use App\Models\Cargo;
class CargoSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        Cargo::create(["nombre"=>"Rector"]);
        Cargo::create(["nombre"=>"Vicerector"]);
        Cargo::create(["nombre"=>"Director de Carrera"]);
    }
}
