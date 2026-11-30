import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { Marca } from '../../../../core/models/marca.model';
import { MarcaService } from '../../../../core/service/marca.service';

/** Consulta marcas activas sin ofrecer operaciones de escritura. */
@Component({ selector: 'app-marca-lista', templateUrl: './marca-lista.html', styleUrl: './marca-lista.css' })
export class MarcaLista implements OnInit {
  private readonly cdr = inject(ChangeDetectorRef);
  marcas: Marca[] = [];
  cargando = false;
  mensajeError = '';
  /** Recibe el servicio de consulta de marcas. */
  constructor(private readonly service: MarcaService) {}
  /** Carga las marcas activas al entrar en la página. */
  ngOnInit(): void { this.cargar(); }
  /** Consulta la lista y actualiza los estados de carga y error. */
  cargar(): void {
    this.cargando = true; this.mensajeError = '';
    this.service.listarActivas().subscribe({
      next: data => { this.marcas = data; this.cargando = false; this.cdr.markForCheck(); },
      error: () => { this.mensajeError = 'No se pudieron cargar las marcas.'; this.cargando = false; this.cdr.markForCheck(); },
    });
  }
}
