package madisonn.staffhelpermod.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import madisonn.staffhelpermod.commands.utils.SkinGrabberCommand;
import madisonn.staffhelpermod.config.Configs;
import net.fabricmc.fabric.api.client.command.v2.*;
import net.minecraft.client.Minecraft;

import java.util.function.Supplier;

public class CommandRegistry {
    public static void registerCommands() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, ignored) -> {
            dispatcher.register(commands("staffhelp"));
            dispatcher.register(commands("sh"));
        });
    }

    private static LiteralArgumentBuilder<FabricClientCommandSource> commands(String commandName) {
        LiteralArgumentBuilder<FabricClientCommandSource> root = ClientCommandManager.literal(commandName);
        message(root, "armorinfusions", () -> Configs.messages.armorinfusionsMessage);
        message(root, "artisan", () -> Configs.messages.artisanMessage);
        message(root, "auction", () -> Configs.messages.auctionMessage);
        message(root, "bait", () -> Configs.messages.baitMessage);
        message(root, "baitpack", () -> Configs.messages.baitpackMessage);
        message(root, "bloomingoasis", () -> Configs.messages.bloomingoasisMessage);
        message(root, "calibrator", () -> Configs.messages.calibratorMessage);
        message(root, "calibratorloc", () -> Configs.messages.calibratorlocMessage);
        message(root, "chummer", () -> Configs.messages.chummerMessage);
        message(root, "contest", () -> Configs.messages.contestMessage);
        message(root, "cosmetics", () -> Configs.messages.cosmeticsMessage);
        message(root, "craft", () -> Configs.messages.craftMessage);
        message(root, "crew", () -> Configs.messages.crewMessage);
        message(root, "cryptidsighting", () -> Configs.messages.cryptidsightingMessage);
        message(root, "dailymissions", () -> Configs.messages.dailymissionsMessage);
        message(root, "earnmoney", () -> Configs.messages.earnmoneyMessage);
        message(root, "event", () -> Configs.messages.eventMessage);
        message(root, "fabled", () -> Configs.messages.fabledMessage);
        message(root, "findnpc", () -> Configs.messages.findnpcMessage);
        message(root, "foer", () -> Configs.messages.foerMessage);
        message(root, "forge", () -> Configs.messages.forgeMessage);
        message(root, "goldrush", () -> Configs.messages.goldrushMessage);
        message(root, "howfish", () -> Configs.messages.howfishMessage);
        message(root, "identifier", () -> Configs.messages.identifierMessage);
        message(root, "instances", () -> Configs.messages.instancesMessage);
        message(root, "locationroll", () -> Configs.messages.locationrollMessage);
        message(root, "luckscaleprospect", () -> Configs.messages.luckscaleprospectMessage);
        message(root, "manufacturer", () -> Configs.messages.manufacturerMessage);
        message(root, "moonevents", () -> Configs.messages.mooneventsMessage);
        message(root, "overflow", () -> Configs.messages.overflowMessage);
        message(root, "petdrop", () -> Configs.messages.petdropMessage);
        message(root, "petmerge", () -> Configs.messages.petmergeMessage);
        message(root, "power", () -> Configs.messages.powerMessage);
        message(root, "presets", () -> Configs.messages.presetsMessage);
        message(root, "quests", () -> Configs.messages.questsMessage);
        message(root, "rainbow", () -> Configs.messages.rainbowMessage);
        message(root, "rainshower", () -> Configs.messages.rainshowerMessage);
        message(root, "recipes", () -> Configs.messages.recipesMessage);
        message(root, "reconstructer", () -> Configs.messages.reconstructerMessage);
        message(root, "reelbiteline", () -> Configs.messages.reelbitelineMessage);
        message(root, "scrapper", () -> Configs.messages.scrapperMessage);
        message(root, "showitem", () -> Configs.messages.showitemMessage);
        message(root, "sitting", () -> Configs.messages.sittingMessage);
        message(root, "store", () -> Configs.messages.storeMessage);
        message(root, "supercellstorm", () -> Configs.messages.supercellstormMessage);
        message(root, "supercharge", () -> Configs.messages.superchargeMessage);
        message(root, "tackleshop", () -> Configs.messages.tackleshopMessage);
        message(root, "tackleshoploc", () -> Configs.messages.tackleshoplocMessage);
        message(root, "thunderstorm", () -> Configs.messages.thunderstormMessage);
        message(root, "tournaments", () -> Configs.messages.tournamentsMessage);
        message(root, "tutorial", () -> Configs.messages.tutorialMessage);
        message(root, "variants", () -> Configs.messages.variantsMessage);
        message(root, "vehicles", () -> Configs.messages.vehiclesMessage);
        message(root, "wiki", () -> Configs.messages.wikiMessage);
        message(root, "xpmoney", () -> Configs.messages.xpmoneyMessage);

        root.then(SkinGrabberCommand.register(commandName));

        return root;
    }

    private static void message(LiteralArgumentBuilder<FabricClientCommandSource> root,
                                String name, Supplier<String> message) {
        root.then(ClientCommandManager.literal(name)
                .executes(ignored -> sendAsPlayer(message.get())));
    }

    private static int sendAsPlayer(String message) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null) {
            client.player.connection.sendChat(message);
        }
        return 1;
    }
}
