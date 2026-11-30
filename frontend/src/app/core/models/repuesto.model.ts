/** Representación que la API devuelve para un repuesto. */
export interface Repuesto {
  id: number; codigo: string; nombre: string; descripcion: string | null;
  precio: number; stock: number; activo: boolean; marcaId: number; marcaNombre: string;
}
/** Datos editables que el frontend envía al backend. */
export interface RepuestoRequest {
  codigo: string; nombre: string; descripcion: string | null;
  precio: number; stock: number; marcaId: number;
}
