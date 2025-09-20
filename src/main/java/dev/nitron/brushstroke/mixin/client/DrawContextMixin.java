package dev.nitron.brushstroke.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.nitron.brushstroke.client.rendering.AdvancedTooltipBackgroundRenderer;
import dev.nitron.brushstroke.init.BrushstrokeDataComponents;
import dev.nitron.brushstroke.util.interfaces.FarmFood;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.ScreenHandlerProvider;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(HandledScreen.class)
public abstract class DrawContextMixin<T extends ScreenHandler> extends Screen implements ScreenHandlerProvider<T> {
    @Shadow @Nullable protected Slot focusedSlot;

    @Shadow @Final protected T handler;

    @Shadow protected abstract boolean isItemTooltipSticky(ItemStack item);

    @Shadow protected abstract List<Text> getTooltipFromItem(ItemStack stack);

    protected DrawContextMixin(Text title) {
        super(title);
    }

    @Inject(method = "drawMouseoverTooltip", at = @At(value = "HEAD"), cancellable = true)
    private void brushstroke$changeToAdvanced(DrawContext context, int x, int y, CallbackInfo ci){
        if (this.focusedSlot != null && this.focusedSlot.hasStack()) {
            ItemStack itemStack = this.focusedSlot.getStack();
            if (this.handler.getCursorStack().isEmpty() || this.isItemTooltipSticky(itemStack)) {
                if (itemStack.get(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE) != null){
                    AdvancedTooltipBackgroundRenderer renderer = new AdvancedTooltipBackgroundRenderer(context);
                    renderer.drawTooltip(this.textRenderer, this.getTooltipFromItem(itemStack), itemStack.getTooltipData(), x, y, (Identifier)itemStack.get(DataComponentTypes.TOOLTIP_STYLE), itemStack.get(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE).rarity());
                    ci.cancel();
                }
            }
        }
    }
}
