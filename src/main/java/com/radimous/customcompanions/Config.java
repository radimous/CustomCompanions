package com.radimous.customcompanions;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class Config {
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> NAMES;
    public static ForgeConfigSpec.BooleanValue KEEP_PATREONS;
    public static ForgeConfigSpec.EnumValue<CustomCompanions.source> SOURCE;
    public static ForgeConfigSpec.ConfigValue<String> NAME_URL;
    public static ForgeConfigSpec SPEC;

    static {
        ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
        NAMES = BUILDER
            .comment("List of player names used for skins")
            .defineList("names", List.of(), entry -> true);
        KEEP_PATREONS = BUILDER
            .comment("Spawn VH patreons alongside your configured names")
            .define("vhPatreons", true);
        NAME_URL = BUILDER
            .comment("Url of file containing names separated by newline (\\n)")
            .define("nameUrl", "");
        SOURCE = BUILDER
            .comment("Where should CustomCompanions get skin names from")
            .defineEnum("nameSource", CustomCompanions.source.CONFIG, CustomCompanions.source.values());
        SPEC = BUILDER.build();
    }
}
