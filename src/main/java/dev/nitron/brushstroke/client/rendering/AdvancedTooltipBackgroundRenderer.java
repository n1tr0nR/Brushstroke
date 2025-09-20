package dev.nitron.brushstroke.client.rendering;

import dev.nitron.brushstroke.Brushstroke;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.HoveredTooltipPositioner;
import net.minecraft.client.gui.tooltip.TooltipBackgroundRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2ic;

import java.util.List;
import java.util.Optional;

@Environment(EnvType.CLIENT)
public class AdvancedTooltipBackgroundRenderer extends TooltipBackgroundRenderer {
    private final DrawContext context;

    public AdvancedTooltipBackgroundRenderer(DrawContext context) {
        this.context = context;
    }

    public void drawTooltip(TextRenderer textRenderer, List<Text> text, Optional<TooltipData> data, int x, int y, @Nullable Identifier texture, int count) {
        text.add(1, Text.of("         "));
        List<TooltipComponent> list = (List)text.stream().map(Text::asOrderedText).map(TooltipComponent::of).collect(Util.toArrayList());
        data.ifPresent((datax) -> list.add(list.isEmpty() ? 0 : 1, TooltipComponent.of(datax)));
        this.drawTooltip(textRenderer, list, x, y, HoveredTooltipPositioner.INSTANCE, texture, false, count);
    }

    private void drawTooltip(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y, TooltipPositioner positioner, @Nullable Identifier texture, boolean focused, int count) {
        if (!components.isEmpty()) {
            if (context.tooltipDrawer == null || focused) {
                context.tooltipDrawer = () -> this.drawTooltipImmediately(textRenderer, components, x, y, positioner, texture, count);
            }
        }
    }

    public void drawTooltipImmediately(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y, TooltipPositioner positioner, @Nullable Identifier texture, int count) {
        int i = 0;
        int j = components.size() == 1 ? -2 : 0;

        for(TooltipComponent tooltipComponent : components) {
            int k = tooltipComponent.getWidth(textRenderer);
            if (k > i) {
                i = k;
            }

            j += tooltipComponent.getHeight(textRenderer);
        }

        int l = i;
        int m = j;
        Vector2ic vector2ic = positioner.getPosition(context.getScaledWindowWidth(), context.getScaledWindowHeight(), x, y, i, j);
        int n = vector2ic.x();
        int o = vector2ic.y();
        context.getMatrices().pushMatrix();
        TooltipBackgroundRenderer.render(context, n, o, i, j, texture);

        context.drawTexture(RenderPipelines.GUI_TEXTURED, Brushstroke.of("textures/gui/sprites/farming/stats.png"), x + 12, y - 2, 0, 11, 35, 11, 48, 48);

        for (int b = 0; b < count; b++){
            context.drawTexture(RenderPipelines.GUI_TEXTURED, Brushstroke.of("textures/gui/sprites/farming/stats.png"), x + 15 + (b * 6), y + 1, 0, 22, 5, 5, 48, 48);
        }

        int p = o;

        for(int q = 0; q < components.size(); ++q) {
            TooltipComponent tooltipComponent2 = (TooltipComponent)components.get(q);
            tooltipComponent2.drawText(context, textRenderer, n, p);
            p += tooltipComponent2.getHeight(textRenderer) + (q == 0 ? 2 : 0);
        }

        p = o;

        for(int q = 0; q < components.size(); ++q) {
            TooltipComponent tooltipComponent2 = (TooltipComponent)components.get(q);
            tooltipComponent2.drawItems(textRenderer, n, p, l, m, context);
            p += tooltipComponent2.getHeight(textRenderer) + (q == 0 ? 2 : 0);
        }

        context.getMatrices().popMatrix();
    }
}
