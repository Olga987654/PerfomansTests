package task3;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class task3 {

    public static void main(String[] args) throws IOException {
        String v = Files.readString(Paths.get("values.json"));
        String t = Files.readString(Paths.get("tests.json"));

        Map<Integer, String> m = new HashMap<>();
        int p = 0;

        while (p < v.length()) {
            if (v.charAt(p) == '"' && p < v.length() - 3 && v.charAt(p + 1) == 'i' && v.charAt(p + 2) == 'd') {
                p += 3;
                while (p < v.length() && v.charAt(p) != ':') p++;
                p++;
                while (p < v.length() && Character.isWhitespace(v.charAt(p))) p++;

                int s = p;
                while (p < v.length() && Character.isDigit(v.charAt(p))) p++;
                if (s < p) {
                    int id = Integer.parseInt(v.substring(s, p));

                    while (p < v.length() && !(v.charAt(p) == '"' && p < v.length() - 6 &&
                            v.charAt(p + 1) == 'v' && v.charAt(p + 2) == 'a')) p++;

                    p += 6;
                    while (p < v.length() && v.charAt(p) != ':') p++;
                    p++;
                    while (p < v.length() && Character.isWhitespace(v.charAt(p))) p++;
                    while (p < v.length() && v.charAt(p) != '"') p++;
                    p++;

                    s = p;
                    while (p < v.length() && v.charAt(p) != '"') p++;
                    m.put(id, v.substring(s, p));
                }
            }
            p++;
        }

        StringBuilder r = new StringBuilder();
        p = 0;
        int cid = -1;

        while (p < t.length()) {
            if (t.charAt(p) == '"' && p < t.length() - 3 && t.charAt(p + 1) == 'i' && t.charAt(p + 2) == 'd') {
                r.append("\"id\"");
                p += 3;
                while (p < t.length() && t.charAt(p) != ':') {
                    r.append(t.charAt(p));
                    p++;
                }
                r.append(':');
                p++;
                while (p < t.length() && Character.isWhitespace(t.charAt(p))) {
                    r.append(t.charAt(p));
                    p++;
                }

                int s = p;
                while (p < t.length() && Character.isDigit(t.charAt(p))) {
                    r.append(t.charAt(p));
                    p++;
                }
                if (s < p) {
                    cid = Integer.parseInt(t.substring(s, p));
                }
                continue;
            }

            if (t.charAt(p) == '"' && p < t.length() - 6 && t.charAt(p + 1) == 'v' && t.charAt(p + 2) == 'a') {
                r.append("\"value\"");
                p += 6;
                while (p < t.length() && t.charAt(p) != ':') {
                    r.append(t.charAt(p));
                    p++;
                }
                r.append(':');
                p++;
                while (p < t.length() && Character.isWhitespace(t.charAt(p))) {
                    r.append(t.charAt(p));
                    p++;
                }

                if (p < t.length() - 1 && t.charAt(p) == '"' && t.charAt(p + 1) == '"') {
                    r.append('"');
                    r.append(m.getOrDefault(cid, ""));
                    r.append('"');
                    p += 2;
                    continue;
                }
            }

            if (p < t.length()) {
                r.append(t.charAt(p));
            }
            p++;
        }

        Files.writeString(Paths.get("report.json"), r.toString());
    }
}
