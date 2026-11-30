import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Repuesto, RepuestoRequest } from '../models/repuesto.model';

/** Centraliza las llamadas HTTP del recurso repuestos. */
@Injectable({ providedIn: 'root' })
export class RepuestoService {
  private readonly url = `${environment.apiUrl}/repuestos`;
  /** Recibe HttpClient para enviar solicitudes al backend. */
  constructor(private readonly http: HttpClient) {}
  /** Lista repuestos; aplica marcaId solo si se seleccionó una marca. */
  listar(marcaId?: number): Observable<Repuesto[]> {
    let params = new HttpParams();
    if (marcaId !== undefined) params = params.set('marcaId', marcaId);
    return this.http.get<Repuesto[]>(this.url, { params });
  }
  /** Obtiene un repuesto individual para la pantalla de edición. */
  obtenerPorId(id: number): Observable<Repuesto> { return this.http.get<Repuesto>(`${this.url}/${id}`); }
  /** Crea un repuesto mediante POST. */
  registrar(request: RepuestoRequest): Observable<Repuesto> { return this.http.post<Repuesto>(this.url, request); }
  /** Actualiza un repuesto mediante PUT. */
  actualizar(id: number, request: RepuestoRequest): Observable<Repuesto> { return this.http.put<Repuesto>(`${this.url}/${id}`, request); }
  /** Consulta repuestos cuyo stock está en el mínimo o por debajo. */
  stockBajo(minimo = 10): Observable<Repuesto[]> { return this.http.get<Repuesto[]>(`${this.url}/stock-bajo`, { params: { minimo } }); }
  /** Solicita la baja lógica del repuesto mediante DELETE. */
  eliminar(id: number): Observable<void> { return this.http.delete<void>(`${this.url}/${id}`); }
}
