package io.github.benjaminl11au.fallingtimber;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

final class ConfigMigrator {
    private static final int CURRENT_VERSION = 5;
    private static final DateTimeFormatter BACKUP_TIME =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private ConfigMigrator() {
    }

    static void migrate(FallingTimberPlugin plugin) {
        Path config = plugin.getDataFolder().toPath().resolve("config.yml");
        int existingVersion = plugin.getConfig().contains("config-version", true)
                ? plugin.getConfig().getInt("config-version", 1) : 1;
        if (existingVersion > CURRENT_VERSION) {
            throw new IllegalStateException("This config.yml requires a newer FallingTimber version.");
        }

        if (Files.exists(config) && existingVersion < CURRENT_VERSION) {
            Path backupDirectory = plugin.getDataFolder().toPath().resolve("config-backups");
            Path backup = backupDirectory.resolve("config-v" + existingVersion + "-"
                    + LocalDateTime.now().format(BACKUP_TIME) + ".yml");
            try {
                Files.createDirectories(backupDirectory);
                Files.copy(config, backup, StandardCopyOption.COPY_ATTRIBUTES);
                plugin.getLogger().info("Backed up the previous configuration to "
                        + backup.getFileName() + ".");
            } catch (IOException error) {
                throw new IllegalStateException("Config backup failed. Original file unchanged.", error);
            }
        }

        // v1.1 defaults were too small for some giant vanilla trees. Preserve
        // customised limits, but safely upgrade untouched legacy defaults.
        if (existingVersion < 2) {
            if (plugin.getConfig().getInt("detection.maximum-logs", 256) == 256) {
                plugin.getConfig().set("detection.maximum-logs", 512);
            }
            if (plugin.getConfig().getInt("detection.maximum-horizontal-radius", 12) == 12) {
                plugin.getConfig().set("detection.maximum-horizontal-radius", 20);
            }
            if (plugin.getConfig().getInt("detection.maximum-vertical-distance", 64) == 64) {
                plugin.getConfig().set("detection.maximum-vertical-distance", 128);
            }
        }

        // v1.3 promotes the previously opt-in decay feature to a normal part
        // of tree felling. It remains fully configurable and can be disabled.
        if (existingVersion < 3) {
            plugin.getConfig().set("leaf-decay.enabled", true);
        }

        // Old builds checked a different release feed and displayed a full panel.
        // Back up its settings before changing to the opt-in BenjiLabs feed.
        if (existingVersion < 5) {
            var configFile = plugin.getConfig();
            configFile.set("updates.enabled", false);
            if ("BenJaminL11-AU/FallingTimber".equalsIgnoreCase(configFile.getString("updates.github-repository"))) {
                configFile.set("updates.github-repository", "BenJaminL11-AU/BenjiLabs-FallingTimber");
            }
            for (var retired : new String[]{"notify-permission-required", "only-when-update-available",
                    "notify-delay-ticks", "releases-url"}) {
                configFile.set("updates." + retired, null);
            }
        }

        if ("&8[&2FallingTimber&8] &7".equals(plugin.getConfig().getString("messages.prefix"))) {
            plugin.getConfig().set("messages.prefix", "&8[&bBenjiLabs &8| &2FallingTimber&8] &7");
        }

        plugin.getConfig().options().copyDefaults(true);
        plugin.getConfig().set("config-version", CURRENT_VERSION);
        plugin.saveConfig();
        plugin.reloadConfig();
    }
}
