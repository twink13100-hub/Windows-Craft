# Windows Craft 0.1.0

Minecraft Java 1.21.1 / Fabric / Java 21.

## Prototype features
- Craftable Windows Craft Computer block.
- Right-clicking the computer opens a simulated boot sequence.
- BIOS/POST stage, virtual RAM and disk labels, boot progress.
- A simple simulated Windows 10 desktop with Start, Notepad and Shut Down buttons.

## Build
1. Install JDK 21.
2. Install a compatible Gradle distribution (Gradle 8.10.x recommended).
3. Open this folder in IntelliJ IDEA or a terminal.
4. Run `gradle build`.
5. The mod JAR will be in `build/libs/`.

Copy the main JAR into `.minecraft/mods` together with Fabric API.

This is a game simulation, not a copy of Microsoft's Windows operating system.
