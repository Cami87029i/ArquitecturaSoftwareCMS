from django import forms
from .models import Candidato, Cargo, Elector

INPUT_CLASS = (
    "w-full rounded-lg border border-zinc-700/80 bg-zinc-800/60 px-4 py-2.5 "
    "text-sm text-zinc-100 placeholder-zinc-500 focus:border-zinc-500 focus:outline-none focus:ring-1 focus:ring-zinc-500"
)

class CandidatoForm(forms.ModelForm):
    class Meta:
        model = Candidato
        fields = ['nombres', 'apellidos', 'cargo', 'electores']
        widgets = {
            'nombres': forms.TextInput(attrs={'class': INPUT_CLASS, 'placeholder': 'Ej. Juan Carlos'}),
            'apellidos': forms.TextInput(attrs={'class': INPUT_CLASS, 'placeholder': 'Ej. Pérez Mamani'}),
            'cargo': forms.Select(attrs={'class': INPUT_CLASS}),
            'electores': forms.Select(attrs={'class': INPUT_CLASS}),
        }

class CargoForm(forms.ModelForm):
    class Meta:
        model = Cargo
        fields = ['nombre', 'descripcion']
        widgets = {
            'nombre': forms.TextInput(attrs={'class': INPUT_CLASS, 'placeholder': 'Ej. Rector, Decano'}),
            'descripcion': forms.Textarea(attrs={'class': INPUT_CLASS, 'rows': 4, 'placeholder': 'Descripción del cargo...'}),
        }

class ElectorForm(forms.ModelForm):
    class Meta:
        model = Elector
        fields = ['nombre', 'descripcion']
        widgets = {
            'nombre': forms.TextInput(attrs={'class': INPUT_CLASS, 'placeholder': 'Ej. Estudiantes, Docentes'}),
            'descripcion': forms.Textarea(attrs={'class': INPUT_CLASS, 'rows': 4, 'placeholder': 'Descripción del electorado...'}),
        }