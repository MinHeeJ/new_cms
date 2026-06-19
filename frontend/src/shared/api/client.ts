import type { ApiResponse } from './types';
const baseUrl = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080';
export async function apiGet<T>(path: string): Promise<T> { const res = await fetch(`${baseUrl}${path}`); const body = await res.json() as ApiResponse<T>; if (!res.ok || !body.success) throw new Error(body.message); return body.data; }
export async function apiPost<T>(path: string, data?: unknown): Promise<T> { const res = await fetch(`${baseUrl}${path}`, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: data ? JSON.stringify(data) : undefined }); const body = await res.json() as ApiResponse<T>; if (!res.ok || !body.success) throw new Error(body.message); return body.data; }
