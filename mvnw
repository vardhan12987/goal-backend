#!/bin/sh
find_maven_basedir() {(
  if [ -z "$1" ]; then echo "Path not specified"; return 1; fi
  basedir="$1"; wdir="$1"
  while [ "$wdir" != '/' ]; do
    if [ -d "$wdir"/.mvn ]; then basedir=$wdir; break; fi
    wdir=$(cd "$wdir/.."; pwd)
  done
  printf '%s' "$(cd "$basedir"; pwd)"
)}
BASE_DIR=$(find_maven_basedir "$(dirname "$0")")
MAVEN_PROJECTBASEDIR=${MAVEN_BASEDIR:-"$BASE_DIR"}
exec "$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar" "$@"
