package com.enderdevelopment.plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.plugin.java.JavaPlugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public final class Main extends JavaPlugin implements Listener {

    private static final String[] CHEER_NAMES = {"Mehmet", "Akif", "Elif", "Zeynep", "Ali", "Ayse"};
    private static final Random RANDOM = new Random();

    private final List<Entity> police = new ArrayList<>();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        Bukkit.getScheduler().runTaskTimer(this, this::followPlayer, 20L, 40L);
        getCommand("polis").setExecutor(new PolisCommand(this));
    }

    @Override
    public void onDisable() {
        removePolice();
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        if (block.getType() != Material.DIAMOND_ORE && block.getType() != Material.DEEPSLATE_DIAMOND_ORE) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            spawnCheer(event.getPlayer().getLocation(), CHEER_NAMES[RANDOM.nextInt(CHEER_NAMES.length)]);
        }
        event.getPlayer().sendMessage(Component.text("Elif: Tebrikler " + event.getPlayer().getName() + "!", NamedTextColor.LIGHT_PURPLE));
        event.getPlayer().sendMessage(Component.text("Mehmet: Elmasini gorduk, helal olsun!", NamedTextColor.AQUA));
        event.getPlayer().sendMessage(Component.text("Akif: Donup elini sicak tut, arkadaslar!", NamedTextColor.GREEN));
    }

    private void spawnCheer(Location center, String name) {
        double angle = RANDOM.nextDouble() * Math.PI * 2;
        double dist = 2.5 + RANDOM.nextDouble() * 1.5;
        Location spot = center.clone().add(Math.cos(angle) * dist, 0, Math.sin(angle) * dist);
        Villager v = (Villager) center.getWorld().spawnEntity(spot, EntityType.VILLAGER);
        v.customName(Component.text(name, NamedTextColor.GOLD));
        v.setCustomNameVisible(true);
        v.setAdult();
        v.setInvulnerable(true);
        Bukkit.getScheduler().runTaskLater(this, () -> {
            if (v.isValid()) {
                v.remove();
            }
        }, 100L);
    }

    public void spawnPolice(Location center, int count) {
        for (int i = 0; i < count; i++) {
            Villager p = (Villager) center.getWorld().spawnEntity(offset(center, 2 + RANDOM.nextDouble() * 2), EntityType.VILLAGER);
            p.customName(Component.text("Polis", NamedTextColor.BLUE));
            p.setCustomNameVisible(true);
            p.setAdult();
            p.setInvulnerable(true);
            p.setRemoveWhenFarAway(false);
            if (p instanceof Mob mob) {
                mob.setTarget(null);
            }
            police.add(p);
        }
    }

    private Location offset(Location center, double dist) {
        double angle = RANDOM.nextDouble() * Math.PI * 2;
        return center.clone().add(Math.cos(angle) * dist, 0, Math.sin(angle) * dist);
    }

    private void followPlayer() {
        for (var player : Bukkit.getOnlinePlayers()) {
            List<Entity> near = new ArrayList<>();
            for (Entity e : police) {
                if (e.isValid()) {
                    near.add(e);
                }
            }
            int keep = Math.min(near.size(), 3);
            for (int i = 0; i < keep; i++) {
                Entity e = near.get(i);
                if (e.getWorld().equals(player.getWorld()) && e.getLocation().distanceSquared(player.getLocation()) < 4096) {
                    continue;
                }
                e.teleport(offset(player.getLocation(), 3));
            }
        }
    }

    public void removePolice() {
        for (Entity e : police) {
            if (e.isValid()) {
                e.remove();
            }
        }
        police.clear();
    }
}
