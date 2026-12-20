package ru.tournament;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class BossBarTask extends BukkitRunnable {

    private final TournamentManager manager;
    private int secondsLeft;
    private final BossBar bar;

    public BossBarTask(TournamentPlugin plugin, TournamentManager manager, int secondsLeft) {
        this.manager = manager;
        this.secondsLeft = secondsLeft;
        this.bar = Bukkit.createBossBar("Набор: 10:00", BarColor.YELLOW, BarStyle.SOLID);
        for (Player p : Bukkit.getOnlinePlayers()) {
            bar.addPlayer(p);
        }
    }

    @Override
    public void run() {
        if (secondsLeft <= 0 || manager.getPhase() != Phase.RECRUITING) {
            bar.removeAll();
            cancel();
            if (manager.getPhase() == Phase.RECRUITING) {
                manager.onRecruitEnd();
            }
            return;
        }

        int min = secondsLeft / 60;
        int sec = secondsLeft % 60;
        bar.setTitle("Набор: " + String.format("%02d:%02d", min, sec));
        bar.setProgress(Math.max(0, Math.min(1.0, secondsLeft / 600.0)));
        secondsLeft--;
    }
}
