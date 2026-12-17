# Build prerequisites

Install Python 3.8+ and a **full JDK 8**, not just a JRE. The JDK is not included; the other build/test libraries are under `tools/deps/`.

Validated on Linux x86-64 with Eclipse Temurin 8u442-b06. [Download that JDK](https://github.com/adoptium/temurin8-binaries/releases/download/jdk8u442-b06/OpenJDK8U-jdk_x64_linux_hotspot_8u442b06.tar.gz). SHA-256: `5b0a0145e7790552a9c8767b4680074c4628ec276e5bb278b61d85cf90facafa`.

For another OS/CPU use a matching [Temurin 8 JDK](https://adoptium.net/temurin/releases/?version=8), and pass the installed JDK folder to `--jdk` (or set `JAVA_HOME`). Paths with spaces should be quoted.

This release was rebuilt with [Azul Zulu JDK 8u442 for Linux x86-64](https://cdn.azul.com/zulu/bin/zulu8.84.0.15-ca-jdk8.0.442-linux_x64.tar.gz). SHA-256: `6e3bd4d911e6eb2d14e0b48e622b6909c76add0b51c51d11f5c2c3d2a045bcf3`.
