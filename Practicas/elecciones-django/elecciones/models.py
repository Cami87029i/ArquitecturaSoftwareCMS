from django.db import models

class Cargo(models.Model):
    nombre = models.CharField(max_length=100, unique=True)
    descripcion = models.CharField(max_length=255, blank=True, null=True)
    created_at = models.DateTimeField(auto_now_add=True)
    updated_at = models.DateTimeField(auto_now=True)

    class Meta:
        db_table = 'cargos'

    def __str__(self):
        return self.nombre


class Elector(models.Model):
    nombre = models.CharField(max_length=100, unique=True)
    descripcion = models.CharField(max_length=255, blank=True, null=True)
    created_at = models.DateTimeField(auto_now_add=True)
    updated_at = models.DateTimeField(auto_now=True)

    class Meta:
        db_table = 'electores'

    def __str__(self):
        return self.nombre


class Candidato(models.Model):
    CARGOS_CHOICES = [
        ('Rector', 'Rector'),
        ('Vicerector', 'Vicerector'),
        ('Decano', 'Decano'),
        ('Director Carrera', 'Director Carrera'),
    ]

    ELECTORES_CHOICES = [
        ('Estudiantes', 'Estudiantes'),
        ('Docentes', 'Docentes'),
        ('Administrativos', 'Administrativos'),
    ]

    nombres = models.CharField(max_length=100)
    apellidos = models.CharField(max_length=100)
    cargo = models.CharField(max_length=50, choices=CARGOS_CHOICES)
    electores = models.CharField(max_length=50, choices=ELECTORES_CHOICES)
    created_at = models.DateTimeField(auto_now_add=True)
    updated_at = models.DateTimeField(auto_now=True)

    class Meta:
        db_table = 'candidatos'

    @property
    def nombre_completo(self):
        return f"{self.nombres} {self.apellidos}"

    def color_badge(self):
        colores = {
            'Rector': 'bg-indigo-950/80 text-indigo-300 border-indigo-700/50',
            'Vicerector': 'bg-sky-950/80 text-sky-300 border-sky-700/50',
            'Decano': 'bg-emerald-950/80 text-emerald-300 border-emerald-700/50',
            'Director Carrera': 'bg-amber-950/80 text-amber-300 border-amber-700/50',
        }
        return colores.get(self.cargo, 'bg-zinc-800 text-zinc-300 border-zinc-700')