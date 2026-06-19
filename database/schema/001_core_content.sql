CREATE EXTENSION IF NOT EXISTS pgcrypto;
CREATE TABLE IF NOT EXISTS folders (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(), parent_id uuid REFERENCES folders(id), name varchar(200) NOT NULL, active boolean NOT NULL DEFAULT true, display_order integer NOT NULL DEFAULT 1,
  created_at timestamptz NOT NULL DEFAULT now(), created_by varchar(100) NOT NULL DEFAULT 'system', updated_at timestamptz NOT NULL DEFAULT now(), updated_by varchar(100) NOT NULL DEFAULT 'system', version bigint NOT NULL DEFAULT 1,
  CONSTRAINT uq_folders_parent_name UNIQUE(parent_id, name), CONSTRAINT uq_folders_parent_order UNIQUE(parent_id, display_order)
);
CREATE TABLE IF NOT EXISTS documents (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(), folder_id uuid NOT NULL REFERENCES folders(id), title varchar(300) NOT NULL, markdown_body text NOT NULL DEFAULT '', published_title varchar(300), published_body text,
  status varchar(20) NOT NULL CHECK(status IN ('DRAFT','REVIEWED','PUBLISHED','UNPUBLISHED','DELETED')), display_order integer NOT NULL DEFAULT 1,
  published_at timestamptz, published_by varchar(100), unpublished_at timestamptz, deleted_at timestamptz, deleted_by varchar(100),
  created_at timestamptz NOT NULL DEFAULT now(), created_by varchar(100) NOT NULL DEFAULT 'system', updated_at timestamptz NOT NULL DEFAULT now(), updated_by varchar(100) NOT NULL DEFAULT 'system', version bigint NOT NULL DEFAULT 1,
  CONSTRAINT uq_documents_folder_order UNIQUE(folder_id, display_order)
);
