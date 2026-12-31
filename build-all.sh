#!/bin/sh
# Builds every version and collects the jars in dist/
cd "$(dirname "$0")" || exit 1
mkdir -p dist
for v in 1.21.11 26.1 26.1.2 26.2 26.3 26.4; do
  (cd "$v" && ./gradlew build) || { echo "Build failed for $v"; exit 1; }
  find "$v/build/libs" -name "*.jar" ! -name "*-sources.jar" -exec cp {} dist/ \;
done
echo "Done. Jars are in dist/"
