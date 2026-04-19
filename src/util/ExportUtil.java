package util;

import model.Employee;
import java.io.FileWriter;
import java.util.List;

public class ExportUtil {
    public static void exportToCSV(List<Employee> list) {
        try (FileWriter writer = new FileWriter("employees.csv")) {
            writer.write("id,name,email,position,salary,score\n");

            for (Employee e : list) {
                writer.write(
                        e.getId() + "," +
                                e.getName() + "," +
                                e.getEmail() + "," +
                                e.getPosition() + "," +
                                e.getSalary() + "," +
                                e.getScore() + "\n"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void exportToJSON(List<Employee> list) {
        try (FileWriter writer = new FileWriter("employees.json")) {
            writer.write("[\n");

            for (int i = 0; i < list.size(); i++) {
                Employee e = list.get(i);

                writer.write("  {\n");
                writer.write("    \"id\": " + e.getId() + ",\n");
                writer.write("    \"name\": \"" + e.getName() + "\",\n");
                writer.write("    \"email\": \"" + e.getEmail() + "\",\n");
                writer.write("    \"position\": \"" + e.getPosition() + "\",\n");
                writer.write("    \"salary\": " + e.getSalary() + ",\n");
                writer.write("    \"score\": " + e.getScore() + "\n");
                writer.write("  }");

                if (i < list.size() - 1) writer.write(",");

                writer.write("\n");
            }

            writer.write("]");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
