package dev.astral.artisan.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;

public class ArtisanModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent).setTitle(Text.literal("Artisan Config"));

            ConfigCategory general = builder.getOrCreateCategory(Text.literal("General"));
            ConfigEntryBuilder entryBuilder = builder.entryBuilder();

            general.addEntry(entryBuilder
                    .startBooleanToggle(Text.literal("Color Picker Enabled"), ArtisanConfig.colorPickerEnabled)
                    .setDefaultValue(false)
                    .setTooltip(Text.literal("Enables picking colors from blocks using middle click while holding chalk"))
                    .setSaveConsumer((Boolean value) -> ArtisanConfig.colorPickerEnabled = value)
                    .build());

            builder.setSavingRunnable(ArtisanConfig::save);

            return builder.build();
        };
    }
}