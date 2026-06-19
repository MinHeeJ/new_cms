import { UploadCloud } from 'lucide-react';

export function FileDropzone({ label = '파일을 끌어오거나 선택하세요', help = '확장자, 크기, MIME 유형을 업로드 시점에 검증합니다.' }: { label?: string; help?: string }) {
  return (
    <label className="dropzone relative-control">
      <input type="file" className="file-input-overlay" />
      <span>
        <UploadCloud size={24} color="var(--color-primary)" />
        <strong className="block mt-2">{label}</strong>
        <span className="help">{help}</span>
      </span>
    </label>
  );
}
