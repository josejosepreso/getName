#!/bin/sh

[ -z "$1" ] && exit 0
[ $1 = "build" ] && javac -Xlint:preview --enable-preview --source 21 Main.java
[ $1 = "run" ] && java --enable-preview Main
