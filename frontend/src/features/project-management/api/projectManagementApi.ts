import { apiGet } from "../../../shared/api/client";
export const projectManagementApi = { schedules: () => apiGet("/api/project/schedules"), changes: () => apiGet("/api/project/change-requests") };
