import { Routes } from '@angular/router';
import { MainLayout } from './layout/main-layout/main-layout';

/** Rutas principales; las páginas de repuestos se cargan de forma diferida. */
export const routes: Routes = [{ path: '', component: MainLayout, children: [
  { path: '', pathMatch: 'full', redirectTo: 'marcas' },
  { path: 'marcas', loadChildren: () => import('./features/marcas/marcas.routes').then(m => m.MARCA_ROUTES) },
  { path: 'repuestos', loadChildren: () => import('./features/repuestos/repuestos.routes').then(m => m.REPUESTO_ROUTES) },
  { path: '**', redirectTo: 'marcas' },
]}];
