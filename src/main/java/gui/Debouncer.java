package gui;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Debouncer {
    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private static final ConcurrentHashMap<String, Future<?>> delayedMap = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Thread> delayedMapThread = new ConcurrentHashMap<>();

    public static void debounce(String key, Runnable runnable, long delay) {

        final Future<?> prev = delayedMap.put(key, scheduler.schedule(() -> {
            try {
                runnable.run();
            } finally {
                delayedMap.remove(key);
            }
        }, delay, java.util.concurrent.TimeUnit.MILLISECONDS));
        if (prev != null) {
            System.out.println("canceling");
            prev.cancel(true);
        }
    }

    public void debounceT(String key, Runnable runnable, long delay) {
        final Thread prev = delayedMapThread.put(key, new Thread(() -> {
            try {
                TimeUnit.MILLISECONDS.sleep(delay);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            runnable.run();
        }));
        if (prev != null) {
            System.out.println("canceling");
//            prev.stop();
        }
    }
}
