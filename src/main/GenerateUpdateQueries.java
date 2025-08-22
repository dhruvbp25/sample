package main;

import java.io.*;
import java.nio.file.*;
import java.util.List;

public class GenerateUpdateQueries {
    public static void main(String[] args) {

        String csvFile = "Resources/My_Query_2025_08_21.csv";
        String outputFile = "update_queries.sql";

        try {
            // CSV file read karo
            List<String> lines = Files.readAllLines(Paths.get(csvFile));

            // BufferedWriter se SQL file me likho
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                // Skip header (first line)
                for (int i = 1; i < lines.size(); i++) {
                    String id = lines.get(i).trim();
                    if (!id.isEmpty()) {
                        writer.write("UPDATE table_name SET column_name = 0 WHERE id=" + id + ";\n");
                    }
                }
            }

            System.out.println((lines.size() - 1) + " UPDATE queries generated in " + outputFile);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
