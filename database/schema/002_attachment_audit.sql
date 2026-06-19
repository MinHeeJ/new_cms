CREATE TABLE IF NOT EXISTS attachments (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(), document_id uuid NOT NULL REFERENCES documents(id), original_filename varchar(255) NOT NULL, storage_key varchar(500) NOT NULL UNIQUE, storage_location varchar(100) NOT NULL DEFAULT 'local', content_type varchar(200) NOT NULL, extension varchar(30) NOT NULL, file_size bigint NOT NULL CHECK(file_size > 0), checksum varchar(128), status varchar(20) NOT NULL CHECK(status IN ('ACTIVE','DELETED')) DEFAULT 'ACTIVE', deleted_at timestamptz, deleted_by varchar(100), created_at timestamptz NOT NULL DEFAULT now(), created_by varchar(100) NOT NULL DEFAULT 'system', updated_at timestamptz NOT NULL DEFAULT now(), updated_by varchar(100) NOT NULL DEFAULT 'system', version bigint NOT NULL DEFAULT 1
);
CREATE TABLE IF NOT EXISTS audit_logs (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(), target_type varchar(100) NOT NULL, target_id varchar(100) NOT NULL, action_type varchar(50) NOT NULL, actor_id varchar(100) NOT NULL, actor_role varchar(30), request_id varchar(100), changed_summary jsonb, created_at timestamptz NOT NULL DEFAULT now()
);
