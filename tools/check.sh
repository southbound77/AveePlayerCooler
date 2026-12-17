#!/bin/bash
# Compile check without waiting for GitHub.
#   tools/check.sh          everything this machine can do: source check, then a real compile if it can
#   tools/check.sh quick    source check only (a few seconds, needs no Android SDK or internet)
#   tools/check.sh apk      also builds the debug APK
# The real compile needs the Android SDK (ANDROID_HOME) and access to dl.google.com,
# repo.maven.apache.org, plugins.gradle.org and jitpack.io, or libraries Gradle already downloaded.
set -uo pipefail
cd "$(dirname "$0")/.."
python3 tools/check.py || exit 1
[ "${1:-}" = quick ] && exit 0
SDK=${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$(sed -n 's/^sdk.dir=//p' local.properties 2>/dev/null)}}
if [ ! -d "${SDK:-/nowhere}/platforms/android-35" ]; then
  echo "NOT COMPILED: no Android SDK (platform 35) here, so only the source check ran."; exit 2
fi
export ANDROID_HOME=$SDK
TASKS=":vizengine:compileDebugJavaWithJavac :app:compileDebugJavaWithJavac"
[ "${1:-}" = apk ] && TASKS=assembleDebug
gradle $TASKS --console=plain -q 2>&1 | tee /tmp/vizee-compile.log | grep -vE "^(Note|warning):" 
R=${PIPESTATUS[0]}
[ $R -eq 0 ] && echo "compiled" || echo "COMPILE FAILED (full log: /tmp/vizee-compile.log)"
exit $R
