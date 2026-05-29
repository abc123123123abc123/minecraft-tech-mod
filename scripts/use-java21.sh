#!/usr/bin/env bash
# Source before ./gradlew if your default `java` is not 21:
#   source scripts/use-java21.sh
if [[ -x "${HOME}/.local/jdk21/bin/java" ]]; then
  export JAVA_HOME="${HOME}/.local/jdk21"
elif command -v java21 >/dev/null 2>&1; then
  export JAVA_HOME="$(dirname "$(dirname "$(readlink -f "$(command -v java21)")")")"
elif [[ -d /usr/lib/jvm/java-21-openjdk-amd64 ]]; then
  export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
else
  echo "Java 21 not found. Install OpenJDK 21 or set JAVA_HOME manually." >&2
  return 1 2>/dev/null || exit 1
fi
export PATH="${JAVA_HOME}/bin:${PATH}"
java -version
