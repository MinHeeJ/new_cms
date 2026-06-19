import { Search } from 'lucide-react';
export function SearchBox(){return <form className="header-actions flex-1"><div className="relative-control flex-1"><Search size={16} className="input-icon"/><input className="input input-with-icon" placeholder="게시 문서 검색" aria-label="게시 문서 검색"/></div><button className="btn primary">검색</button></form>}
