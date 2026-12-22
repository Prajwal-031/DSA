import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.PriorityQueue;

/**
 * Generic separate-chaining hash map and common hash-table interview patterns.
 */
public class HashTable<K, V> {
    private static final int INITIAL_CAPACITY = 8;
    private static final double MAX_LOAD_FACTOR = 0.75;

    private List<Entry<K, V>>[] buckets;
    private int size;

    private static final class Entry<K, V> {
        private final K key;
        private V value;

        private Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    @SuppressWarnings("unchecked")
    public HashTable() {
        buckets = (List<Entry<K, V>>[]) new List<?>[INITIAL_CAPACITY];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean containsKey(K key) {
        return findEntry(key) != null;
    }

    public V get(K key) {
        Entry<K, V> entry = findEntry(key);
        return entry == null ? null : entry.value;
    }

    public V put(K key, V value) {
        List<Entry<K, V>> bucket = buckets[indexFor(key, buckets.length)];
        for (Entry<K, V> entry : bucket) {
            if (equalKeys(entry.key, key)) {
                V previous = entry.value;
                entry.value = value;
                return previous;
            }
        }

        bucket.add(new Entry<>(key, value));
        size++;
        if ((double) size / buckets.length > MAX_LOAD_FACTOR) {
            resize();
        }
        return null;
    }

    public V remove(K key) {
        List<Entry<K, V>> bucket = buckets[indexFor(key, buckets.length)];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (equalKeys(entry.key, key)) {
                bucket.remove(i);
                size--;
                return entry.value;
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        List<Entry<K, V>>[] oldBuckets = buckets;
        buckets = (List<Entry<K, V>>[]) new List<?>[oldBuckets.length * 2];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }
        for (List<Entry<K, V>> bucket : oldBuckets) {
            for (Entry<K, V> entry : bucket) {
                buckets[indexFor(entry.key, buckets.length)].add(entry);
            }
        }
    }

    private Entry<K, V> findEntry(K key) {
        for (Entry<K, V> entry : buckets[indexFor(key, buckets.length)]) {
            if (equalKeys(entry.key, key)) {
                return entry;
            }
        }
        return null;
    }

    private static int indexFor(Object key, int capacity) {
        return Math.floorMod(key == null ? 0 : key.hashCode(), capacity);
    }

    private static boolean equalKeys(Object first, Object second) {
        return first == second || (first != null && first.equals(second));
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[] {seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    public static boolean isAnagram(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < first.length(); i++) {
            char left = first.charAt(i);
            char right = second.charAt(i);
            counts.put(left, counts.getOrDefault(left, 0) + 1);
            counts.put(right, counts.getOrDefault(right, 0) - 1);
        }
        for (int count : counts.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    public static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new java.util.LinkedHashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            java.util.Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
        }
        if (k < 0 || k > counts.size()) {
            throw new IllegalArgumentException(
                "k must be between 0 and the number of distinct values"
            );
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>(
            (first, second) -> Integer.compare(counts.get(first), counts.get(second))
        );
        for (int value : counts.keySet()) {
            heap.offer(value);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = heap.poll();
        }
        return result;
    }

    public static int longestConsecutive(int[] nums) {
        java.util.Set<Integer> values = new java.util.HashSet<>();
        for (int value : nums) {
            values.add(value);
        }
        int longest = 0;
        for (int value : values) {
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) {
                continue;
            }
            int length = 1;
            int end = value;
            while (end != Integer.MAX_VALUE && values.contains(end + 1)) {
                end++;
                length++;
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }
}
