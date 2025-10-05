package ru.jadegg2568.jtntwars.abstractions;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import ru.jadegg2568.jtntwars.JTNT;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class Task {

    private BukkitRunnable runnable;
    private final AtomicInteger time = new AtomicInteger(0);

    private final boolean repeating;
    private final long delay;

    /**
     * @param repeating true — повторяющаяся задача, false — одноразовая
     * @param delay    задержка (в тиках)
     */
    public Task(boolean repeating, long delay) {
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
                time.incrementAndGet();
                tick();
                if (time.get() == 0) {
                    cancel();
                }
            }
        };

        if (repeating) {
            runnable.runTaskTimer(JTNT.getInstance(), 0L, delay);
        } else {
            runnable.runTaskLater(JTNT.getInstance(), delay);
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
            runnable = null;
        }
        time.set(0);
    }

    public boolean isRunning() {
        return runnable != null && !runnable.isCancelled();
    }

    /**
     * Сколько раз уже выполнялась задача
     */
    public int getTime() {
        return time.get();
    }

    public void setTime(int time) {
        this.time.set(time);
    }

    public void dropTime(int time) {
        if (this.time.get() > time) {
            this.time.set(time);
        }
    }
}