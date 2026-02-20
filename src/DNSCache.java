import java.util.*;

class DNSCache {

    class Entry {
        String ip;
        long expiry;

        Entry(String ip, int ttl) {
            this.ip = ip;
            this.expiry = System.currentTimeMillis() + ttl * 1000;
        }
    }

    private Map<String, Entry> cache =
            new LinkedHashMap<String, Entry>(16, 0.75f, true) {

                protected boolean removeEldestEntry(
                        Map.Entry<String, Entry> eldest) {
                    return size() > 5;
                }
            };

    public String resolve(String domain) {

        Entry entry = cache.get(domain);

        if (entry != null &&
                entry.expiry > System.currentTimeMillis()) {

            System.out.println("Cache Hit for " + domain);
            return entry.ip;
        }

        System.out.println("Cache Miss for " + domain);

        String newIp = "192.168.1." + new Random().nextInt(100);
        cache.put(domain, new Entry(newIp, 5));

        return newIp;
    }

    public static void main(String[] args)
            throws InterruptedException {

        DNSCache dns = new DNSCache();

        System.out.println(dns.resolve("google.com"));
        Thread.sleep(2000);

        System.out.println(dns.resolve("google.com"));
        Thread.sleep(6000);

        System.out.println(dns.resolve("google.com"));
    }
}