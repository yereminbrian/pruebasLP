import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { Marca } from '../../../../core/models/marca.model';
import { RepuestoRequest, SistemaRepuesto } from '../../../../core/models/repuesto.model';
import { ApiError } from '../../../../core/models/api-error.model';
import { MarcaService } from '../../../../core/service/marca.service';
import { RepuestoService } from '../../../../core/service/repuesto.service';

/** Formulario reactivo reutilizado para registrar y editar repuestos. */
@Component({ selector: 'app-repuesto-formulario', imports: [ReactiveFormsModule, RouterLink], templateUrl: './repuesto-formulario.html', styleUrl: './repuesto-formulario.css' })
export class RepuestoFormulario implements OnInit {
  readonly sistemas: SistemaRepuesto[] = ['MOTOR', 'FRENOS', 'ELECTRICO', 'SUSPENSION'];
  private readonly fb = inject(FormBuilder);
  private readonly cdr = inject(ChangeDetectorRef);
  readonly formulario = this.fb.group({
    codigo: this.fb.nonNullable.control('', [Validators.required, Validators.maxLength(15)]),
    nombre: this.fb.nonNullable.control('', [Validators.required, Validators.maxLength(100)]),
    sistema: this.fb.nonNullable.control<SistemaRepuesto>('MOTOR', [Validators.required]),
    precio: this.fb.nonNullable.control(0, [Validators.required, Validators.min(0.01)]),
    stock: this.fb.nonNullable.control(0, [Validators.required, Validators.min(0), Validators.pattern(/^[0-9]+$/)]),
    marcaId: this.fb.nonNullable.control(0, [Validators.required, Validators.min(1)]),
  });
  marcas: Marca[] = [];
  editando = false;
  cargando = false;
  guardando = false;
  mensajeError = '';
  erroresCampos: Record<string, string> = {};
  private idRepuesto: number | null = null;

  /** Recibe navegación, servicios HTTP y dependencias para alta/edición. */
  constructor(private readonly route: ActivatedRoute, private readonly router: Router,
              private readonly marcaService: MarcaService, private readonly repuestoService: RepuestoService) {}

  /** Carga las marcas y determina si la ruta es nueva o de edición. */
  ngOnInit(): void {
    this.marcaService.listarActivas().subscribe({ next: data => { this.marcas = data; this.cdr.markForCheck(); } });
    const id = this.route.snapshot.paramMap.get('id');
    if (id !== null) { this.editando = true; this.idRepuesto = Number(id); this.cargarRepuesto(this.idRepuesto); }
  }

  /** Recupera el repuesto y precarga el formulario con sus valores. */
  private cargarRepuesto(id: number): void {
    this.cargando = true;
    this.repuestoService.obtenerPorId(id).subscribe({
      next: r => { this.formulario.patchValue({ codigo:r.codigo, nombre:r.nombre, sistema:r.sistema, precio:r.precio, stock:r.stock, marcaId:r.marcaId }); this.cargando = false; this.cdr.markForCheck(); },
      error: () => { this.mensajeError = 'No se pudo cargar el repuesto.'; this.cargando = false; this.cdr.markForCheck(); },
    });
  }

  /** Valida controles y envía POST o PUT según el modo del formulario. */
  guardar(): void {
    if (this.formulario.invalid) { this.formulario.markAllAsTouched(); return; }
    const request: RepuestoRequest = this.formulario.getRawValue();
    this.guardando = true; this.mensajeError = ''; this.erroresCampos = {};
    const peticion = this.editando && this.idRepuesto !== null
      ? this.repuestoService.actualizar(this.idRepuesto, request)
      : this.repuestoService.registrar(request);
    peticion.subscribe({
      next: () => this.router.navigate(['/repuestos']),
      error: (error: HttpErrorResponse) => { this.manejarError(error); this.guardando = false; this.cdr.markForCheck(); },
    });
  }

  /** Muestra errores 400 por campo y conflictos sin borrar lo escrito. */
  private manejarError(error: HttpErrorResponse): void {
    const body = error.error as ApiError;
    if (error.status === 400 && body?.campos) { this.erroresCampos = body.campos; this.mensajeError = body.mensaje; return; }
    this.mensajeError = body?.mensaje ?? 'No se pudo guardar el repuesto.';
  }
}
