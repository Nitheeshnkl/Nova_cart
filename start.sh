#!/bin/bash
export JAVA_HOME=/nix/store/c8hr2f0b0dm685yx1dkp6bw24bpx495n-graalvm19-ce-22.3.1
exec java -jar novacart-registry/target/novacart-registry.jar --server.port=5000
