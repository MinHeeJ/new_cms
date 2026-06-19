import type { ReactNode } from 'react';
import { SearchBox } from '../../features/portal-search/components/SearchBox';
export function PortalLayout({ children }: { children: ReactNode }) { return <div className="portal-shell"><header className="portal-header"><strong>CMS Portal</strong><SearchBox /></header>{children}<footer className="page help">게시 문서만 표시됩니다. 미게시, 삭제, 권한 없는 콘텐츠는 tree/search/viewer에 노출되지 않습니다.</footer></div>; }
