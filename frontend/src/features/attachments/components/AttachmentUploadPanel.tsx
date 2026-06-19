import { FileDropzone } from '../../../shared/components/FileDropzone';
export function AttachmentUploadPanel(){return <div className="card"><div className="card-header"><div><h3 className="card-title">첨부파일 업로드</h3><p className="card-subtitle">확장자, 크기, MIME 오류를 필드 수준으로 표시합니다.</p></div></div><div className="card-body"><FileDropzone /><p className="help">허용 형식과 MIME, 크기를 검증합니다.</p></div></div>}
