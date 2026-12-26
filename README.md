# Compost Poisonous Potato

A small NeoForge and Fabric mod that makes poisonous potatoes compostable.

- Minecraft Java Edition **26.3**, with either NeoForge **26.3.0.119** or
  Fabric Loader **0.20.1** and Fabric API **0.170.0+26.3**
- The same composting chance as regular potatoes: **65%**. As in vanilla,
  an empty composter always gains its first layer.
- Also works with automated input, such as hoppers.

## Installation

For multiplayer, use the same mod loader on the server and every client.
Place the corresponding JAR in each `mods` folder, then restart them.
Fabric installations also require Fabric API. Without the client mod,
composting a potato can also start the eating animation.

For single-player, place the matching JAR in the NeoForge or Fabric
installation's `mods` folder. This is a mod, not a datapack.

## Building

Run `gradlew.bat build` from the project directory using Java 21 or newer.
Gradle selects Java 25 for the build and downloads it if necessary.
The NeoForge JAR is in `build\libs`, and the Fabric JAR is in
`fabric\build\libs`. Their filenames end in `-neoforge.jar` and `-fabric.jar`
respectively. Build either separately with `gradlew.bat :build` or
`gradlew.bat :fabric:build`.

Run the in-game tests with `gradlew.bat :runGameTestServer` for NeoForge or
`gradlew.bat :fabric:runGameTest` for Fabric. Launch development clients with
`gradlew.bat :runClient` for NeoForge or `gradlew.bat :fabric:runClient` for
Fabric.

## License

MIT License. See [LICENSE](LICENSE).
