package me.cioco.armoralert.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import me.cioco.armoralert.Main;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class ArmorAlertCommand {

    public static boolean armoralert = true;
    public static int warnPercentage = 10;
    public static long alertCooldownSeconds = 10;
    public static boolean soundAlert = true;

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommandManager.literal("armoralert")
                .then(ClientCommandManager.literal("toggle")
                        .executes(ArmorAlertCommand::toggleArmorAlert))
                .then(ClientCommandManager.literal("percentage")
                        .then(ClientCommandManager.argument("value", IntegerArgumentType.integer(1, 100))
                                .executes(ArmorAlertCommand::setPercentage)))
                .then(ClientCommandManager.literal("cooldown")
                        .then(ClientCommandManager.argument("seconds", IntegerArgumentType.integer(0))
                                .executes(ArmorAlertCommand::setCooldown)))
                .then(ClientCommandManager.literal("sound")
                        .then(ClientCommandManager.literal("on")
                                .executes(ctx -> setSound(true, ctx)))
                        .then(ClientCommandManager.literal("off")
                                .executes(ctx -> setSound(false, ctx)))
                )
        );
    }

    private static int toggleArmorAlert(CommandContext<FabricClientCommandSource> context) {
        armoralert = !armoralert;
        context.getSource().sendFeedback(
                Text.literal("[ArmorAlert] " + (armoralert ? "Enabled" : "Disabled"))
                        .formatted(armoralert ? Formatting.GREEN : Formatting.RED)
        );
        Main.config.updateFromCommands();
        return 1;
    }

    private static int setPercentage(CommandContext<FabricClientCommandSource> context) {
        int value = IntegerArgumentType.getInteger(context, "value");
        warnPercentage = value;
        context.getSource().sendFeedback(
                Text.literal("[ArmorAlert] Warning set to " + value + "%")
                        .formatted(Formatting.YELLOW)
        );
        Main.config.updateFromCommands();
        return 1;
    }

    private static int setCooldown(CommandContext<FabricClientCommandSource> context) {
        int seconds = IntegerArgumentType.getInteger(context, "seconds");
        alertCooldownSeconds = seconds;
        context.getSource().sendFeedback(
                Text.literal("[ArmorAlert] Cooldown set to " + seconds + " seconds")
                        .formatted(Formatting.YELLOW)
        );
        Main.config.updateFromCommands();
        return 1;
    }

    private static int setSound(boolean enabled, CommandContext<FabricClientCommandSource> context) {
        soundAlert = enabled;
        context.getSource().sendFeedback(
                Text.literal("[ArmorAlert] Sound alert " + (enabled ? "enabled" : "disabled"))
                        .formatted(enabled ? Formatting.GREEN : Formatting.RED)
        );
        Main.config.updateFromCommands();
        return 1;
    }
}
