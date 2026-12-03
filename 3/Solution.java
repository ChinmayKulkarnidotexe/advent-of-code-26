import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) {
        partOne();
    }

    private static void partOne() {
        List<List<Character>> grid = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                List<Character> row = new ArrayList<>();
                for (char ch : line.toCharArray()) {
                    row.add(ch);
                }
                grid.add(row);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // grid.stream().forEach(row -> System.out.println(row));

        int n = grid.size();
        int m = grid.get(0).size();
        int result = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                char ch = grid.get(i).get(j);

                if (ch == '#') {
                    for (int k = 1; k < n && k < m; k++) {
                        if (isWithinBounds(k, i, j, n, m) && checkSquare(k, i, j, grid)) {
                            result++;
                        }
                    }
                }
            }
        }

        System.out.println("Result(partOne): " + result);
    }

    private static boolean isWithinBounds(int k, int i, int j, int n, int m) {
        return (k + i) < n && (k + j) < m;
    }

    private static boolean checkSquare(int k, int i, int j, List<List<Character>> grid) {
        boolean isValid = true;
        if (grid.get(i + k).get(j + k) != '#') isValid = false;
        if (grid.get(i + k).get(j) != '#') isValid = false;
        if (grid.get(i).get(j + k) != '#') isValid = false;
        return isValid;
    }
}
