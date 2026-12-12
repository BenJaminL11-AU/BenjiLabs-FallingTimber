package io.github.benjaminl11au.fallingtimber;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;

public class TimberCheck {
    public static void main(String[] args) throws Exception {
        var config = new YamlConfiguration();
        try (var reader = new InputStreamReader(TimberCheck.class.getResourceAsStream("/config.yml"), StandardCharsets.UTF_8)) {
            config.load(reader);
        }
        var defaults = TimberSettings.from(config);
        assert defaults.worldAllowed("world") && !defaults.worldAllowed("Creative");
        assert defaults.preventAxeBreaking() && defaults.requireNaturalLeaves();
        assert defaults.respectOtherPlugins() && defaults.requireRootedTree();
        assert defaults.allowedAxes().contains(Material.COPPER_AXE);
        assert TreeScanner.treeName(Material.STRIPPED_DARK_OAK_LOG).equals("Dark Oak");
        assert TreeScanner.saplingFor(Material.MANGROVE_LOG).orElseThrow() == Material.MANGROVE_PROPAGULE;
        assert TreeScanner.saplingFor(Material.PALE_OAK_LOG).orElseThrow() == Material.PALE_OAK_SAPLING;
        config.set("worlds.mode", "whitelist");
        config.set("felling.blocks-per-tick", 0);
        var custom = TimberSettings.from(config);
        assert custom.worldAllowed("Creative") && !custom.worldAllowed("world");
        assert custom.blocksPerTick() == 1;
        System.out.println("Timber settings and replant checks passed.");
    }
}
