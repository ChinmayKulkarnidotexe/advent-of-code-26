import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        partOne();
        partTwo();
    }

    private static void partOne() {
        int result = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int n = line.length();
                for (int offset = 1; offset <= n; offset++) {
                    if (isValidOffset(offset, line)) {
                        result += offset;
                        break;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Result(partOne): " + result);
    }

    private static boolean isValidOffset(int k, String s) {
        int n = s.length();
        Map<Integer, Character> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int group = i % k;
            if (s.charAt(i) == '?') continue;
            if (map.containsKey(group)) {
                if (map.get(group) != s.charAt(i)) {
                    return false;
                }
            }
            map.put(group, s.charAt(i));
        }
        return true;
    }

    private static void partTwo() {
        int result = 0;
        StringBuilder finalBarcode = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                finalBarcode.append(line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        int n = finalBarcode.length();
        for (int i = 1; i < n; i++) {
            if (isValidOffset(i, finalBarcode.toString())) { result += i; break; }
        }

        System.out.println("Result(partTwo): " + result);
    }
}
