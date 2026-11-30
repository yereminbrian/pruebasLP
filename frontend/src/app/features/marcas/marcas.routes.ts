import { Routes } from '@angular/router';

/** Rutas de consulta, alta y edición de marcas. */
export const MARCA_ROUTES: Routes = [
  { path: '', loadComponent: () => import('./pages/marca-lista/marca-lista').then(m => m.MarcaLista) },
  { path: 'nueva', loadComponent: () => import('./pages/marca-formulario/marca-formulario').then(m => m.MarcaFormulario) },
  { path: ':id/editar', loadComponent: () => import('./pages/marca-formulario/marca-formulario').then(m => m.MarcaFormulario) },
];
