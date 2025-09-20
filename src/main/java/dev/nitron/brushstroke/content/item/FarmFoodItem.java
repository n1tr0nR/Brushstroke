package dev.nitron.brushstroke.content.item;

import dev.nitron.brushstroke.util.interfaces.FarmFood;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class FarmFoodItem extends Item implements FarmFood {
    public FarmFoodItem(Settings settings) {
        super(settings);
    }

    @Override
    public int getRarity(ItemStack stack) {
        return 3;
    }
}
