package org.example.viewcheck;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class PartiLiveAutoRefresh {

    private static final int REFRESH_SECONDS = 15;
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) throws Exception {
        Map<String, Livestream> previous = new HashMap<>();

        System.out.println("Parti livestream tracker started");

        System.out.println("\nTotal live streams: " + PartiLivestreamScraper.fetchAllLivestreams().size());
        System.out.println("------------------------------------------------");

        while (true) {
            List<Livestream> currentList = PartiLivestreamScraper.fetchAllLivestreams();

            Map<String, Livestream> current = currentList.stream()
                    .collect(Collectors.toMap(
                            Livestream::streamKey,
                            s -> s
                    ));

            // 🟢 New streams
            for (String key : current.keySet()) {
                if (!previous.containsKey(key)) {
                    Livestream s = current.get(key);
                    int real = calculateEstimatedRealViewers(s);
                    int bots = calculateEstimatedBots(s);

                    // Get fresh timestamp for each message
                    String timestamp = LocalTime.now().format(TIME_FORMATTER);

                    System.out.printf(
                            "[%s] 🟢 LIVE: %s — %d viewers (%d real / %d bots)%n",
                            timestamp,
                            s.user_name,
                            s.viewers_count,
                            real,
                            bots
                    );
                }
            }

            // 🔴 Ended streams
            for (String key : previous.keySet()) {
                if (!current.containsKey(key)) {
                    Livestream s = previous.get(key);
                    String timestamp = LocalTime.now().format(TIME_FORMATTER);
                    System.out.printf("[%s] 🔴 ENDED: %s%n",
                            timestamp, s.user_name);
                }
            }

            // 🔄 Viewer changes
            for (String key : current.keySet()) {
                if (previous.containsKey(key)) {
                    Livestream oldS = previous.get(key);
                    Livestream newS = current.get(key);

                    if (oldS.viewers_count != newS.viewers_count) {
                        int diff = newS.viewers_count - oldS.viewers_count;

                        int real = calculateEstimatedRealViewers(newS);
                        int bots = calculateEstimatedBots(newS);

                        String timestamp = LocalTime.now().format(TIME_FORMATTER);

                        System.out.printf(
                                "[%s] 🔄 %s viewers: %d → %d (%+d) | real≈%d bots≈%d%n",
                                timestamp,
                                newS.user_name,
                                oldS.viewers_count,
                                newS.viewers_count,
                                diff,
                                real,
                                bots
                        );
                    }
                }
            }

            previous = current;
            TimeUnit.SECONDS.sleep(REFRESH_SECONDS);
        }
    }

    private static int calculateEstimatedRealViewers(Livestream s) {
        int total = s.viewers_count;

        if (total <= 5) return total;            // No botting assumed
        if (total <= 20) return total / 2;       // Light inflation
        if (total <= 100) return total / 4;      // Moderate
        if (total <= 500) return total / 8;      // Heavy
        return total / 12;                       // Very heavy
    }

    private static int calculateEstimatedBots(Livestream s) {
        int real = calculateEstimatedRealViewers(s);
        return Math.max(0, s.viewers_count - real);
    }
}