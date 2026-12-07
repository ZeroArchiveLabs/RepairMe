package mino.dx.curseletcraft.repairme.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import mino.dx.curseletcraft.repairme.util.RepairService;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

// lệnh người chơi sửa đồ
public class RepairCommand implements BasicCommand {

    @Override
    public void execute(@NonNull CommandSourceStack commandSourceStack, String @NonNull [] args) {
        CommandSender sender = commandSourceStack.getSender();
        if (!(sender instanceof Player player)) {
            sender.sendRichMessage("<red>Lệnh này chỉ được sử dụng bởi người chơi.");
            return;
        }

        if (args.length == 0) {
            // Mặc định sửa đồ trên tay
            if (RepairService.repairHand(player)) {
                player.sendRichMessage("<green>Đã sửa vật phẩm cầm trên tay!");
            } else {
                player.sendRichMessage("<yellow>Vật phẩm trên tay không cần sửa hoặc không thể sửa.");
            }
            return;
        }

        switch (args[0].toLowerCase()) {
            case "hand" -> {
                if (RepairService.repairHand(player)) {
                    player.sendRichMessage("<green>Đã sửa vật phẩm cầm trên tay!");
                } else {
                    player.sendRichMessage("<yellow>Vật phẩm trên tay không cần sửa hoặc không thể sửa.");
                }
            }

            case "all" -> {
                int repaired = RepairService.repairAll(player);
                if (repaired > 0) {
                    player.sendRichMessage("<green>Đã sửa <yellow>" + repaired + "</yellow> vật phẩm trong túi đồ!");
                } else {
                    player.sendRichMessage("<yellow>Không có vật phẩm nào cần sửa trong túi đồ.");
                }
            }

            default -> player.sendRichMessage("<red>Cú pháp: /repair <hand|all>");
        }
    }

    @Override
    @NonNull
    public Collection<String> suggest(@NonNull CommandSourceStack commandSourceStack, String @NonNull [] args) {
        if (args.length == 1) {
            return List.of("hand", "all");
        }
        return Collections.emptyList();
    }

    @Override
    public String permission() {
        return "repairme.use"; // yêu cầu phải có quyền repairme.use để dùng lệnh
    }
}
