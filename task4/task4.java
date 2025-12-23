package task4;

import java.io.*;
import java.util.*;

public class task4 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("numbers.txt"));
        List<Integer> nums = new ArrayList<>();
        while (sc.hasNextInt()) nums.add(sc.nextInt());
        sc.close();

        Collections.sort(nums);
        int median = nums.get(nums.size() / 2);
        int moves = 0;
        for (int num : nums) moves += Math.abs(num - median);
        System.out.println(moves <= 20 ? moves : "20 ходов недостаточно для приведения всех элементов массива к одному числу");
    }
}
