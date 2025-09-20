package dev.nitron.brushstroke.init;

import dev.nitron.brushstroke.Brushstroke;
import dev.nitron.brushstroke.content.data_components.FarmFoodComponent;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.UnaryOperator;

public class BrushstrokeDataComponents {
    public static void init(){
    }

    public static final ComponentType<FarmFoodComponent> FARM_FOOD_COMPONENT_COMPONENT_TYPE = registerComponent("farm_food",
            (signalscopeComponentBuilder -> signalscopeComponentBuilder.codec(FarmFoodComponent.CODEC)));

    private static <T> ComponentType<T> registerComponent(String id, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE, Brushstroke.of(id), (builderOperator.apply(ComponentType.builder())).build());
    }
}
