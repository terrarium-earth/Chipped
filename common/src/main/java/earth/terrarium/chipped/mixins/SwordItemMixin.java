package earth.terrarium.chipped.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import earth.terrarium.chipped.Chipped;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.stream.Stream;

@Mixin(SwordItem.class)
public class SwordItemMixin {
    @ModifyReturnValue(method="createToolProperties", at = @At("RETURN"))
    private static Tool chipped$createToolProperties(Tool tool) {
        TagKey<Block> cobwebTag = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(Chipped.MOD_ID, "cobweb"));
        List<Tool.Rule> rules = Stream.concat(tool.rules().stream(), Stream.of(Tool.Rule.minesAndDrops(cobwebTag, 15.0F))).toList();
        return new Tool(rules, tool.defaultMiningSpeed(), tool.damagePerBlock());
    }
}
