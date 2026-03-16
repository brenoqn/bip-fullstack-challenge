#!/bin/sh
# ----------------------------------------------------------------------------
# Maven Wrapper Startup Script for POSIX
# ----------------------------------------------------------------------------

set -euf

BASE_DIR=$(cd "$(dirname "$0")"; pwd -P)

WRAPPER_JAR="$BASE_DIR/.mvn/wrapper/maven-wrapper.jar"
if [ ! -r "$WRAPPER_JAR" ]; then
  echo "Baixando Maven Wrapper..."
  if command -v javac >/dev/null 2>&1; then
    (cd "$BASE_DIR" && javac .mvn/wrapper/MavenWrapperDownloader.java)
    (cd "$BASE_DIR" && java -cp .mvn/wrapper MavenWrapperDownloader "$BASE_DIR")
  else
    echo "javac não encontrado. Instale um JDK para usar o Maven Wrapper."
    exit 1
  fi
fi

JAVA_EXEC="${JAVA_HOME:-}/bin/java"
if [ ! -x "$JAVA_EXEC" ]; then
  JAVA_EXEC="java"
fi

exec "$JAVA_EXEC" -classpath "$WRAPPER_JAR" -Dmaven.multiModuleProjectDirectory="$BASE_DIR" org.apache.maven.wrapper.MavenWrapperMain "$@"
