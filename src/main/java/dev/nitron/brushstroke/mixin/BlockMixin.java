package dev.nitron.brushstroke.mixin;

import dev.nitron.brushstroke.content.data_components.FarmFoodComponent;
import dev.nitron.brushstroke.init.BrushstrokeDataComponents;
import dev.nitron.brushstroke.init.BrushstrokeTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.function.Supplier;

@Mixin(Block.class)
public abstract class BlockMixin {

    @Inject(
            method = "dropStack(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/item/ItemStack;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void brushstroke$modifyDroppedStacks(World world, BlockPos pos, ItemStack stack, CallbackInfo ci) {
        double d = (double) EntityType.ITEM.getHeight() / (double)2.0F;
        double e = (double)pos.getX() + (double)0.5F + MathHelper.nextDouble(world.random, (double)-0.25F, (double)0.25F);
        double f = (double)pos.getY() + (double)0.5F + MathHelper.nextDouble(world.random, (double)-0.25F, (double)0.25F) - d;
        double g = (double)pos.getZ() + (double)0.5F + MathHelper.nextDouble(world.random, (double)-0.25F, (double)0.25F);

        if (stack.isIn(BrushstrokeTags.FARM_FOODS)){
            stack.set(BrushstrokeDataComponents.FARM_FOOD_COMPONENT_COMPONENT_TYPE, new FarmFoodComponent(getBiasedInt(world.getRandom())));
        }

        dropStack(world, (Supplier)(() -> new ItemEntity(world, e, f, g, stack)), stack);
        ci.cancel();
    }

    @Unique
    private static void dropStack(World world, Supplier<ItemEntity> itemEntitySupplier, ItemStack stack) {
        if (world instanceof ServerWorld serverWorld) {
            if (!stack.isEmpty() && serverWorld.getGameRules().getBoolean(GameRules.DO_TILE_DROPS)) {
                ItemEntity itemEntity = (ItemEntity)itemEntitySupplier.get();
                itemEntity.setToDefaultPickupDelay();
                world.spawnEntity(itemEntity);
                return;
            }
        }
    }

    @Unique
    private static int getBiasedInt(Random random) {
        double r = random.nextDouble();

        if (r < 0.8) return 0;
        if (r < 0.95) return 1;
        if (r < 0.97) return 2;
        if (r < 0.98) return 3;
        if (r < 0.99) return 4;
        return 5;
    }
}

