# Delivery Sucre — microservicios

Implementación de las Partes A, B y C.1 de la práctica: Nginx API Gateway, Users (Node/MongoDB), Restaurants (Node/MySQL), Orders (Laravel/PostgreSQL) y Deliveries (Node/PostgreSQL). El gateway incluye limitación de intentos de login y CORS centralizado (dos mejoras C.2).

## Requisitos

- Docker Desktop iniciado con el motor Linux disponible.
- Postman Desktop para ejecutar las solicitudes. La aplicación permite enviar solicitudes sin iniciar sesión; para importar/guardar colecciones, Postman requiere cuenta.

## Arranque limpio

Abre PowerShell en esta carpeta. Si ya tenías levantada la versión anterior en otra carpeta, ejecuta allí `docker compose down` primero. No uses `-v` si quieres conservar las bases de datos existentes.

```powershell
docker compose up -d --build
docker compose ps
```

Espera a que mysql, mongodb y postgres estén `healthy`, y a que los cinco servicios restantes estén `running`. Si algún servicio falla:

```powershell
docker compose logs --tail=100 orders deliveries nginx users restaurants
```

El gateway está en `http://localhost`. La URL raíz debe mostrar los cuatro microservicios. Los datos iniciales son admin `admin@delivery.bo` / `admin123`, cuatro restaurantes y once platos.

## Pruebas en Postman

Importa `Delivery.postman_collection.json` y ejecuta en orden las carpetas 0, 1, 2, 3 y 4. Ejecuta cada solicitud una sola vez, salvo donde se indica.

1. La carpeta 0 comprueba el gateway.
2. En la carpeta 1, inicia sesión como admin; registra cliente y repartidor; inicia sesión con ambos. La colección guarda los tokens en sus variables.
3. En la carpeta 2, lista restaurantes y el menú del restaurante 1; confirma que un cliente recibe 403 al intentar crear un restaurante.
4. En la carpeta 3, el cliente crea un pedido con plato 1 (cantidad 2) y plato 3 (cantidad 1): total esperado `115.00`. Admin confirma y pasa el pedido a `en_preparacion`.
5. En la carpeta 4, admin asigna el pedido al repartidor; el repartidor avanza la entrega `recogido` → `en_camino` → `entregado`. El pedido termina en `entregado`.

Para C.2, envía `OPTIONS http://localhost/api/v1/login` con `Origin: http://localhost:5173` y `Access-Control-Request-Method: POST`; debe responder `204` e incluir cabeceras `Access-Control-Allow-*`. Para demostrar el límite, repite login varias veces en poco tiempo desde Postman Runner; el gateway responde `429` al exceder el límite.

En Postman Desktop sin cuenta, selecciona **Skip and take me to Postman Desktop App** y crea solicitudes desde **New → HTTP**. El cliente ligero permite enviar solicitudes pero no importar/guardar colecciones; importar la colección requiere iniciar sesión.

## Persistencia e inicialización

`docker compose down` detiene el stack y conserva los volúmenes. Los scripts de `mysql/init`, `mongo/init` y `postgres/init` solo se ejecutan al crear volúmenes vacíos. `docker compose down -v` borra los datos y reinicia el proyecto desde cero.

## Endpoints

| Servicio | Rutas principales |
|---|---|
| Users | `POST /api/v1/users`, `POST /api/v1/login`, `GET /api/v1/login/me` |
| Restaurants | `GET /api/v1/restaurants`, `GET /api/v1/restaurants/:id/dishes`, CRUD admin |
| Dishes | `GET /api/v1/dishes`, `GET /api/v1/dishes/:id`, CRUD admin |
| Orders | `GET/POST /api/v1/orders`, `GET /api/v1/orders/:id`, `PATCH /api/v1/orders/:id/status` |
| Deliveries | `GET/POST /api/v1/deliveries`, `GET /api/v1/deliveries/:id`, `PUT /api/v1/deliveries/:id/status` |

Los servicios validan el JWT compartido. Orders consulta a Restaurants para obtener los precios reales y guarda pedido y detalle en una transacción. Deliveries reenvía el JWT a Orders para consultar el pedido y sincronizar su estado.
