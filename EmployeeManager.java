
// File Name EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {
    public static void main(String[] args) {
        // Check arguments
        if (args[0].equals("l")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                for (String emp : r.readLine().split(",")) {
                    System.out.println(emp);
                }
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");

        } else if (args[0].equals("s")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String[] e = r.readLine().split(",");
                System.out.println(String.join(",", e));
                System.out.println(e[new Random().nextInt(e.length)]);
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");

        } else if (args[0].contains("+")) {
            System.out.println("Loading data ...");
            try {
                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt", true));
                w.write(", " + args[0].substring(1));
                w.close();
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");

        } else if (args[0].contains("?")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String[] e = r.readLine().split(",");
                String search = args[0].substring(1);
                for (String emp : e) {
                    if (emp.equals(search)) {
                        System.out.println("Employee found!");
                        break;
                    }
                }
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");

        } else if (args[0].contains("c")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                char[] cArr = r.readLine().toCharArray();
                boolean inWord = false;
                int count = 0;

                for (char c : cArr) {
                    if (c == ' ') {
                        if (!inWord) {
                            count++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    }
                }

                System.out.println(count + " word(s) found " + cArr.length);
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");

        } else if (args[0].contains("u")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String[] e = r.readLine().split(",");
                String target = args[0].substring(1);

                for (int i = 0; i < e.length; i++) {
                    if (e[i].equals(target)) {
                        e[i] = "Updated";
                    }
                }

                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt"));
                w.write(String.join(",", e));
                w.close();

            } catch (Exception e) {
            }
            System.out.println("Data Updated.");

        } else if (args[0].contains("d")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                List<String> list = new ArrayList<>(Arrays.asList(r.readLine().split(",")));

                list.remove(args[0].substring(1));

                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt"));
                w.write(String.join(",", list));
                w.close();

            } catch (Exception e) {
            }
            System.out.println("Data Deleted.");
        }
    }
}
