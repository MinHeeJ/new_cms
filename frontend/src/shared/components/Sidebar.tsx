import { Archive, Database, FileText, FolderKanban, Settings } from 'lucide-react';

const items = [
  { label: '콘텐츠관리', href: '/', icon: FileText },
  { label: '첨부파일관리', href: '/', icon: Archive },
  { label: '운영관리', href: '/operations', icon: Settings },
  { label: '데이터관리', href: '/data', icon: Database },
  { label: '프로젝트관리', href: '/project', icon: FolderKanban },
];

export function Sidebar({ active = '콘텐츠관리' }: { active?: string }) {
  return (
    <aside className="sidebar">
      <div className="brand"><span className="brand-mark">M</span>Markdown CMS</div>
      <nav aria-label="관리자 주요 메뉴">
        {items.map(({ label, href, icon: Icon }) => (
          <a key={label} href={href} className={`nav-link ${active === label ? 'active' : ''}`} aria-current={active === label ? 'page' : undefined}>
            <Icon size={16} />{label}
          </a>
        ))}
      </nav>
      <div className="nav-meta">운영 업무에 필요한 콘텐츠, 배포, 데이터, 프로젝트 상태를 한 곳에서 관리합니다.</div>
    </aside>
  );
}
