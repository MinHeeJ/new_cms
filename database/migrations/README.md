# Database migration order

1. `database/schema/001_core_content.sql`
2. `database/schema/002_attachment_audit.sql`
3. `database/schema/003_operations_data.sql`
4. `database/schema/004_project_management.sql`
5. `database/indexes/search_indexes.sql`
6. `database/seeds/local_seed.sql` 또는 `database/seeds/performance_seed.sql`
