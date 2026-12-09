import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeSet;

public class Practice28 {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Иванов", "Алексей");
        people.put("Петров", "Иван");
        people.put("Сидоров", "Алексей");
        people.put("Смирнов", "Дмитрий");
        people.put("Кузнецов", "Иван");
        people.put("Попов", "Артём");
        people.put("Волков", "Никита");
        people.put("Соколов", "Максим");
        people.put("Орлов", "Антон");
        people.put("Морозов", "Михаил");
        return people;
    }

    public static int getSameFirstNameCount(Map<String, String> people) {
        int count = 0;
        for (String name : people.values()) {
            if (Collections.frequency(people.values(), name) > 1) {
                count++;
            }
        }
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> people) {
        // Фамилии — ключи HashMap. Каждый ключ встречается один раз.
        return 0;
    }

    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>(Arrays.asList(5, 1, 3));
        TreeSet<Integer> sorted = new TreeSet<>(set);
        check(sorted.size() == 3 && sorted.first() == 1);

        Map<String, String> people = createMap();
        check(people.size() == 10 && getSameFirstNameCount(people) == 4 && getSameLastNameCount(people) == 0);

        HashTable table = new HashTable();
        table.put(1.25, "первый");
        table.put(-3.5, "второй");
        check("первый".equals(table.get(1.25)) && "второй".equals(table.get(-3.5)));
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Проверка не пройдена");
        }
    }
}
