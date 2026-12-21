package earth.terrarium.chipped.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(
        method = "trapdoorUsableAsLadder",
        at = @At("HEAD"),
        cancellable = true
    )
    private void chipped$trapdoorUsableAsLadder(BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!(Boolean)state.getValue(TrapDoorBlock.OPEN)) {
            return;
        } else {
            if((Object) this instanceof LivingEntity entity) {
                BlockState blockState = entity.level().getBlockState(pos.below());
                cir.setReturnValue(blockState.getBlock() instanceof LadderBlock && blockState.getValue(LadderBlock.FACING) == state.getValue(TrapDoorBlock.FACING));
            }
        }
    }
}
