package dev.nitron.brushstroke.init;

import dev.nitron.brushstroke.Brushstroke;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class BrushstrokeTags {
    public static final TagKey<Item> FARM_FOODS = TagKey.of(RegistryKeys.ITEM, Brushstroke.of("farm_foods"));
}
