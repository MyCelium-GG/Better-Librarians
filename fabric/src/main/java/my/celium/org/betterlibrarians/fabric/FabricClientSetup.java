package my.celium.org.betterlibrarians.fabric;

import my.celium.org.command.Arguments;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;

import my.celium.org.betterlibrarians.VillagerDataStore;
import my.celium.org.betterlibrarians.BetterLibrariansMod;
import my.celium.org.betterlibrarians.client.LibrarianClient;
import my.celium.org.betterlibrarians.client.LookTitleCard;
import my.celium.org.betterlibrarians.client.RenameActions;
import my.celium.org.betterlibrarians.client.VillagerCatalog;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import my.celium.org.betterlibrarians.client.RestockClient;
import my.celium.org.betterlibrarians.client.TradeScreenRestock;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.resources.Identifier;

/** Fabric client setup, only with Mycel installed. */
final class FabricClientSetup {
    private static final String HUD_PATH = "hud";
    private static final String COMMAND_ROOT = "vname";
    private static final String ARGUMENT_NAME = "name";
    private static final String LITERAL_CLEAR = "clear";
    private static final Identifier HUD_ID =
            Identifier.fromNamespaceAndPath(BetterLibrariansMod.ID, HUD_PATH);

    private FabricClientSetup() {
    }

    // The screen and HUD callbacks lost their mouse/timer arguments in 26.4; the overloads below
    // let one method reference fit either shape.
    private static void afterMerchant(Screen screen, GuiGraphicsExtractor gfx) {
        if (screen instanceof MerchantScreen merchant) {
            VillagerCatalog.recordScreen(merchant);
            TradeScreenRestock.render(merchant, gfx);
        }
    }

    private static void afterMerchant(Screen screen, GuiGraphicsExtractor gfx, int mouseX, int mouseY, float tick) {
        afterMerchant(screen, gfx);
    }

    private static void hud(GuiGraphicsExtractor gfx) {
        LookTitleCard.render(gfx);
    }

    private static void hud(GuiGraphicsExtractor gfx, DeltaTracker tracker) {
        LookTitleCard.render(gfx);
    }

    static void start() {
        VillagerDataStore.load();
        KeyMappingHelper.registerKeyMapping(LibrarianClient.OPEN_KEY);
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof MerchantScreen merchant) {
                ScreenEvents.afterExtract(merchant).register(FabricClientSetup::afterMerchant);
            }
        });
        HudElementRegistry.addLast(HUD_ID, FabricClientSetup::hud);
        ClientTickEvents.END_CLIENT_TICK.register(client -> LibrarianClient.tick(client));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> RestockClient.clear());
        ClientCommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess) -> {
                    dispatcher.register(buildCommand());
                    dispatcher.register(LiteralArgumentBuilder.<FabricClientCommandSource>literal(LibrarianClient.COMMAND)
                            .executes(context -> LibrarianClient.requestList()));
                });
    }

    private static LiteralArgumentBuilder<FabricClientCommandSource> buildCommand() {
        return LiteralArgumentBuilder.<FabricClientCommandSource>literal(COMMAND_ROOT)
                .then(RequiredArgumentBuilder.<FabricClientCommandSource, String>argument(
                                ARGUMENT_NAME, Arguments.greedyString())
                        .executes(context -> deliver(context.getSource(),
                                RenameActions.setName(StringArgumentType.getString(context, ARGUMENT_NAME)))))
                .then(LiteralArgumentBuilder.<FabricClientCommandSource>literal(LITERAL_CLEAR)
                        .executes(context -> deliver(context.getSource(), RenameActions.clearName())));
    }

    private static int deliver(FabricClientCommandSource source, RenameActions.Result result) {
        if (result.success()) {
            source.sendFeedback(result.message());
        } else {
            source.sendError(result.message());
        }
        return result.code();
    }
}