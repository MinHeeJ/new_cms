import { apiGet } from "../../../shared/api/client";
export const attachmentApi = { list: (documentId: string) => apiGet(`/api/documents/${documentId}/attachments`) };
