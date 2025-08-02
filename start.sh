#!/bin/sh
# Kotlin/Javaのクラスファイルを監視ビルド
./gradlew -t :classes &
# Spring Bootアプリを起動
./gradlew bootRun --no-daemon

