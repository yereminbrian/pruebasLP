import { Routes } from '@angular/router';

/** La pantalla de marcas es de solo lectura. */
export const MARCA_ROUTES: Routes = [
  { path: '', loadComponent: () => import('./pages/marca-lista/marca-lista').then(m => m.MarcaLista) },
];
