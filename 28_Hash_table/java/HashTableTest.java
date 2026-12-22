import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashTableTest {
    private static int tests;

    private static void check(boolean condition, String name) {
        tests++;
        if (!condition) {
            throw new AssertionError("Failed: " + name);
        }
    }

    private static final class CollisionKey {
        private final int value;

        private CollisionKey(int value) {
            this.value = value;
        }

        @Override
        public int hashCode() {
            return 1;
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof CollisionKey
                && ((CollisionKey) other).value == value;
        }
    }

    private static void testMapCollisionsUpdatesAndRemoval() {
        HashTable<CollisionKey, Integer> table = new HashTable<>();
        CollisionKey first = new CollisionKey(1);
        CollisionKey second = new CollisionKey(2);
        table.put(first, 10);
        table.put(second, 20);
        check(table.get(first) == 10, "lookup first colliding key");
        check(table.get(second) == 20, "lookup second colliding key");
        check(table.size() == 2, "size after insertion");
        check(table.put(first, 11) == 10, "put returns previous value");
        check(table.size() == 2, "update does not increase size");
        check(table.remove(first) == 11, "remove returns stored value");
        check(!table.containsKey(first), "removed key is absent");
        check(table.get(second) == 20, "other colliding key remains");
    }

    private static void testMapResizeAndNullKey() {
        HashTable<Integer, Integer> table = new HashTable<>();
        table.put(null, 99);
        for (int value = 0; value < 100; value++) {
            table.put(value, value * value);
        }
        check(table.size() == 101, "size after resize");
        check(table.get(null) == 99, "null key survives resize");
        for (int value = 0; value < 100; value++) {
            check(table.get(value) == value * value, "value survives resize " + value);
        }
        check(table.remove(500) == null, "remove missing key");
    }

    private static void testPatterns() {
        check(Arrays.equals(HashTable.twoSum(new int[] {3, 3}, 6), new int[] {0, 1}),
            "two sum uses distinct indices");
        check(HashTable.twoSum(new int[] {1, 2}, 8).length == 0, "two sum no solution");
        check(HashTable.isAnagram("listen", "silent"), "valid anagram");
        check(!HashTable.isAnagram("rat", "car"), "invalid anagram");

        List<List<String>> groups = HashTable.groupAnagrams(
            new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}
        );
        Set<Set<String>> actual = new HashSet<>();
        for (List<String> group : groups) {
            actual.add(new HashSet<>(group));
        }
        Set<Set<String>> expected = new HashSet<>();
        expected.add(new HashSet<>(Arrays.asList("eat", "tea", "ate")));
        expected.add(new HashSet<>(Arrays.asList("tan", "nat")));
        expected.add(new HashSet<>(Arrays.asList("bat")));
        check(actual.equals(expected), "group anagrams");

        int[] top = HashTable.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2);
        Set<Integer> topValues = new HashSet<>();
        for (int value : top) {
            topValues.add(value);
        }
        check(top.length == 2 && topValues.equals(new HashSet<>(Arrays.asList(1, 2))),
            "top k frequent");
        check(HashTable.topKFrequent(new int[] {1}, 0).length == 0, "top k zero");
        check(HashTable.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2, 2}) == 4,
            "longest consecutive");
        check(HashTable.longestConsecutive(new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE + 1}) == 2,
            "longest consecutive at integer minimum");
        check(HashTable.longestConsecutive(new int[] {Integer.MAX_VALUE - 1, Integer.MAX_VALUE}) == 2,
            "longest consecutive at integer maximum");
    }

    public static void main(String[] args) {
        testMapCollisionsUpdatesAndRemoval();
        testMapResizeAndNullKey();
        testPatterns();
        System.out.println("Passed " + tests + " hash-table checks.");
    }
}
