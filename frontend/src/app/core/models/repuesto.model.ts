/** Datos de repuesto que devuelve la API. */
export interface Repuesto { id: number; marcaId: number; marcaNombre: string; codigo: string; nombre: string; sistema: SistemaRepuesto; precio: number; stock: number; activo: boolean; }
/** Valores permitidos para el sistema del vehículo. */
export type SistemaRepuesto = 'MOTOR' | 'FRENOS' | 'ELECTRICO' | 'SUSPENSION';
/** Datos enviados al registrar o editar. */
export interface RepuestoRequest { marcaId: number; codigo: string; nombre: string; sistema: SistemaRepuesto; precio: number; stock: number; }
