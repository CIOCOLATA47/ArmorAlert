package me.cioco.armoralert.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import me.cioco.armoralert.commands.ArmorAlertCommand;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ArmorAlertConfig {

    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "armoralert.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public int warnPercentage = ArmorAlertCommand.warnPercentage;
    public long alertCooldown = ArmorAlertCommand.alertCooldownSeconds;
    public boolean armoralert = ArmorAlertCommand.armoralert;
    public boolean soundAlert = ArmorAlertCommand.soundAlert;

    public void load() {
        if (!CONFIG_FILE.exists()) {
            save();
            return;
        }

        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            ArmorAlertConfig loaded = GSON.fromJson(reader, ArmorAlertConfig.class);
            if (loaded != null) {
                this.warnPercentage = loaded.warnPercentage;
                this.alertCooldown = loaded.alertCooldown;
                this.armoralert = loaded.armoralert;
                this.soundAlert = loaded.soundAlert;

                ArmorAlertCommand.warnPercentage = this.warnPercentage;
                ArmorAlertCommand.alertCooldownSeconds = this.alertCooldown;
                ArmorAlertCommand.armoralert = this.armoralert;
                ArmorAlertCommand.soundAlert = this.soundAlert;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void updateFromCommands() {
        this.warnPercentage = ArmorAlertCommand.warnPercentage;
        this.alertCooldown = ArmorAlertCommand.alertCooldownSeconds;
        this.armoralert = ArmorAlertCommand.armoralert;
        this.soundAlert = ArmorAlertCommand.soundAlert;
        save();
    }
}
