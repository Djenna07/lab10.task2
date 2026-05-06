package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentFilterTest {

    private Path inputFile;
    private Path outputFile;

    @BeforeEach
    public void setup() throws IOException {

        inputFile = Files.createTempFile("students", ".txt");

        outputFile = Files.createTempFile("result", ".txt");

        List<String> data = List.of(
                "Ali 5",
                "John 3",
                "Maria 4",
                "Adam 5",
                "Sara 2"
        );

        Files.write(inputFile, data);
    }

    @Test
    public void testFilterStudentsWithGradeFive()
            throws IOException {

        StudentFilter.filterStudentsWithGradeFive(
                inputFile,
                outputFile
        );

        List<String> expected = List.of(
                "Ali 5",
                "Adam 5"
        );

        List<String> actual =
                Files.readAllLines(outputFile);

        assertEquals(expected, actual);
    }
}