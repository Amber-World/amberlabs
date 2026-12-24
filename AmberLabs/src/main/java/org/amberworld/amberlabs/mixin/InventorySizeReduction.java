package org.amberworld.amberlabs.mixin;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Inventory.class)
public class InventorySizeReduction {
    @Shadow @Final private NonNullList<ItemStack> items;

    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 36))
    private static int shrinkInventory(int value) {
        return 18; // 67
    }
    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void logery(CallbackInfo ci) {
        System.out.println();
    }
}
