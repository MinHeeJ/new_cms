# Markdown CMS

마크다운 기반 콘텐츠 관리 시스템(CMS) 구현 skeleton입니다.

## 구조

- `backend/`: Java 17 + Spring Boot API
- `frontend/`: React + TypeScript + Vite UI
- `database/`: PostgreSQL schema, index, seed
- `infra/docker-compose/`: 로컬 preview compose

## 로컬 preview

```bash
cp infra/docker-compose/.env.example infra/docker-compose/.env
# 의존성 설치 후 실행
# docker compose -f infra/docker-compose/compose.yml -f infra/docker-compose/compose.local.yml up --build
```
