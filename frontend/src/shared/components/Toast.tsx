import { CheckCircle2 } from 'lucide-react';

export function Toast({ title, description }: { title: string; description: string }) {
  return (
    <div className="toast" role="status">
      <CheckCircle2 size={18} color="var(--color-success)" />
      <div><strong>{title}</strong><div className="help">{description}</div></div>
    </div>
  );
}
