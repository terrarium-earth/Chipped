package earth.terrarium.chipped.client.fabric;

import earth.terrarium.chipped.client.item.ChippedItemModel;
import earth.terrarium.chipped.client.network.ClientNetwork;
import earth.terrarium.chipped.client.preview.FakeLevelPreviewRenderer;
import earth.terrarium.chipped.client.screens.WorkbenchScreen;
import earth.terrarium.chipped.common.registry.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.PictureInPictureRendererRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;

public class ChippedClientFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Registry.register(BuiltInClientRegistries.ITEM_MODEL_TYPE, ChippedItemModel.ID, ChippedItemModel.Unbaked.CODEC);
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.WORKBENCH.get(), WorkbenchScreen::new);
        PictureInPictureRendererRegistry.register(_ -> new FakeLevelPreviewRenderer());
        ClientPlayConnectionEvents.DISCONNECT.register((_, _) -> ClientNetwork.handleServerLeave());
    }
}
