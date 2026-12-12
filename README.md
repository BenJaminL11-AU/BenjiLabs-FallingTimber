# BenjiLabs-FallingTimber

Fells natural trees with an axe, with per-player settings, fast leaf decay and statistics.

[Releases](https://github.com/BenJaminL11-AU/BenjiLabs-FallingTimber/releases) · Paper 26.4 · Java 25

## Install or upgrade

Stop the server and back up the world and plugin data together. Remove previous FallingTimber and BenjiLabs-FallingTimber JARs, place `BenjiLabs-FallingTimber-1.5.2.jar` in `plugins/` and restart Paper. This plugin runs independently.

On the first run, if `plugins/BenjiLabs-FallingTimber/` is absent or empty, the plugin copies the original `plugins/FallingTimber/` data there. The old folder is retained. For later changes, edit the BenjiLabs folder.

## Join messages and updates

On each join the player sees **BenjiLabs-FallingTimber has loaded.** The message is private. To hide it, set `show-load-message` to `false`.

The following defaults are in `plugins/BenjiLabs-FallingTimber/config.yml`.

```yaml
show-load-message: true
updates:
  enabled: false
  github-repository: 'BenJaminL11-AU/BenjiLabs-FallingTimber'
  check-interval-hours: 6
  notify-on-join: true
```

To enable update checks, change `updates.enabled` to `true` and restart. The plugin checks GitHub in the background on startup and every six hours. Players with `fallingtimber.update-notify` (operators by default) get a clickable alert on join only when a cached release is newer. Joins never trigger network requests. No updates are installed automatically.

The version 5 migration backs up earlier settings in `config-backups/`, disables the old release check and retires the full join panel. Check the repository setting before enabling updates if you previously used a custom repository.

## Plugin features

FallingTimber is a lightweight Paper 26.4 plugin that fells a whole natural
tree when a player breaks one log with an allowed axe. Logs fall in a controlled
top-down cascade, use normal drops, respect axe durability and protection
plugins, and are guarded by conservative structure detection.

## Highlights

- Natural-tree detection using connected logs, non-persistent leaves and rooted
  ground checks.
- Protection against flat log structures, oversized trees, concurrent chopping
  and optionally logs touching doors, beds, containers, signs or workstations.
- Persistent player `/timber toggle` and `/timber debug` preferences.
- Independent persistent `/timber leaves` preference for each player.
- Per-world blacklist or whitelist and configurable allowed axes.
- Axe durability pre-check, optional enchantment/name requirements, TPS guard,
  cooldown, rate limit and distance cancellation.
- Batched felling, safe repeated-pass leaf decay, sounds, particles and action-bar
  progress.
- Optional single- and 2x2-tree replanting.
- Player statistics, leaderboards and admin tree inspection.
- Optional cached GitHub release checks and operator update notifications.
- Automatic configuration migration with timestamped backups.

## Requirements

- Paper 26.4
- Java 25 or newer as required by Paper 26.4

## Configuration

Edit `plugins/BenjiLabs-FallingTimber/config.yml` and run `/timber reload` after changes. Player preferences and statistics are stored in `player-data.yml`.

## Commands

| Command | Purpose |
| --- | --- |
| `/timber toggle` | Persistently enable or disable tree felling for yourself. |
| `/timber leaves on\|off\|toggle\|status` | Control fast leaves for trees you chop. |
| `/timber global on\|off\|toggle\|status` | Control server-wide tree felling. |
| `/timber global leaves on\|off\|toggle\|status` | Control server-wide fast leaves. |
| `/timber global leaves speed <preset>` | Set slow, normal, fast, very-fast or instant decay. |
| `/timber status` | Show your current FallingTimber state. |
| `/timber debug` | Toggle action-bar rejection explanations. |
| `/timber inspect` | Inspect the targeted log and explain tree detection. |
| `/timber stats [player]` | Show saved tree and log statistics. |
| `/timber top` | Show the top five tree fellers. |
| `/timber version` | Show the installed version and cached release status. |
| `/timber reload` | Reload configuration. |
| `/timber help` | Show command help. |

Aliases include `/fallingtimber`, `/timber`, `/ftimber`.

## Permissions

| Permission | Default | Purpose |
| --- | --- | --- |
| `fallingtimber.use` | Everyone | Fell detected trees. |
| `fallingtimber.command` | Everyone | Use FallingTimber commands. |
| `fallingtimber.reload` | Operators | Reload configuration. |
| `fallingtimber.inspect` | Operators | Inspect targeted trees. |
| `fallingtimber.stats.others` | Operators | View another player's statistics. |
| `fallingtimber.update-notify` | Operators | Receive new version alerts. |
| `fallingtimber.global` | Operators | Change the global state from in-game or console. |

## Important configuration areas

- `worlds`: blacklist or whitelist specific worlds.
- `detection`: natural-tree and structure safeguards.
- `tools`: allowed axes, durability protection and optional item requirements.
- `safety`: minimum TPS, cooldown, rate limit and cancellation distance.
- `effects`: progress, sounds and particles.
- `replant`: delayed single/2x2 sapling replacement.
- `leaf-decay`: delayed, batched removal of unsupported natural leaves. It is
  enabled by default and retries in safe passes as Minecraft updates leaf support.
- `statistics`: persistent player stats.
- `updates`: optional GitHub release checks and operator alerts.

The stricter nearby-building-block check is available but disabled by default,
as a naturally grown tree close to a house may legitimately touch a sign, door
or container.

## Compatibility and limits

- Use a Paper server with Java 25. Check protection plugins on a staging world. Additional log breaks fire a block break event by default. Optional replanting directly places saplings and is disabled by default.
- Nether wart blocks do not expose Minecraft's natural/player-placed leaf flag.
  Strict natural-leaf detection therefore leaves Nether fungi untouched.
- Trees of the same log type that physically touch may be detected together.
  The size, radius, shape and optional building-block checks limit the risk.


## Build and release

Use JDK 25 with `.\gradlew.bat clean build` in PowerShell or `sh gradlew clean build` on Linux and macOS. The build runs assertion checks and writes the JAR to `build/libs/`. The compile target is Paper API 26.4 build 64 alpha.

For a new release, update the version in `src/main/resources/plugin.yml`, build and commit. Publish a GitHub release tagged `vX.Y.Z` with its matching JAR attached.

## Compatibility

This is an independent Paper plugin. It is not affiliated with Mojang or Microsoft. The build targets an alpha Paper API. Test on a copy of your world before deployment.
