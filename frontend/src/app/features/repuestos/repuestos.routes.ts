import { Routes } from '@angular/router';

/** Define rutas de consulta, alta y edición de repuestos. */
export const REPUESTO_ROUTES: Routes = [
  { path: '', loadComponent: () => import('./pages/repuesto-lista/repuesto-lista').then(m => m.RepuestoLista) },
  { path: 'nuevo', loadComponent: () => import('./pages/repuesto-formulario/repuesto-formulario').then(m => m.RepuestoFormulario) },
  { path: ':id/editar', loadComponent: () => import('./pages/repuesto-formulario/repuesto-formulario').then(m => m.RepuestoFormulario) },
];
