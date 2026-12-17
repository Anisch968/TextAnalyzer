package model;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class TextFileReader {

    public String readFile(File file) throws IOException {

        if (file == null) {
            throw new IllegalArgumentException("No file selected.");
        }

        String fileName = file.getName().toLowerCase();

        if (!fileName.endsWith(".txt") &&
            !fileName.endsWith(".html")) {

            throw new IllegalArgumentException(
                "Please select a TXT or HTML file."
            );
        }

        return Files.readString(file.toPath());
    }
}