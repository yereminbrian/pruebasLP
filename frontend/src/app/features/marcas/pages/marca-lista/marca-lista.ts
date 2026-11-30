import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Marca } from '../../../../core/models/marca.model';
import { MarcaService } from '../../../../core/service/marca.service';

/** Lista, edita y desactiva marcas. */
@Component({ selector: 'app-marca-lista', imports: [RouterLink], templateUrl: './marca-lista.html', styleUrl: './marca-lista.css' })
export class MarcaLista implements OnInit {
  private readonly cdr = inject(ChangeDetectorRef);
  marcas: Marca[] = [];
  cargando = false;
  mensajeError = '';
  /** Recibe el servicio que consulta y modifica marcas. */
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
  /** Confirma la baja lógica y muestra el conflicto si aún tiene repuestos. */
  eliminar(marca: Marca): void {
    if (!window.confirm(`¿Desactivar la marca ${marca.nombre}?`)) return;
    this.service.eliminar(marca.id).subscribe({
      next: () => this.cargar(),
      error: () => { this.mensajeError = 'No se puede desactivar la marca si tiene repuestos activos.'; this.cdr.markForCheck(); },
    });
  }
}
