import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Marca } from '../../../../core/models/marca.model';
import { Repuesto } from '../../../../core/models/repuesto.model';
import { MarcaService } from '../../../../core/service/marca.service';
import { RepuestoService } from '../../../../core/service/repuesto.service';

/** Página de inventario: filtra, lista y da de baja repuestos. */
@Component({ selector: 'app-repuesto-lista', imports: [DecimalPipe, FormsModule, RouterLink], templateUrl: './repuesto-lista.html', styleUrl: './repuesto-lista.css' })
export class RepuestoLista implements OnInit {
  private readonly changeDetector = inject(ChangeDetectorRef);
  marcas: Marca[] = [];
  repuestos: Repuesto[] = [];
  marcaSeleccionada?: number;
  minimoStock = 10;
  soloStockBajo = false;
  cargando = false;
  mensajeError = '';
  /** Recibe los servicios de marca/repuesto y el detector de cambios. */
  constructor(private readonly marcaService: MarcaService, private readonly repuestoService: RepuestoService) {}
  /** Carga marcas para el filtro y repuestos al abrir la página. */
  ngOnInit(): void {
    this.marcaService.listarActivas().subscribe({ next: data => { this.marcas = data; this.changeDetector.markForCheck(); } });
    this.cargarRepuestos();
  }
  /** Actualiza filtro con el valor seleccionado y recarga desde el backend. */
  cambiarMarca(event: Event): void {
    const valor = (event.target as HTMLSelectElement).value;
    this.marcaSeleccionada = valor ? Number(valor) : undefined;
    this.cargarRepuestos();
  }
  /** Activa el filtro de stock bajo tras validar un mínimo entre 1 y 100. */
  filtrarStockBajo(): void {
    if (this.minimoStock < 1 || this.minimoStock > 100) { this.mensajeError = 'El mínimo debe estar entre 1 y 100.'; return; }
    this.soloStockBajo = true;
    this.cargarRepuestos();
  }
  /** Quita el filtro especial de stock bajo y vuelve al catálogo. */
  mostrarTodos(): void { this.soloStockBajo = false; this.cargarRepuestos(); }
  /** Solicita resultados filtrados y actualiza estados de carga/error. */
  cargarRepuestos(): void {
    this.cargando = true; this.mensajeError = '';
    const solicitud = this.soloStockBajo
      ? this.repuestoService.stockBajo(this.minimoStock)
      : this.repuestoService.listar(this.marcaSeleccionada);
    solicitud.subscribe({
      next: data => { this.repuestos = data; this.cargando = false; this.changeDetector.markForCheck(); },
      error: () => { this.mensajeError = 'No se pudieron cargar los repuestos.'; this.cargando = false; this.changeDetector.markForCheck(); },
    });
  }
  /** Confirma y solicita baja lógica; al terminar actualiza la lista. */
  eliminar(repuesto: Repuesto): void {
    if (!window.confirm(`¿Dar de baja el repuesto ${repuesto.codigo}? El stock debe ser cero.`)) return;
    this.repuestoService.eliminar(repuesto.id).subscribe({
      next: () => this.cargarRepuestos(),
      error: () => { this.mensajeError = 'No se pudo dar de baja. Solo se puede desactivar cuando el stock es cero.'; this.changeDetector.markForCheck(); },
    });
  }
}
