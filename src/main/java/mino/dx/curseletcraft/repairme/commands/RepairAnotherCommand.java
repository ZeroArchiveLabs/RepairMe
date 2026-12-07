package mino.dx.curseletcraft.repairme.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import mino.dx.curseletcraft.repairme.util.RepairService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

// lệnh người chơi sửa đồ cho người chơi khác (vd: console hoặc admin sửa đồ cho player)
public class RepairAnotherCommand implements BasicCommand {
    @Override
    public void execute(@NonNull CommandSourceStack commandSourceStack, String @NonNull [] args) {
        if (args.length < 1) {
            commandSourceStack.getSender().sendRichMessage("<red>Cú pháp: /repairanother <player> [hand|all]");
            return;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            commandSourceStack.getSender().sendRichMessage("<red>Không tìm thấy người chơi.");
            return;
        }

        String mode = args.length >= 2 ? args[1].toLowerCase() : "all";
        switch (mode) {
            case "hand" -> {
                if (RepairService.repairHand(target)) {
                    target.sendRichMessage("<green>Vật phẩm cầm trên tay của bạn đã được sửa!");
                    commandSourceStack.getSender().sendRichMessage(
                            "<green>Đã sửa vật phẩm trên tay của <yellow>" + target.getName() + "</yellow>!");
                } else {
                    commandSourceStack.getSender().sendRichMessage(
                            "<yellow>Vật phẩm trên tay của <yellow>" + target.getName() + "</yellow> không cần sửa hoặc không thể sửa.");
                }
            }

            case "all" -> {
                int repaired = RepairService.repairAll(target);
                if (repaired > 0) {
                    target.sendRichMessage("<green>Túi đồ của bạn đã được sửa hoàn toàn!");
                    commandSourceStack.getSender().sendRichMessage(
                            "<green>Đã sửa <yellow>" + repaired + "</yellow> vật phẩm trong túi đồ của <yellow>"
                                    + target.getName() + "</yellow>!");
                } else {
                    commandSourceStack.getSender().sendRichMessage(
                            "<yellow>Không có vật phẩm nào cần sửa trong túi đồ của <yellow>" + target.getName() + "</yellow>.");
                }
            }

            default -> commandSourceStack.getSender().sendRichMessage("<red>Cú pháp: /repairanother <player> [hand|all]");
        }
    }

    @Override
    @NonNull
    public Collection<String> suggest(@NonNull CommandSourceStack commandSourceStack, String @NonNull [] args) {
        if (args.length == 1) {
            return Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
        }
        if (args.length == 2) {
            return List.of("hand", "all");
        }
        return List.of();
    }

    @Override
    public String permission() {
        return "repairme.another.use";
    }
}