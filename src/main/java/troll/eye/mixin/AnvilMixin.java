package troll.eye.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public class AnvilMixin {

    @Shadow
    @Final
    private DataSlot cost;

    @ModifyConstant(
            method = "createResult",
            constant = @Constant(intValue = 40)
    )
    private int removeTooExpensiveLimit(int original) {
        return Integer.MAX_VALUE;
    }

    @Inject(method = "createResult", at = @At("TAIL"))
    private void clampCost(CallbackInfo ci) {

        if (this.cost.get() > 32) {
            this.cost.set(32);
        }
    }
}