#!/usr/bin/env bash
set -euo pipefail
appium --address 127.0.0.1 --port 4723 > appium.log 2>&1 &
pid=$!
trap 'kill "$pid" 2>/dev/null || true' EXIT
for i in $(seq 1 60); do
  if curl -fsS http://127.0.0.1:4723/status > /dev/null; then break; fi
  sleep 2
done
curl -fsS http://127.0.0.1:4723/status > /dev/null
export MOBILE_APP="$GITHUB_WORKSPACE/demo.apk"
export MOBILE_DEVICE=Android
mvn -B clean test -Pmobile
