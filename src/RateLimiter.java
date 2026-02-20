import java.util.*;

class RateLimiter {

    class TokenBucket {
        int tokens;
        long lastRefill;

        TokenBucket(int capacity) {
            this.tokens = capacity;
            this.lastRefill = System.currentTimeMillis();
        }
    }

    private Map<String, TokenBucket> clients = new HashMap<>();
    private int capacity = 5; // Reduced for testing

    public synchronized boolean allowRequest(String clientId) {

        clients.putIfAbsent(clientId,
                new TokenBucket(capacity));

        TokenBucket bucket = clients.get(clientId);

        long now = System.currentTimeMillis();

        // Refill every 10 seconds (shortened for demo)
        if (now - bucket.lastRefill > 10000) {
            bucket.tokens = capacity;
            bucket.lastRefill = now;
            System.out.println("Refilled tokens for " + clientId);
        }

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args)
            throws InterruptedException {

        RateLimiter limiter = new RateLimiter();

        String client = "ClientA";

        for (int i = 1; i <= 7; i++) {
            System.out.println("Request " + i + ": "
                    + limiter.allowRequest(client));
        }

        System.out.println("\nWaiting 11 seconds...");
        Thread.sleep(11000);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Request After Refill "
                    + i + ": "
                    + limiter.allowRequest(client));
        }
    }
}