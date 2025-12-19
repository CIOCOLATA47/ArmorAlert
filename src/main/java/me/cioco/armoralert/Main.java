package me.cioco.armoralert;

import me.cioco.armoralert.commands.ArmorAlertCommand;
import me.cioco.armoralert.config.ArmorAlertConfig;
import me.cioco.armoralert.handler.ArmorAlertHandler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class Main implements ClientModInitializer {

    public static ArmorAlertConfig config;

    @Override
    public void onInitializeClient() {
        config = new ArmorAlertConfig();
        config.load();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (ArmorAlertCommand.armoralert && client.player != null) {
                ArmorAlertHandler.checkArmor(client);
            }
        });

        registerCommands();
    }

    private void registerCommands() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            ArmorAlertCommand.register(dispatcher);
        });
    }
}
