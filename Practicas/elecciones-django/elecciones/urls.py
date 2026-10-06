from django.urls import path
from . import views

urlpatterns = [
    path('', views.CandidatoListView.as_view(), name='candidatos_list'),
    path('candidatos/nuevo/', views.CandidatoCreateView.as_view(), name='candidatos_create'),
    path('candidatos/<int:pk>/editar/', views.CandidatoUpdateView.as_view(), name='candidatos_edit'),
    path('candidatos/<int:pk>/eliminar/', views.CandidatoDeleteView.as_view(), name='candidatos_delete'),

    path('cargos/', views.CargoListView.as_view(), name='cargos_list'),
    path('cargos/nuevo/', views.CargoCreateView.as_view(), name='cargos_create'),
    path('cargos/<int:pk>/editar/', views.CargoUpdateView.as_view(), name='cargos_edit'),
    path('cargos/<int:pk>/eliminar/', views.CargoDeleteView.as_view(), name='cargos_delete'),

    path('electores/', views.ElectorListView.as_view(), name='electores_list'),
    path('electores/nuevo/', views.ElectorCreateView.as_view(), name='electores_create'),
    path('electores/<int:pk>/editar/', views.ElectorUpdateView.as_view(), name='electores_edit'),
    path('electores/<int:pk>/eliminar/', views.ElectorDeleteView.as_view(), name='electores_delete'),
]