const labels: Record<string, string> = {
  PUBLISHED: '게시됨', REVIEWED: '검토완료', UNPUBLISHED: '미게시', DELETED: '삭제됨', DRAFT: '초안',
  ACTIVE: '활성', INACTIVE: '비활성', PASSED: '통과', SUCCESS: '성공', FAILED: '실패', PARTIAL_FAILED: '부분 실패',
  OPEN: '진행중', APPROVED: '승인', READY: '준비됨', IN_SCOPE: '범위내', OUT_OF_SCOPE: '범위외', REVIEW_REQUIRED: '검토필요',
  DELAYED: '지연', CRITICAL: '긴급', PENDING: '대기', HEALTHY: '정상'
};

export function StatusBadge({ status }: { status: string }) {
  const map: Record<string, string> = {
    PUBLISHED: 'success', REVIEWED: 'info', UNPUBLISHED: 'warning', DELETED: 'danger', DRAFT: 'neutral',
    ACTIVE: 'success', INACTIVE: 'neutral', PASSED: 'success', SUCCESS: 'success', FAILED: 'danger', PARTIAL_FAILED: 'warning',
    OPEN: 'warning', APPROVED: 'success', READY: 'success', IN_SCOPE: 'success', OUT_OF_SCOPE: 'neutral', REVIEW_REQUIRED: 'info',
    DELAYED: 'warning', CRITICAL: 'danger', PENDING: 'info', HEALTHY: 'success'
  };
  return <span className={`badge ${map[status] ?? 'neutral'}`}>{labels[status] ?? status}</span>;
}
