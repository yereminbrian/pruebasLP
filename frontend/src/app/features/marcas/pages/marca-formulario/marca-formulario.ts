import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ApiError } from '../../../../core/models/api-error.model';
import { MarcaRequest } from '../../../../core/models/marca.model';
import { MarcaService } from '../../../../core/service/marca.service';

/** Formulario reactivo que registra o actualiza una marca. */
@Component({ selector: 'app-marca-formulario', imports: [ReactiveFormsModule, RouterLink], templateUrl: './marca-formulario.html', styleUrl: './marca-formulario.css' })
export class MarcaFormulario implements OnInit {
  private readonly fb = inject(FormBuilder);
  private readonly cdr = inject(ChangeDetectorRef);
  readonly formulario = this.fb.group({
    nombre: this.fb.nonNullable.control('', [Validators.required, Validators.maxLength(80)]),
    paisOrigen: this.fb.nonNullable.control('', [Validators.maxLength(60)]),
  });
  editando = false;
  cargando = false;
  guardando = false;
  mensajeError = '';
  erroresCampos: Record<string, string> = {};
  private idMarca: number | null = null;
  /** Recibe navegación y servicio para cargar/guardar marcas. */
  constructor(private readonly route: ActivatedRoute, private readonly router: Router, private readonly service: MarcaService) {}
  /** Detecta modo edición por URL y carga el detalle si hay ID. */
  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id !== null) {
      this.editando = true; this.idMarca = Number(id); this.cargando = true;
      this.service.obtenerPorId(this.idMarca).subscribe({
        next: marca => { this.formulario.patchValue({ nombre: marca.nombre, paisOrigen: marca.paisOrigen ?? '' }); this.cargando = false; this.cdr.markForCheck(); },
        error: () => { this.mensajeError = 'No se pudo cargar la marca.'; this.cargando = false; this.cdr.markForCheck(); },
      });
    }
  }
  /** Valida el formulario y selecciona POST o PUT según el modo actual. */
  guardar(): void {
    if (this.formulario.invalid) { this.formulario.markAllAsTouched(); return; }
    const request: MarcaRequest = this.formulario.getRawValue();
    this.guardando = true; this.mensajeError = ''; this.erroresCampos = {};
    const peticion = this.editando && this.idMarca !== null
      ? this.service.actualizar(this.idMarca, request) : this.service.registrar(request);
    peticion.subscribe({
      next: () => this.router.navigate(['/marcas']),
      error: (error: HttpErrorResponse) => { this.manejarError(error); this.guardando = false; this.cdr.markForCheck(); },
    });
  }
  /** Expone mensaje general y errores Bean Validation por campo. */
  private manejarError(error: HttpErrorResponse): void {
    const body = error.error as ApiError;
    if (error.status === 400 && body?.campos) { this.erroresCampos = body.campos; this.mensajeError = body.mensaje; return; }
    this.mensajeError = body?.mensaje ?? 'No se pudo guardar la marca.';
  }
}
