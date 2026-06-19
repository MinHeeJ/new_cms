import type { ReactNode } from 'react';

export function DashboardCard({ title, value, helper, status }: { title: string; value: string; helper?: string; status?: ReactNode }) {
  return (
    <section className="card">
      <div className="card-body">
        <div className="kpi-label"><span>{title}</span>{status}</div>
        <div className="kpi-value">{value}</div>
        {helper && <p className="help">{helper}</p>}
      </div>
    </section>
  );
}
