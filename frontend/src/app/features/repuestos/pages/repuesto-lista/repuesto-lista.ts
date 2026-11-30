import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Marca } from '../../../../core/models/marca.model';
import { Repuesto } from '../../../../core/models/repuesto.model';
import { MarcaService } from '../../../../core/service/marca.service';
import { RepuestoService } from '../../../../core/service/repuesto.service';

/** Página de inventario: filtra, lista y da de baja repuestos. */
@Component({ selector: 'app-repuesto-lista', imports: [DecimalPipe, RouterLink], templateUrl: './repuesto-lista.html', styleUrl: './repuesto-lista.css' })
export class RepuestoLista implements OnInit {
  private readonly changeDetector = inject(ChangeDetectorRef);
  marcas: Marca[] = [];
  repuestos: Repuesto[] = [];
  marcaSeleccionada?: number;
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
  /** Solicita resultados filtrados y actualiza estados de carga/error. */
  cargarRepuestos(): void {
    this.cargando = true; this.mensajeError = '';
    this.repuestoService.listar(this.marcaSeleccionada).subscribe({
      next: data => { this.repuestos = data; this.cargando = false; this.changeDetector.markForCheck(); },
      error: () => { this.mensajeError = 'No se pudieron cargar los repuestos.'; this.cargando = false; this.changeDetector.markForCheck(); },
    });
  }
  /** Confirma y solicita baja lógica; al terminar actualiza la lista. */
  eliminar(repuesto: Repuesto): void {
    if (!window.confirm(`¿Dar de baja ${repuesto.nombre}?`)) return;
    this.repuestoService.eliminar(repuesto.id).subscribe({
      next: () => this.cargarRepuestos(),
      error: () => { this.mensajeError = 'No se pudo dar de baja. Verifica que el stock sea cero.'; this.changeDetector.markForCheck(); },
    });
  }
}
