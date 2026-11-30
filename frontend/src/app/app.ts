import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

/** Componente raíz: presenta la ruta activa dentro de la aplicación. */
@Component({ selector: 'app-root', imports: [RouterOutlet], template: '<router-outlet />' })
export class App {}
