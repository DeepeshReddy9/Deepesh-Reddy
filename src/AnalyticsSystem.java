import java.util.*;
class AnalyticsSystem {
    private Map<String, Integer> pageViews = new HashMap<>();
    private Map<String, Set<String>> uniqueUsers = new HashMap<>();
    private Map<String, Integer> trafficSource = new HashMap<>();

    public void processEvent(String url, String userId, String source) {

        pageViews.put(url,
                pageViews.getOrDefault(url, 0) + 1);

        uniqueUsers
                .computeIfAbsent(url, k -> new HashSet<>())
                .add(userId);

        trafficSource.put(source,
                trafficSource.getOrDefault(source, 0) + 1);
    }

    public void printDashboard() {

        System.out.println("Page Views:");
        for (String url : pageViews.keySet()) {
            System.out.println(url +
                    " -> Views: " + pageViews.get(url) +
                    ", Unique Users: " +
                    uniqueUsers.get(url).size());
        }

        System.out.println("\nTraffic Sources:");
        for (String source : trafficSource.keySet()) {
            System.out.println(source +
                    " -> " + trafficSource.get(source));
        }
    }

    public static void main(String[] args) {

        AnalyticsSystem analytics = new AnalyticsSystem();

        analytics.processEvent("/home", "U1", "Google");
        analytics.processEvent("/home", "U2", "Google");
        analytics.processEvent("/about", "U1", "Direct");
        analytics.processEvent("/home", "U1", "Facebook");
        analytics.processEvent("/contact", "U3", "Google");

        analytics.printDashboard();
    }
}