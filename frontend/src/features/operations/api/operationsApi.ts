import { apiGet } from "../../../shared/api/client";
export const operationsApi = { health: () => apiGet("/api/operations/health"), deployments: () => apiGet("/api/operations/deployments") };
