import { FormField } from '../../../shared/components/FormField';
import { AttachmentUploadPanel } from '../../attachments/components/AttachmentUploadPanel';
import { MarkdownEditor } from './MarkdownEditor';
import { MarkdownPreview } from './MarkdownPreview';
import { PdfImportStatus } from './PdfImportStatus';
export function DocumentForm(){return <div className="card"><div className="card-header"><div><h2 className="card-title">문서 편집</h2><p className="card-subtitle">데스크톱에서는 원문과 미리보기를 나란히 확인합니다.</p></div><PdfImportStatus /></div><div className="card-body"><FormField label="제목" required help="포털 검색 결과와 문서 viewer 제목으로 사용됩니다."><input className="input" defaultValue="운영 배포 가이드" /></FormField><div className="grid"><div className="col-6"><MarkdownEditor /></div><div className="col-6"><MarkdownPreview /></div></div><div className="grid mt-4"><div className="col-12"><AttachmentUploadPanel /></div></div></div></div>}
