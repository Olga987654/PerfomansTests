package task1;

public class task1 {
    public static void main(String[] args) {

            int n1 = Integer.parseInt(args[0]);
            int m1 = Integer.parseInt(args[1]);
            int n2 = Integer.parseInt(args[2]);
            int m2 = Integer.parseInt(args[3]);

            mainFun(n1, m1, n2, m2);

    }

    public static void mainFun(int n1, int m1, int n2, int m2) {
        String path1 = path(n1, m1);
        String path2 = path(n2, m2);

        System.out.println(path1 + path2);
    }

    public static String path(int n, int m) {
        String string = "";
        int endElement = 1;

        do {
            string += endElement;
            endElement = (endElement + m - 2) % n + 1;
        } while (endElement != 1);

        return string;
    }
}
