from django.contrib.auth.mixins import LoginRequiredMixin
from django.urls import reverse_lazy
from django.views.generic import ListView, DetailView, CreateView, UpdateView, DeleteView
from .models import Candidato, Cargo, Elector
from .forms import CandidatoForm, CargoForm, ElectorForm

# --- CANDIDATOS ---
class CandidatoListView(LoginRequiredMixin, ListView):
    model = Candidato
    template_name = 'candidatos/index.html'
    context_object_name = 'candidatos'
    paginate_by = 10

class CandidatoCreateView(LoginRequiredMixin, CreateView):
    model = Candidato
    form_class = CandidatoForm
    template_name = 'candidatos/form.html'
    success_url = reverse_lazy('candidatos_list')

class CandidatoUpdateView(LoginRequiredMixin, UpdateView):
    model = Candidato
    form_class = CandidatoForm
    template_name = 'candidatos/form.html'
    success_url = reverse_lazy('candidatos_list')

class CandidatoDeleteView(LoginRequiredMixin, DeleteView):
    model = Candidato
    success_url = reverse_lazy('candidatos_list')

# --- CARGOS ---
class CargoListView(LoginRequiredMixin, ListView):
    model = Cargo
    template_name = 'cargos/index.html'
    context_object_name = 'cargos'
    paginate_by = 10

class CargoCreateView(LoginRequiredMixin, CreateView):
    model = Cargo
    form_class = CargoForm
    template_name = 'cargos/form.html'
    success_url = reverse_lazy('cargos_list')

class CargoUpdateView(LoginRequiredMixin, UpdateView):
    model = Cargo
    form_class = CargoForm
    template_name = 'cargos/form.html'
    success_url = reverse_lazy('cargos_list')

class CargoDeleteView(LoginRequiredMixin, DeleteView):
    model = Cargo
    success_url = reverse_lazy('cargos_list')

# --- ELECTORES ---
class ElectorListView(LoginRequiredMixin, ListView):
    model = Elector
    template_name = 'electores/index.html'
    context_object_name = 'electores'
    paginate_by = 10

class ElectorCreateView(LoginRequiredMixin, CreateView):
    model = Elector
    form_class = ElectorForm
    template_name = 'electores/form.html'
    success_url = reverse_lazy('electores_list')

class ElectorUpdateView(LoginRequiredMixin, UpdateView):
    model = Elector
    form_class = ElectorForm
    template_name = 'electores/form.html'
    success_url = reverse_lazy('electores_list')

class ElectorDeleteView(LoginRequiredMixin, DeleteView):
    model = Elector
    success_url = reverse_lazy('electores_list')