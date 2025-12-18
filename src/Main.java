import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<String> employees = new TreeSet<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                employees.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Number of employees: " + employees.size());

        System.out.println("\nEmployees in alphabetical order:");
        for (String employee : employees) {
            System.out.println(employee);
        }
    }
}
