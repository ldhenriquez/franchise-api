#!/usr/bin/env sh
# Maven Wrapper - minimal script.
# Downloads maven-wrapper.jar if missing, then runs Maven with the specified distribution.

set -eu

MVNW_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
WRAPPER_DIR="$MVNW_DIR/.mvn/wrapper"
PROPS_FILE="$WRAPPER_DIR/maven-wrapper.properties"
JAR_FILE="$WRAPPER_DIR/maven-wrapper.jar"

if [ ! -f "$PROPS_FILE" ]; then
  echo "Missing $PROPS_FILE" >&2
  exit 1
fi

# Read wrapperUrl from properties
WRAPPER_URL="$(grep -E '^wrapperUrl=' "$PROPS_FILE" | cut -d'=' -f2-)"
DIST_URL="$(grep -E '^distributionUrl=' "$PROPS_FILE" | cut -d'=' -f2-)"

mkdir -p "$WRAPPER_DIR"

download() {
  url="$1"
  out="$2"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL "$url" -o "$out"
  elif command -v wget >/dev/null 2>&1; then
    wget -q "$url" -O "$out"
  else
    echo "Need curl or wget to download $url" >&2
    exit 1
  fi
}

if [ ! -f "$JAR_FILE" ]; then
  echo "Downloading Maven Wrapper jar..."
  download "$WRAPPER_URL" "$JAR_FILE"
fi

# Run wrapper
exec java ${JAVA_OPTS:-} -jar "$JAR_FILE" -Dmaven.multiModuleProjectDirectory="$MVNW_DIR" -Dmaven.wrapper.distributionUrl="$DIST_URL" "$@"
