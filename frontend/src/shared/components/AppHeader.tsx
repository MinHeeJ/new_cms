import type { ReactNode } from 'react';
import { Bell, Search } from 'lucide-react';

export function AppHeader({ title, action }: { title: string; action?: ReactNode }) {
  return (
    <header className="topbar">
      <strong className="topbar-title">{title}</strong>
      <div className="topbar-search hide-mobile" aria-hidden="false">
        <div className="relative-control">
          <Search size={16} className="input-icon" />
          <input aria-label="전체 검색" className="input input-with-icon" placeholder="문서, 산출물, 이력 검색" />
        </div>
      </div>
      <button className="btn icon" aria-label="알림"><Bell size={16} /></button>
      {action}
      <span className="badge info">ADMIN</span>
    </header>
  );
}
