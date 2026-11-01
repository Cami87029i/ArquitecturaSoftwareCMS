# Informe base - Delivery Sucre

## Arquitectura

Nginx es la única entrada pública (`localhost:80`) y envía cada prefijo al contenedor correspondiente. Users (Node/Express) es dueño de MongoDB `bd_usuarios`; Restaurants (Node/Express) de MySQL `bd_restaurantes`; Orders (Laravel 12) de PostgreSQL `bd_pedidos`; Deliveries (Node/Express) de PostgreSQL `bd_entregas`. Los servicios comparten un secreto JWT. Orders consulta a Restaurants para validar restaurante y platos y obtener precios. Deliveries consulta y actualiza Orders reenviando el token.

```mermaid
flowchart LR
  C[Cliente / Postman] --> N[Nginx :80]
  N --> U[Users :3001]
  U --> M[(MongoDB bd_usuarios)]
  N --> R[Restaurants :3002]
  R --> S[(MySQL bd_restaurantes)]
  N --> O[Orders :8000]
  O -->|consulta precios| R
  O --> P[(PostgreSQL bd_pedidos)]
  N --> D[Deliveries :3004]
  D -->|consulta / sincroniza estados| O
  D --> E[(PostgreSQL bd_entregas)]
```

## Observaciones de la práctica

1. Los puertos publicados de los microservicios permiten depurar desde el host. Si se quitan, el cliente externo solo llega por Nginx, pero los contenedores siguen comunicándose por la red `appnet` y el DNS de Compose.
2. Para volver a ejecutar los scripts de inicialización se debe borrar el volumen con `docker compose down -v` y volver a levantar el stack. Esto elimina los datos persistentes de MySQL, MongoDB y PostgreSQL, incluidos usuarios registrados y pedidos.
3. El esquema conserva el hash para autenticar, pero el `toJSON` lo quita de todas las respuestas. Centralizarlo en el modelo evita olvidos en nuevas rutas y reduce el riesgo de filtrar hashes.
4. `user_id` y `restaurant_id` son referencias entre servicios, no claves foráneas. Se copian los nombres como fotografía del momento del pedido, permitiendo que Orders no consulte joins en bases ajenas. Si luego cambia o se elimina el nombre original, la copia puede quedar desactualizada; esa inconsistencia se acepta y se gestiona como dato histórico.
5. Si Restaurants no responde, el cliente HTTP de Laravel lanza una excepción y Orders responde `502`, porque no puede validar catálogo ni precio. En producción se añadirían reintentos limitados con espera creciente, circuit breaker y una caché de precios con política de expiración e invalidación.

## Casos C.1 y C.2 que se deben evidenciar

- Crear un pedido con dos Mondongos (45 cada uno) y un Pastel de choclo (25): total esperado `115.00`; `unit_price` queda guardado como fotografía del precio.
- Verificar 422 al usar un plato de otro restaurante, 403 si el cliente cambia el estado, y 409 al intentar retroceder.
- Asignar el pedido preparado; avanzar la entrega a `recogido`, `en_camino` y `entregado`. `orderSync.ok` debe ser `true` y Orders debe terminar en `entregado`.
- Para CORS: enviar `OPTIONS /api/v1/login` con `Origin` y `Access-Control-Request-Method`; revisar 204 y cabeceras `Access-Control-Allow-*`.
- Para el límite de login: repetir la solicitud desde Postman Runner; las peticiones que excedan la tasa configurada deben recibir 429.

## Preguntas de análisis C.4

1. **Cambio de precio:** `GET /orders/:id` conserva el precio que tenía el plato cuando se creó el pedido, porque `order_items.unit_price` es una fotografía histórica. El total y el comprobante no cambian retroactivamente.
2. **Falla de Orders durante la entrega:** Deliveries podría guardar su cambio local y no sincronizar el pedido, dejando estados distintos. Una solución es Outbox: guardar el cambio y un evento pendiente en una misma transacción, publicar/reintentar hasta recibir confirmación y hacer al consumidor idempotente. Una Saga también puede compensar el cambio de entrega si Orders no acepta la transición.
3. **Validación JWT:** validarlo en cada microservicio mantiene las reglas cerca de los datos y protege incluso llamadas internas directas, pero distribuye el secreto y el código de validación. Validarlo solo en Nginx simplifica servicios y centraliza políticas, pero convierte el gateway en punto crítico y exige impedir el acceso directo o falsificado a servicios internos.
4. **Dos bases en un PostgreSQL:** se cumple la propiedad lógica de base por servicio si cada servicio es dueño exclusivo de su base y no comparte tablas. Un solo contenedor reduce recursos y operación; dos contenedores separan mejor fallos, actualizaciones, credenciales y escalado.
5. **Consumo de memoria:** no se inventan cifras. Al ejecutar el stack, registrar `docker stats --no-stream` para los cuatro servicios y adjuntar captura. Es esperable que Laravel/PHP tenga mayor consumo base que un servicio Node pequeño por el framework y su runtime; el resultado medido depende de las solicitudes y configuración.

## Evidencias pendientes de captura

Agregar capturas de `docker compose ps` con las tres bases healthy, los resultados de Postman de C.1, las dos pruebas C.2 y `docker stats --no-stream`. No se incluyen resultados simulados: deben capturarse después de levantar el stack en Docker Desktop.
