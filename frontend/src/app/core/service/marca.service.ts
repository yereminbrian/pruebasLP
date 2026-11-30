import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Marca } from '../models/marca.model';

/** Centraliza las llamadas HTTP del recurso marcas. */
@Injectable({ providedIn: 'root' })
export class MarcaService {
  private readonly url = `${environment.apiUrl}/marcas`;
  /** Recibe HttpClient para enviar solicitudes al backend. */
  constructor(private readonly http: HttpClient) {}
  /** Consulta marcas activas para filtrar y asociar repuestos. */
  listarActivas(): Observable<Marca[]> { return this.http.get<Marca[]>(this.url); }
}
