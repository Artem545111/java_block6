public class HashTable {
    private final Entry[] table = new Entry[17];

    private int hash(double key) {
        return Math.floorMod(Double.hashCode(key), table.length);
    }

    public void put(double key, String value) {
        int index = hash(key);
        for (Entry entry = table[index]; entry != null; entry = entry.next) {
            if (Double.compare(entry.key, key) == 0) {
                entry.value = value;
                return;
            }
        }
        table[index] = new Entry(key, value, table[index]);
    }

    public String get(double key) {
        for (Entry entry = table[hash(key)]; entry != null; entry = entry.next) {
            if (Double.compare(entry.key, key) == 0) {
                return entry.value;
            }
        }
        return null;
    }

    private static class Entry {
        private final double key;
        private String value;
        private final Entry next;

        private Entry(double key, String value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
