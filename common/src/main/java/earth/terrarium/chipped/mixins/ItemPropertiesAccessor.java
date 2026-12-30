package earth.terrarium.chipped.mixins;

import net.minecraft.resources.DependantName;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Item.Properties.class)
public interface ItemPropertiesAccessor {

    @Mutable
    @Accessor("model")
    void chipped$setModel(DependantName<Item, Identifier> model);
}
