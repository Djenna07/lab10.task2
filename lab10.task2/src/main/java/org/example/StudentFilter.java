package org.example;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;

public class StudentFilter {

    public static void filterStudentsWithGradeFive(
            Path inputFile,
            Path outputFile) throws IOException {

        List<String> lines = Files.readAllLines(inputFile);

        Pattern pattern = Pattern.compile("\\b5\\b");

        BufferedWriter writer =
                Files.newBufferedWriter(outputFile);

        for (String line : lines) {

            if (pattern.matcher(line).find()) {

                writer.write(line);
                writer.newLine();
            }
        }

        writer.close();
    }
}