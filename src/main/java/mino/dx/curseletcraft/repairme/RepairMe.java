package mino.dx.curseletcraft.repairme;

import mino.dx.curseletcraft.repairme.commands.RepairAnotherCommand;
import mino.dx.curseletcraft.repairme.commands.RepairCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class RepairMe extends JavaPlugin {

    @Override
    public void onEnable() {
        // đăng ký lệnh /repair [hand | all]
        this.registerCommand(
                "repair",
                "Sửa vật phẩm cầm trên tay (hoặc toàn bộ túi đồ)",
                new RepairCommand()
        );

        // đăng ký lệnh /repairanother <player>
        this.registerCommand(
                "repairanother",
                "Sửa vật phẩm cầm trên tay (hoặc toàn bộ túi đồ) của người khác",
                new RepairAnotherCommand()
        );
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
