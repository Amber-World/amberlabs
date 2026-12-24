package org.amberworld.amberlabs.mixin;

import net.minecraft.world.inventory.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AbstractContainerMenu.class)
public abstract class InventoryMenuSizeReduction{

    @ModifyConstant(method = "addInventoryExtendedSlots", constant = @Constant(intValue = 3))
    protected int shrinkExtendedInventory(int constant) {
        return 1;
    }

    @ModifyConstant(method = "addStandardInventorySlots", constant = @Constant(intValue = 58))
    protected int shrinkExtendedInventory2(int constant) {
        return constant-36;
    }
}
