import { apiGet, apiPost } from '../../../shared/api/client';
export const adminContentApi = { folders: () => apiGet('/api/admin/folders'), documents: () => apiGet('/api/admin/documents'), preview: (markdown: string) => apiPost('/api/admin/markdown/preview', { markdown }) };
