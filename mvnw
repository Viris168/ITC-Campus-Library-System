#!/bin/sh
# Licensed to the Apache Software Foundation (ASF) under one
# or more contributor license agreements.  See the NOTICE file
# distributed with this work for additional information
# regarding copyright ownership.  The ASF licenses this file
# to you under the Apache License, Version 2.0 (the
# "License"); you may not use this file except in compliance
# with the License.  You may obtain a copy of the License at
#
#   https://www.apache.org/licenses/LICENSE-2.0
#
# Apache Maven Wrapper startup script (only-script distributionType)

set -e

BASE_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
WRAPPER_PROPS="$BASE_DIR/.mvn/wrapper/maven-wrapper.properties"

if [ ! -f "$WRAPPER_PROPS" ]; then
  echo "Error: cannot find $WRAPPER_PROPS" >&2
  exit 1
fi

distributionUrl="$(sed -n 's/^distributionUrl=//p' "$WRAPPER_PROPS" | tr -d '\r' | sed 's/\\:/:/g')"
if [ -z "$distributionUrl" ]; then
  echo "Error: distributionUrl missing in $WRAPPER_PROPS" >&2
  exit 1
fi

distributionUrlName="${distributionUrl##*/}"
distributionUrlNameMain="$(printf '%s' "$distributionUrlName" | sed -e 's/-bin\.zip$//' -e 's/-bin\.tar\.gz$//' -e 's/\.zip$//' -e 's/\.tar\.gz$//')"

if command -v sha256sum >/dev/null 2>&1; then
  hash="$(printf '%s' "$distributionUrl" | sha256sum | awk '{print $1}')"
elif command -v shasum >/dev/null 2>&1; then
  hash="$(printf '%s' "$distributionUrl" | shasum -a 256 | awk '{print $1}')"
else
  hash="2aaba761688b1a6ea5a46e7e5f4d5406ed7a75ee8da95e5e3079863a23461c9b"
fi

MAVEN_USER_HOME="${MAVEN_USER_HOME:-$HOME/.m2}"
MAVEN_HOME_PARENT="$MAVEN_USER_HOME/wrapper/dists/$distributionUrlNameMain/$hash"

if [ -x "$MAVEN_HOME_PARENT/bin/mvn" ]; then
  MAVEN_HOME="$MAVEN_HOME_PARENT"
elif [ -x "$MAVEN_HOME_PARENT/$distributionUrlNameMain/bin/mvn" ]; then
  MAVEN_HOME="$MAVEN_HOME_PARENT/$distributionUrlNameMain"
else
  TMP_DIR="$(mktemp -d)"
  trap 'rm -rf "$TMP_DIR"' EXIT
  echo "Downloading $distributionUrl ..." >&2
  curl -fsSL "$distributionUrl" -o "$TMP_DIR/$distributionUrlName"
  mkdir -p "$MAVEN_HOME_PARENT"
  unzip -q "$TMP_DIR/$distributionUrlName" -d "$TMP_DIR/extracted"
  mv "$TMP_DIR/extracted/$distributionUrlNameMain"/* "$MAVEN_HOME_PARENT"/
  MAVEN_HOME="$MAVEN_HOME_PARENT"
fi

export MAVEN_PROJECTBASEDIR="${MAVEN_BASEDIR:-$BASE_DIR}"
exec "$MAVEN_HOME/bin/mvn" "$@"
