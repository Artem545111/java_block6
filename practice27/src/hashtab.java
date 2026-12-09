import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

public class hashtab {
    private static final int CAPACITY = 17;
    private final List<List<Entry>> table = new ArrayList<>();

    public hashtab() {
        hashtabInit();
    }

    public final void hashtabInit() {
        table.clear();
        for (int i = 0; i < CAPACITY; i++) {
            table.add(new ArrayList<>());
        }
    }

    public int hashtabHash(String key) {
        return Math.floorMod(key.hashCode(), CAPACITY);
    }

    public void hashtabAdd(String key, int value) {
        List<Entry> bucket = table.get(hashtabHash(key));
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    public Integer hashtabLookup(String key) {
        for (Entry entry : table.get(hashtabHash(key))) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        return table.get(hashtabHash(key)).removeIf(entry -> entry.key.equals(key));
    }

    private static class Entry {
        private final String key;
        private int value;

        private Entry(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public static void main(String[] args) {
        hashtab dictionary = new hashtab();
        for (int i = 1; i <= 10; i++) {
            dictionary.hashtabAdd("key" + i, i);
        }
        System.out.println("Поиск key5: " + dictionary.hashtabLookup("key5"));
        System.out.println("Удаление key5: " + dictionary.hashtabDelete("key5"));
        System.out.println("Поиск после удаления: " + dictionary.hashtabLookup("key5"));

        TreeSet<Integer> queue = new TreeSet<>(Arrays.asList(7, 2, 10, 4, 1, 8, 3, 6, 9, 5));
        System.out.println("Из очереди с приоритетом извлечены:");
        for (int i = 0; i < 3; i++) {
            System.out.println(queue.pollFirst());
        }
    }
}
