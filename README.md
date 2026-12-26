# Compost Poisonous Potato

A small NeoForge mod that makes poisonous potatoes compostable.

- Minecraft Java Edition **26.3** and NeoForge **26.3.0.119**
- The same composting chance as regular potatoes: **65%**. As in vanilla,
  an empty composter always gains its first layer.
- Also works with automated input, such as hoppers.

## Installation

For multiplayer, place the JAR in the `mods` folder of the NeoForge server
and every client, then restart them. Without the client mod, composting a
potato can also start the eating animation.

For single-player, place the JAR in the NeoForge installation's `mods` folder.
This is a mod, not a datapack.

## Building

Install Java 25 and run `gradlew.bat build` from the project directory.
The resulting JAR is in `build\libs`.
Run the in-game test with `gradlew.bat runGameTestServer`.

## License

MIT License. See [LICENSE](LICENSE).
