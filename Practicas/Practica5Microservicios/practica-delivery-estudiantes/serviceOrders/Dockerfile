# Etapa 1: dependencias con Composer
FROM composer:2 AS vendor
WORKDIR /app
COPY composer.json ./
RUN composer install --no-dev --no-scripts --no-autoloader --prefer-dist --no-interaction --ignore-platform-reqs

# Etapa 2: imagen de ejecución
FROM php:8.3-cli-alpine

# Extensión de PostgreSQL para PDO
RUN apk add --no-cache postgresql-dev \
    && docker-php-ext-install pdo_pgsql \
    && apk del --no-cache postgresql-dev \
    && apk add --no-cache libpq

WORKDIR /app

# Composer (binario) para generar el autoloader final
COPY --from=composer:2 /usr/bin/composer /usr/bin/composer

# Código de la aplicación + vendor de la etapa 1
COPY . .
COPY --from=vendor /app/vendor ./vendor

# Autoloader optimizado + permisos + entrypoint
RUN mkdir -p storage/framework/sessions storage/framework/views storage/framework/cache bootstrap/cache \
    && composer dump-autoload --optimize --no-dev --no-interaction --ignore-platform-reqs \
    && php artisan package:discover --ansi \
    && chmod -R 775 storage bootstrap/cache \
    && chmod +x docker/entrypoint.sh

EXPOSE 8000

ENTRYPOINT ["sh", "docker/entrypoint.sh"]