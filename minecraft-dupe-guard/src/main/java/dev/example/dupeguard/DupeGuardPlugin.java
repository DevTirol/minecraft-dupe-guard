package dev.example.dupeguard;

import java.util.Objects;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class DupeGuardPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("DupeGuard enabled. Basic stack safeguards are active.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("dupeguard")) {
            return false;
        }
        if (!sender.hasPermission("dupeguard.admin")) {
            sender.sendMessage(color("&cYou do not have permission."));
            return true;
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            reloadConfig();
            sender.sendMessage(color("&aDupeGuard configuration reloaded."));
            return true;
        }
        if (args.length == 1 && args[0].equalsIgnoreCase("status")) {
            sender.sendMessage(color("&8[&bDupeGuard&8] &7Basic stack checks are enabled."));
            sender.sendMessage(color("&7Click checks: &f" + getConfig().getBoolean("check-inventory-clicks")));
            sender.sendMessage(color("&7Drag checks: &f" + getConfig().getBoolean("check-inventory-drags")));
            sender.sendMessage(color("&7Pickup checks: &f" + getConfig().getBoolean("check-pickups")));
            return true;
        }
        sender.sendMessage(color("&eUsage: /dupeguard <status|reload>"));
        return true;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!getConfig().getBoolean("check-inventory-clicks", true)) {
            return;
        }
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        if (isOversized(event.getCurrentItem())) {
            event.setCancelled(true);
            report(player, event.getCurrentItem());
        }
        if (isOversized(event.getCursor())) {
            event.setCancelled(true);
            report(player, event.getCursor());
        }
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        if (!getConfig().getBoolean("check-inventory-drags", true)) {
            return;
        }
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        ItemStack oldCursor = event.getOldCursor();
        if (isOversized(oldCursor)) {
            event.setCancelled(true);
            report(player, oldCursor);
        }
    }

    @EventHandler
    @SuppressWarnings("deprecation")
    public void onPickup(PlayerPickupItemEvent event) {
        if (!getConfig().getBoolean("check-pickups", true)) {
            return;
        }
        ItemStack stack = event.getItem().getItemStack();
        if (isOversized(stack)) {
            event.setCancelled(true);
            report(event.getPlayer(), stack);
        }
    }

    private boolean isOversized(ItemStack stack) {
        return stack != null && stack.getType() != Material.AIR
                && stack.getAmount() > stack.getType().getMaxStackSize();
    }

    private void report(Player player, ItemStack stack) {
        String item = stack.getType().name();
        int amount = stack.getAmount();

        if (getConfig().getBoolean("log-suspicious-stacks", true)) {
            getLogger().warning("Suspicious oversized stack: player=" + player.getName()
                    + ", item=" + item + ", amount=" + amount);
        }

        if (getConfig().getBoolean("notify-staff", true)) {
            String message = Objects.requireNonNullElse(
                    getConfig().getString("staff-message"),
                    "&c[DupeGuard] &7Suspicious stack from &f%player%")
                    .replace("%player%", player.getName())
                    .replace("%item%", item)
                    .replace("%amount%", Integer.toString(amount));
            String formatted = color(message);
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (online.hasPermission("dupeguard.admin")) {
                    online.sendMessage(formatted);
                }
            }
        }
    }

    private String color(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
}
