# Crystal Ban - Minecraft Plugin

Crystal Ban is a fun Minecraft server plugin for Paper 1.21+ that turns diamond mining into a little party: every time a player breaks a diamond ore or deepslate diamond ore block, three cheering villager fans with friendly names such as Mehmet, Akif, Elif, Zeynep, Ali, and Ayse spawn around the miner with visible gold name tags while congratulation messages appear in chat, and the plugin also adds a police squad of invulnerable villager "officers" that can be summoned anywhere with the `/polis` command and keep showing up around players as they travel, so there is always a Polis nearby. The project is a small Java 21 Maven codebase built on the Paper/Bukkit API with Adventure chat components, and it compiles into a single jar that works out of the box with no configuration.

## Install

1. Prepare a Paper server (or compatible fork) for Minecraft 1.21 or newer with Java 21 installed.
2. Get the plugin jar, or build it yourself: install Maven, place the project files in a folder, and run `mvn package` in the project root.
3. Copy the resulting `target/plugin.jar` into your server's `plugins` folder.
4. Restart the server and run `/plugins` to confirm the plugin (registered as DiamondParty) is enabled.
5. No configuration files are needed; the plugin is active immediately.

## Use

**Diamond celebration (automatic)**

1. Mine a diamond ore or deepslate diamond ore block.
2. Three villager fans spawn around you (roughly 2.5-4 blocks away) with gold-colored name tags, stay for about 5 seconds, and then remove themselves. They are invulnerable, so nobody can hurt them.
3. Three congratulation chat lines appear for you, for example `Elif: Tebrikler <yourname>!` (the built-in lines are written in Turkish).

**Police squad (`/polis`)**

1. Run `/polis` or `/polis cagir` to spawn 3 villager police around your position, each with a blue `Polis` name tag.
2. The police are invulnerable, never despawn naturally, and do not target or attack anyone.
3. A background task runs every 2 seconds: police that end up more than 64 blocks from an online player (or in a different world) are teleported back within a few blocks of them, so officers keep appearing around players everywhere they go.
4. Run `/polis temizle` to remove every police spawned by the plugin.
5. All police are also removed automatically when the server shuts down or the plugin is disabled.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ddecc5ae-0565-4af9-873e-80f8d8a5cc40?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ddecc5ae-0565-4af9-873e-80f8d8a5cc40
