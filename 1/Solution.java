import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) {
        Map<Long, Long> freq = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                long num = Long.parseLong(line.trim());
                freq.put(num, freq.getOrDefault(num, 0L) + 1);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        TreeMap<Long, List<Long>> tree = new TreeMap<>(); // add Collections.reverseOrder() for part 1

        for (Map.Entry<Long, Long> entry : freq.entrySet()) {
            long key = entry.getValue();
            long value = entry.getKey();

            tree.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
        }

        // System.out.println("freq: " + freq);
        // System.out.println("tree: " + tree);

        List<Long> topNumbers = new ArrayList<>();
        for (List<Long> group : tree.values()) {
            topNumbers.addAll(group);
            if (topNumbers.size() >= 3) {
                break;
            }
        }

        long result = topNumbers.get(0) * topNumbers.get(1) * topNumbers.get(2);
        System.out.println("Result: " + result);
    }
}
