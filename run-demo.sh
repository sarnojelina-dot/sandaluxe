#!/bin/sh
set -e
cd "$(dirname "$0")"
mkdir -p build/classes
javac -encoding UTF-8 -source 8 -target 8 -cp 'lib/*' -d build/classes src/sandaluxe/*.java
cp -R src/sandaluxe/images build/classes/sandaluxe/
java -cp 'build/classes:lib/*' sandaluxe.Main
