export type ApiResponse<T> = { success: boolean; message: string; data: T; traceId: string };
export type DocumentStatus = 'DRAFT' | 'REVIEWED' | 'PUBLISHED' | 'UNPUBLISHED' | 'DELETED';
