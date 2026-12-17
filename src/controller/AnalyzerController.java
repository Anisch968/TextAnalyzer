package controller;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import javax.swing.JOptionPane;

import model.AnalysisResult;
import model.AnalysisStrategy;
import model.TextAnalyzer;
import model.TextFileReader;
import model.HtmlAnalysisStrategy;
import model.TxtAnalysisStrategy;

import view.AnalyzerView;

public class AnalyzerController {

    private TextAnalyzer analyzer;
    private TextFileReader reader;
    private AnalyzerView view;

    public AnalyzerController(AnalyzerView view) {

        this.view = view;

        // Singleton Pattern
        this.analyzer = TextAnalyzer.getInstance();

        // Initialize file reader
        this.reader = new TextFileReader();

        // Button action
        view.getSelectButton().addActionListener(e -> selectFile());
    }

    // Open Windows File Picker
    private File chooseFile() throws IOException {

        String script =
                "Add-Type -AssemblyName System.Windows.Forms; " +
                "$dialog = New-Object System.Windows.Forms.OpenFileDialog; " +
                "$dialog.Title = 'Select a File'; " +
                "$dialog.Filter = 'Supported Files (*.txt;*.html)|*.txt;*.html'; " +
                "$dialog.Multiselect = $false; " +
                "if ($dialog.ShowDialog() -eq " +
                "[System.Windows.Forms.DialogResult]::OK) { " +
                "[Console]::WriteLine($dialog.FileName) " +
                "}";

        ProcessBuilder builder = new ProcessBuilder(
                "powershell.exe",
                "-NoProfile",
                "-STA",
                "-WindowStyle",
                "Hidden",
                "-Command",
                script
        );

        builder.redirectErrorStream(true);

        Process process = builder.start();

        String output = new String(
                process.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        ).trim();

        try {

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new IOException("Windows File Picker failed.");
            }

        } catch (InterruptedException ex) {

            Thread.currentThread().interrupt();

            throw new IOException("File selection interrupted.", ex);
        }

        if (output.isEmpty()) {
            return null;
        }

        return new File(output);
    }

    // Select and analyze file
    private void selectFile() {

        try {

            File file = chooseFile();

            if (file == null) {
                return;
            }

            // Read file
            String content = reader.readFile(file);

            // Select Strategy
            AnalysisStrategy strategy;

            String fileName = file.getName().toLowerCase();

            if (fileName.endsWith(".txt")) {

                strategy = new TxtAnalysisStrategy(analyzer);

            } else if (fileName.endsWith(".html")) {

                strategy = new HtmlAnalysisStrategy(analyzer);

            } else {

                throw new IllegalArgumentException(
                    "Unsupported file type."
                );
            }

            // Execute Strategy
            AnalysisResult result = strategy.analyze(content);

            // Update View
            view.setFileName(file.getName());
            view.displayResults(result);

        } catch (IOException | IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    view,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}