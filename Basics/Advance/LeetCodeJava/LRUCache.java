package LeetCodeJava;


import java.util.LinkedHashMap;
import java.util.Map;

class LRUCache {

    private final int capacity;

    private final LinkedHashMap<Integer, Integer> cache;

    public LRUCache(int capacity) {

        this.capacity = capacity;

        cache = new LinkedHashMap<>(capacity, 0.75f, true);
    }

    public int get(int key) {

        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {

        cache.put(key, value);

        if (cache.size() > capacity) {

            Map.Entry<Integer, Integer> oldest =
                    cache.entrySet().iterator().next();

            cache.remove(oldest.getKey());
        }
    }

    public static void main(String[] args) {

        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println(cache.get(1));

        cache.put(3, 30);

        System.out.println(cache.get(2));
        System.out.println(cache.get(3));
    }
}
