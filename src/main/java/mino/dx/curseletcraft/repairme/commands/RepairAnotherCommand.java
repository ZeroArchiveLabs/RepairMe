package mino.dx.curseletcraft.repairme.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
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
            commandSourceStack.getSender().sendRichMessage("<red>Cú pháp: /repairanother <player>");
            return;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            commandSourceStack.getSender().sendRichMessage("<red>Không tìm thấy người chơi.");
            return;
        }

        // TODO: repair target inventory
    }

    @Override
    @NonNull
    public Collection<String> suggest(@NonNull CommandSourceStack commandSourceStack, String @NonNull [] args) {
        if (args.length == 1) {
            return Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
        }
        return List.of();
    }

    @Override
    public String permission() {
        return "repairme.another.use";
    }
}