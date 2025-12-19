package me.cioco.armoralert.handler;

import me.cioco.armoralert.commands.ArmorAlertCommand;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class ArmorAlertHandler {

    private static long lastAlertTime = 0;
    private static final long ALERT_COOLDOWN = 10000;

    public static void checkArmor(MinecraftClient client) {
        if (client.player == null) return;

        if (!ArmorAlertCommand.armoralert) return;

        EquipmentSlot[] armorSlots = {
                EquipmentSlot.FEET,
                EquipmentSlot.LEGS,
                EquipmentSlot.CHEST,
                EquipmentSlot.HEAD
        };

        for (EquipmentSlot slot : armorSlots) {
            ItemStack stack = client.player.getEquippedStack(slot);

            if (!stack.isEmpty() && stack.isDamageable()) {
                int maxDamage = stack.getMaxDamage();
                int currentDamage = stack.getDamage();
                int remaining = maxDamage - currentDamage;
                double percentage = ((double) remaining / maxDamage) * 100.0;

                if (percentage <= ArmorAlertCommand.warnPercentage) {
                    sendAlert(client, stack.getName().getString(), (int) percentage);
                    return;
                }
            }
        }
    }

    private static void sendAlert(MinecraftClient client, String itemName, int percent) {
        long currentTime = System.currentTimeMillis();

        if (currentTime - lastAlertTime > ArmorAlertCommand.alertCooldownSeconds * 1000) {

            Text warning = Text.literal("⚠ WARNING: ")
                    .formatted(Formatting.RED, Formatting.BOLD)
                    .append(Text.literal(itemName + " is at " + percent + "%!")
                            .formatted(Formatting.WHITE));

            client.player.sendMessage(warning, true);

            if (ArmorAlertCommand.soundAlert) {
                client.player.playSound(
                        SoundEvents.BLOCK_ANVIL_PLACE,
                        1.0F,
                        0.5F
                );
            }

            lastAlertTime = currentTime;
        }
    }
}
