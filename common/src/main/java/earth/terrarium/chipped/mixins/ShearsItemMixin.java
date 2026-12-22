package earth.terrarium.chipped.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.architectury.registry.registries.DeferredRegister;
import earth.terrarium.chipped.Chipped;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.stream.Stream;

@Mixin(ShearsItem.class)
public class ShearsItemMixin {
    @ModifyReturnValue(method="createToolProperties", at = @At("RETURN"))
    private static Tool chipped$createToolProperties(Tool tool) {
        TagKey<Block> cobwebTag = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(Chipped.MOD_ID, "cobweb"));
        List<Tool.Rule> rules = Stream.concat(tool.rules().stream(), Stream.of(Tool.Rule.minesAndDrops(cobwebTag, 15.0F))).toList();
        return new Tool(rules, tool.defaultMiningSpeed(), tool.damagePerBlock());
    }

    @ModifyReturnValue(method="mineBlock", at = @At("RETURN"))
    public boolean chipped$mineBlock(boolean canMine, ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miningEntity) {
        TagKey<Block> cobwebTag = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(Chipped.MOD_ID, "cobweb"));
        return canMine || state.is(cobwebTag);
    }
}
