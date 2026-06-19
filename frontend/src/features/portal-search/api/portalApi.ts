import { apiGet } from "../../../shared/api/client";
export const portalApi = { tree: () => apiGet("/api/portal/tree"), search: (query: string) => apiGet(`/api/portal/search?query=${encodeURIComponent(query)}`) };
