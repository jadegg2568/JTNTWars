package ru.jadegg2568.jtntwars.abstractions;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class Task {

    private BukkitRunnable runnable;
    private final JavaPlugin plugin;
    private final AtomicInteger time = new AtomicInteger(0);

    private final boolean repeating;
    private final long delay;

    /**
     * @param plugin   плагин
     * @param repeating true — повторяющаяся задача, false — одноразовая
     * @param delay    задержка (в тиках)
     */
    public Task(JavaPlugin plugin, boolean repeating, long delay) {
        this.plugin = plugin;
        this.repeating = repeating;
        this.delay = delay;
    }

    /**
     * Запуск задачи
     */
    public void start() {
        runnable = new BukkitRunnable() {
            @Override
            public void run() {
                tick();
                time.incrementAndGet();
            }
        };

        if (repeating) {
            runnable.runTaskTimer(plugin, 0L, delay);
        } else {
            runnable.runTaskLater(plugin, delay);
        }
    }

    /**
     * Метод, который нужно реализовать в наследниках.
     * Сюда помещаем логику задачи.
     */
    public abstract void tick();

    /**
     * Отмена задачи
     */
    public void cancel() {
        if (runnable != null) {
            runnable.cancel();
        }
        time.set(0);
    }

    /**
     * Сколько раз уже выполнялась задача
     */
    public int getTime() {
        return time.get();
    }
}