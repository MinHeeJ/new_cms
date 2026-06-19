import type { ReactNode } from 'react';
import { AppHeader } from '../../shared/components/AppHeader';
import { Sidebar } from '../../shared/components/Sidebar';
export function AdminLayout({ title, active, children, action }: { title: string; active?: string; children: ReactNode; action?: ReactNode }) { return <div className="app-shell"><Sidebar active={active} /><main className="main"><AppHeader title={title} action={action} /><div className="page">{children}</div></main></div>; }
