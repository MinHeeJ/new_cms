import { render, screen } from '@testing-library/react';
import { test, expect } from 'vitest';
import { AppRouter } from '../../src/app/routes/AppRouter';

test('관리자 콘텐츠 화면을 렌더링한다', () => {
  render(<AppRouter />);
  expect(screen.getByText('마크다운 콘텐츠 운영')).toBeInTheDocument();
});
