import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) {
        partOne();
        partTwo();
    }

    private static void partOne() {
        char[] path = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};
        int currPos = 0;
        int distCovered = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            String line = reader.readLine().trim();
            for (char ch : line.toCharArray()) {
                if (ch == path[currPos]) { distCovered += 6; continue; }
                while (path[currPos] != ch) {
                    currPos = (currPos + 1) % 6;
                    distCovered++;
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Result(partOne): " + distCovered);
    }


    private static void partTwo() {
        Map<Character, Integer> freq = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
            String line = reader.readLine().trim();
            for (char ch : line.toCharArray()) {
                freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }



        char[] path = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};
        int currPos = 0;
        int distCovered = 0;

        while (!freq.isEmpty()) {
            // accounts for same character as currPos
            if (freq.containsKey(path[currPos])) {
                distCovered += (6 * freq.get(path[currPos]));
                freq.remove(path[currPos]);
            }

            // if there is no more of the same character left, choose the next max
            int maxReach = 5;
            while (!freq.containsKey(path[(currPos + maxReach) % 6])) {
                maxReach--;
                if (maxReach < 0) break;
            }
            if (maxReach < 0) break;
            distCovered += maxReach;
            freq.put(path[(currPos + maxReach) % 6], freq.get(path[(currPos + maxReach) % 6]) - 1);
            currPos = (currPos + maxReach) % 6;

            // System.out.println("freq: " + freq);
            // System.out.println("currPos: " + currPos);
            // System.out.println("dist: " + distCovered);
        }

        System.out.println("Result(partTwo): " + distCovered);
    }
}
