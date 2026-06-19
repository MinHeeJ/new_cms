import { AdminLayout } from '../../../app/layout/AdminLayout';
import { DataTable } from '../../../shared/components/DataTable';
import { StatusBadge } from '../../../shared/components/StatusBadge';
import { Toast } from '../../../shared/components/Toast';
import { AdminFolderTree } from '../components/AdminFolderTree';
import { DocumentForm } from '../components/DocumentForm';
import { PublishActionBar } from '../components/PublishActionBar';
import { FolderReorderPanel } from '../components/FolderReorderPanel';

const docs = [
  { title: '운영 배포 가이드', status: 'PUBLISHED', updated: '2026-06-18', author: '관리자', order: 1 },
  { title: '장애 대응 체크리스트', status: 'REVIEWED', updated: '2026-06-17', author: '운영자', order: 2 },
  { title: '백업 복구 절차', status: 'DRAFT', updated: '2026-06-15', author: '관리자', order: 3 },
];

export function AdminContentPage(){
  return (
    <AdminLayout title="콘텐츠관리" active="콘텐츠관리" action={<button className="btn primary">문서 생성</button>}>
      <div className="page-header">
        <div>
          <div className="pretitle">CMS Admin</div>
          <h1 className="title">마크다운 콘텐츠 운영</h1>
          <p className="subtitle">폴더, 문서 상태, 첨부파일, 발행 액션을 한 화면에서 검토합니다.</p>
        </div>
      </div>
      <div className="grid">
        <div className="col-3 stack"><AdminFolderTree /><FolderReorderPanel /></div>
        <div className="col-9 stack">
          <DataTable rows={docs} columns={[
            { key:'title', header:'제목', render:r=><strong>{r.title}</strong> },
            { key:'status', header:'상태', render:r=><StatusBadge status={r.status}/> },
            { key:'updated', header:'수정일', render:r=>r.updated },
            { key:'author', header:'작성자', render:r=>r.author },
            { key:'order', header:'표시 순서', render:r=>r.order },
            { key:'action', header:'작업', render:()=> <button className="btn ghost">편집</button> },
          ]} />
          <DocumentForm />
          <PublishActionBar />
        </div>
      </div>
      <div className="toast-stack"><Toast title="자동 저장됨" description="입력값은 저장 실패 시에도 유지됩니다." /></div>
    </AdminLayout>
  );
}
