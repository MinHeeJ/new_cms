import { apiGet, apiPost } from "../../../shared/api/client";
export const dataManagementApi = { backups: () => apiGet("/api/data/backups"), createBackup: () => apiPost("/api/data/backups") };
