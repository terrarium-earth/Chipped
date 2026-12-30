package earth.terrarium.chipped.common.items;

import earth.terrarium.chipped.Chipped;
import earth.terrarium.chipped.mixins.ItemPropertiesAccessor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class ChippedBlockItemProperties extends Item.Properties {

    private static final Identifier BLOCK = Chipped.id("block");

    public static ChippedBlockItemProperties model() {
        var properties = new ChippedBlockItemProperties();
        properties.useBlockDescriptionPrefix();
        ((ItemPropertiesAccessor) properties).chipped$setModel(_ -> BLOCK);
        return properties;
    }

    public static ChippedBlockItemProperties base() {
        var properties = new ChippedBlockItemProperties();
        properties.useBlockDescriptionPrefix();
        return properties;
    }
}
