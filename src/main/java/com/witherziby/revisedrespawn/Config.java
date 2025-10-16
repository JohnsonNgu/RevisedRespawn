package com.witherziby.revisedrespawn;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = RevisedRespawn.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.BooleanValue DISABLE_BED = BUILDER
            .comment("Disable beds from setting respawn point.")
            .define("disable_beds", true);

    private static final ForgeConfigSpec.BooleanValue DISABLE_RESPAWN_ANCHOR = BUILDER
            .comment("Disable respawn anchors from setting respawn point.")
            .define("disable_respawn_anchors", true);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> BLACKLIST_DIMENSION = BUILDER
            .comment("A list of dimensions to blacklist respawn chalice use. Example: minecraft:the_end")
            .defineListAllowEmpty("blacklisted_dimensions", List.of(""), Config::validateDimension);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static boolean disableBed;
    public static boolean disableRespawnAnchor;
    public static Set<String> blacklistedDimensionTypes;

    private static boolean validateDimension(final Object obj) {
        return obj instanceof String;
    }

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        disableBed = DISABLE_BED.get();
        disableRespawnAnchor = DISABLE_RESPAWN_ANCHOR.get();

        blacklistedDimensionTypes = new HashSet<>(BLACKLIST_DIMENSION.get());

    }
}
