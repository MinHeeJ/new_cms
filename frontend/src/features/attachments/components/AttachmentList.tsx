import { FileText } from 'lucide-react';
import { AttachmentDownloadButton } from './AttachmentDownloadButton';
export function AttachmentList(){return <section className="stack"><h3 className="card-title">첨부파일</h3><div className="attachment-row"><span className="kpi-label"><FileText size={16}/><span><strong>CMS_운영절차.pdf</strong> <small className="help">256KB · 권한 확인 후 다운로드</small></span></span><AttachmentDownloadButton /></div></section>}
