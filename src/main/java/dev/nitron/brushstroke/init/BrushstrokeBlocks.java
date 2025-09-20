package dev.nitron.brushstroke.init;

import dev.nitron.brushstroke.Brushstroke;
import dev.nitron.brushstroke.content.block.CropBlock;
import dev.nitron.brushstroke.content.block.CropFarmlandBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class BrushstrokeBlocks {

    public static Block CROP_BLOCK;
    public static Block CROP_FARMLAND_BLOCK;

    public static void init() {
        CROP_BLOCK = register("crop_block", new CropBlock(AbstractBlock.Settings.copy(Blocks.DIRT)));
        CROP_FARMLAND_BLOCK = register("crop_farmland_block", new CropFarmlandBlock(AbstractBlock.Settings.copy(Blocks.FARMLAND)));
    }

    private static Block register(String name, Block block){
        Registry.register(Registries.BLOCK, Brushstroke.of(name), block);
        Registry.register(Registries.ITEM, Brushstroke.of(name), new BlockItem(block, new Item.Settings()));
        return block;
    }
}
