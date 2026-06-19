import type { ReactNode } from 'react';

export function ConfirmModal({ title, description, children }: { title: string; description: string; children?: ReactNode }) {
  return (
    <div className="modal-preview" aria-label={`${title} 확인 모달 예시`}>
      <div className="modal-backdrop-preview">
        <div className="modal-dialog-preview">
          <div className="card-header"><strong>{title}</strong><span className="badge warning">확인 필요</span></div>
          <div className="card-body"><p className="subtitle">{description}</p>{children}</div>
          <div className="card-footer"><button className="btn">취소</button><button className="btn danger">확인</button></div>
        </div>
      </div>
    </div>
  );
}
