/** Datos de marca que devuelve la API. */
export interface Marca { id: number; nombre: string; paisOrigen: string | null; activo: boolean; }
/** Campos editables enviados al crear o actualizar una marca. */
export interface MarcaRequest { nombre: string; paisOrigen?: string | null; }
