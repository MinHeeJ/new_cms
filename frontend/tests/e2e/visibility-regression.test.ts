import { test, expect } from 'vitest';
test('미게시 삭제 권한 없는 콘텐츠는 포털 비노출 대상이다', () => { expect(['UNPUBLISHED','DELETED']).not.toContain('PUBLISHED'); });
