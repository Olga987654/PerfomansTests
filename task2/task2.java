package task2;

import java.io.File;
import java.util.Scanner;

public class task2 {

    public static void main(String[] args) throws Exception {
        Scanner e = new Scanner(new File("circle.txt"));
        double cx = e.nextDouble(), cy = e.nextDouble(), rx = e.nextDouble(), ry = e.nextDouble();
        e.close();

        Scanner p = new Scanner(new File("dot.txt"));
        while (p.hasNext()) {
            double px = p.nextDouble(), py = p.nextDouble();
            double v = (px-cx)*(px-cx)/(rx*rx) + (py-cy)*(py-cy)/(ry*ry);
            System.out.println(v < 1 ? 1 : v > 1 ? 2 : 0);
        }
        p.close();
    }
}

