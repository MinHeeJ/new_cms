import type { ReactNode } from 'react';

export function FormField({ label, required, help, error, children }: { label: string; required?: boolean; help?: string; error?: string; children: ReactNode }) {
  return (
    <div className="field">
      <label>{label}{required && <span className="required"> *</span>}</label>
      {children}
      {help && <div className="help">{help}</div>}
      {error && <div className="error-text">{error}</div>}
    </div>
  );
}
