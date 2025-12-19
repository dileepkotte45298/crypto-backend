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

java -Xdebug -Xrunjdwp:transport=dt_socket,server=y,address=5005,suspend=n -jar web-server/target/web-server-*.jar \
  --server.port=8082 \
  --spring.profiles.active=$PROFILES \
#  --spring.data.mongodb.uri=mongodb://dileepkotte:dileep@findwork.b2r26.mongodb.net/myFirstDatabase?retryWrites=true&w=majority  \
#  --spring.data.mongodb.database=decadecrypto \