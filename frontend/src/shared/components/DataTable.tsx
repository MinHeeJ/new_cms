import type { ReactNode } from 'react';

export type Column<T> = { key: string; header: string; render: (row: T) => ReactNode };

export function DataTable<T>({
  columns,
  rows,
  empty = '표시할 데이터가 없습니다.',
  loading = false,
  error,
}: {
  columns: Column<T>[];
  rows: T[];
  empty?: string;
  loading?: boolean;
  error?: string;
}) {
  const skeletonWidths = ['wide', 'medium', 'short'];
  return (
    <div className="card">
      <div className="table-wrap">
        <table className="table">
          <thead>
            <tr>{columns.map((c) => <th key={c.key}>{c.header}</th>)}</tr>
          </thead>
          <tbody>
            {loading ? (
              Array.from({ length: 3 }).map((_, rowIndex) => (
                <tr key={`loading-${rowIndex}`} aria-busy="true">
                  {columns.map((c, colIndex) => (
                    <td key={c.key}><span className={`skeleton ${skeletonWidths[colIndex % skeletonWidths.length]}`} /></td>
                  ))}
                </tr>
              ))
            ) : error ? (
              <tr><td className="table-empty table-error" colSpan={columns.length}>{error}</td></tr>
            ) : rows.length ? (
              rows.map((row, i) => <tr key={i}>{columns.map((c) => <td key={c.key}>{c.render(row)}</td>)}</tr>)
            ) : (
              <tr><td className="table-empty" colSpan={columns.length}>{empty}</td></tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}
