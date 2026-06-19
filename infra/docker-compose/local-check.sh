#!/usr/bin/env bash
set -euo pipefail

echo "[check] backend tests: mvn test"
(cd ../../backend && mvn test)
echo "[check] frontend tests/build: npm test && npm run build"
(cd ../../frontend && npm test && npm run build)
echo "[check] license/vulnerability gate placeholder: review_status must be present before production deploy"
