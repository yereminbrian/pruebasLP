import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Marca, MarcaRequest } from '../models/marca.model';

/** Centraliza las llamadas HTTP del recurso marcas. */
@Injectable({ providedIn: 'root' })
export class MarcaService {
  private readonly url = `${environment.apiUrl}/marcas`;
  /** Recibe HttpClient para enviar solicitudes al backend. */
  constructor(private readonly http: HttpClient) {}
  /** Consulta marcas activas para filtrar y asociar repuestos. */
  listarActivas(): Observable<Marca[]> { return this.http.get<Marca[]>(this.url); }
  /** Obtiene el detalle de una marca por su identificador. */
  obtenerPorId(id: number): Observable<Marca> { return this.http.get<Marca>(`${this.url}/${id}`); }
  /** Crea una marca mediante POST. */
  registrar(request: MarcaRequest): Observable<Marca> { return this.http.post<Marca>(this.url, request); }
  /** Actualiza la marca indicada mediante PUT. */
  actualizar(id: number, request: MarcaRequest): Observable<Marca> { return this.http.put<Marca>(`${this.url}/${id}`, request); }
  /** Solicita baja lógica mediante DELETE. */
  eliminar(id: number): Observable<void> { return this.http.delete<void>(`${this.url}/${id}`); }
}
