import { GripVertical } from 'lucide-react';
import { StatusBadge } from '../../../shared/components/StatusBadge';
const folders = [{name:'운영 매뉴얼', active:true},{name:'검수 자료', active:true},{name:'비활성 archive', active:false}];
export function AdminFolderTree(){return <div className="card"><div className="card-header"><div><h2 className="card-title">Folder tree</h2><p className="card-subtitle">활성 폴더만 포털에 노출됩니다.</p></div><button className="btn">순서 조정</button></div><div className="card-body">{folders.map(f=><div className="metric-row" key={f.name}><span className="kpi-label"><GripVertical size={14}/><strong>{f.name}</strong></span><StatusBadge status={f.active?'ACTIVE':'INACTIVE'} /></div>)}</div></div>}
