import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

/** Marco compartido con navegación y contenedor de las páginas. */
@Component({ selector: 'app-main-layout', imports: [RouterLink, RouterLinkActive, RouterOutlet], templateUrl: './main-layout.html', styleUrl: './main-layout.css' })
export class MainLayout {}
