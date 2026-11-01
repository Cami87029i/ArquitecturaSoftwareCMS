<?php

namespace App\Services;

use Illuminate\Support\Facades\Http;

class RestaurantsClient
{
    private string $baseUrl;

    public function __construct() { $this->baseUrl = rtrim((string) config('delivery.restaurants_url'), '/'); }

    private function get(string $path, string $bearer): ?array
    {
        $response = Http::withHeaders(['Authorization' => $bearer])->acceptJson()->timeout(5)->get($this->baseUrl.$path);
        if ($response->status() === 404) return null;
        $response->throw();
        return $response->json();
    }

    public function restaurant(int $id, string $bearer): ?array { return $this->get("/restaurants/$id", $bearer); }
    public function dish(int $id, string $bearer): ?array { return $this->get("/dishes/$id", $bearer); }
}
