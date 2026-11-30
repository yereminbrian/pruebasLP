/** Forma común de errores devueltos por Spring Boot. */
export interface ApiError { timestamp: string; status: number; mensaje: string; ruta: string; campos: Record<string, string> | null; }
