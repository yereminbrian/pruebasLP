import { ApplicationConfig } from '@angular/core';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { routes } from './app.routes';

/** Registra proveedores globales de routing y solicitudes HTTP. */
export const appConfig: ApplicationConfig = { providers: [provideRouter(routes), provideHttpClient()] };
