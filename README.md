# FakeFPS for Fabric: 1.21.11, 26.1, 26.1.2, 26.2, 26.3, 26.4

One folder per Minecraft version.

## Build all jars on GitHub
Upload everything here to a repo, including the hidden `.github` folder.
Open the Actions tab; each finished job has a `FakeFPS-<version>` download.
Use the jar without "sources" in its name.

## Build on a PC
Install Java 25, then run `./build-all.sh` (Windows: `build-all.bat`). All jars land in `dist/`.

### One version only
Install Java 25, open a version folder, run `./gradlew build` (Windows: `gradlew.bat build`).
The jar is in `build/libs/`.

## Install
Needs Fabric Loader and Fabric API. Mod Menu is optional.
Remove the real FPS Display mod first. 1.21.11 runs on Java 21, the 26.x versions on Java 25.

## Use
Open the menu from Mod Menu, or bind a key in Options > Controls > FakeFPS.
F3 shows real FPS and hides the fake counter.

## License

Copyright (c) 2026 Ifyouneedme_ / Vedkoch. All rights reserved. See `LICENSE`.
