#!/usr/bin/env bash

HOST=localhost
PROFILES="dev"
REMOTEDEBUG=""
while getopts "dnph:f:" opt; do
  case $opt in
    h)
      HOST=$OPTARG
      ;;
    d)
      PROFILES="${PROFILES},debug"
      REMOTEDEBUG="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,address=5005,suspend=n"
      ;;
    \?)
      exit 1
      ;;
  esac
done

java -Xdebug -Xrunjdwp:transport=dt_socket,server=y,address=5005,suspend=n -jar receiver/target/receiver-*.jar \
  --server.port=8083 \
  --spring.data.mongodb.uri=mongodb://$HOST:27017  \
  --spring.profiles.active=$PROFILES \
  --spring.data.mongodb.database=decadecrypto \