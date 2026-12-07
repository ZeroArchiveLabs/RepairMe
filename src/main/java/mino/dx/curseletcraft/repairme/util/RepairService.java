package mino.dx.curseletcraft.repairme.util;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

// logic sửa đồ dùng chung cho /repair và /repairanother
public final class RepairService {

    private RepairService() {
    }

    // sửa vật phẩm cầm trên tay, trả về true nếu có sửa được gì đó
    public static boolean repairHand(Player player) {
        return repairItem(player.getInventory().getItemInMainHand());
    }

    // sửa toàn bộ túi đồ (tay chính, tay phụ, giáp), trả về số vật phẩm đã sửa
    public static int repairAll(Player player) {
        int repaired = 0;

        ItemStack[] contents = player.getInventory().getContents();
        for (ItemStack item : contents) {
            if (repairItem(item)) {
                repaired++;
            }
        }
        return repaired;
    }

    // sửa một vật phẩm; trả về true nếu vật phẩm bị hỏng và đã được sửa
    private static boolean repairItem(ItemStack item) {
        if (item == null || item.getType().isAir()) {
            return false;
        }

        ItemMeta meta = item.getItemMeta();
        if (meta instanceof Damageable damageable && damageable.hasDamage()) {
            damageable.setDamage(0);
            item.setItemMeta(meta);
            return true;
        }
        return false;
    }
}
