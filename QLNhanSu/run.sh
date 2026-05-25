#!/usr/bin/env bash
set -e
mkdir -p out
javac -encoding UTF-8 -d out src/com/qlns/Main.java src/com/qlns/model/*.java src/com/qlns/data/*.java src/com/qlns/ui/*.java
java -cp out com.qlns.Main
