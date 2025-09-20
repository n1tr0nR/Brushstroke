package dev.nitron.brushstroke;

import dev.nitron.brushstroke.content.data_components.FarmFoodComponent;
import dev.nitron.brushstroke.init.BrushstrokeBlocks;
import dev.nitron.brushstroke.init.BrushstrokeDataComponents;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Predicate;

public class Brushstroke implements ModInitializer {
	public static final String MOD_ID = "brushstroke";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		BrushstrokeDataComponents.init();
		BrushstrokeBlocks.init();

		DefaultItemComponentEvents.MODIFY.register(ctx -> {
			ctx.modify(Predicate.isEqual(Items.WHEAT), ((builder, item) -> builder.add(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE,
					new FarmFoodComponent(0))));

			ctx.modify(Predicate.isEqual(Items.BEETROOT), ((builder, item) -> builder.add(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE,
					new FarmFoodComponent(0))));

			ctx.modify(Predicate.isEqual(Items.POTATO), ((builder, item) -> builder.add(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE,
					new FarmFoodComponent(0))));

			ctx.modify(Predicate.isEqual(Items.CARROT), ((builder, item) -> builder.add(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE,
					new FarmFoodComponent(0))));

			ctx.modify(Predicate.isEqual(Items.APPLE), ((builder, item) -> builder.add(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE,
					new FarmFoodComponent(0))));
		});
	}

	public static Identifier of(String path){
		return Identifier.of(MOD_ID, path);
	}
}