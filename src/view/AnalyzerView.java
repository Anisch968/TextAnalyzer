package view;

import javax.swing.*;
import java.awt.*;
import model.AnalysisResult;


public class AnalyzerView extends JFrame {

    private JButton selectButton;
    private JLabel fileLabel;
    private JTextArea resultArea;

    public AnalyzerView() {

        // Window settings
        setTitle("Text Analyzer");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("TEXT ANALYZER", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        // File selection panel
        JPanel filePanel = new JPanel(new FlowLayout());

        selectButton = new JButton("Select File");
        fileLabel = new JLabel("No file selected");

        filePanel.add(selectButton);
        filePanel.add(fileLabel);

        // Results area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(resultArea);

        // Layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(filePanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    // Display selected file name
    public void setFileName(String name) {
        fileLabel.setText(name);
    }

    // Display analysis results
    public void displayResults(String results) {
        resultArea.setText(results);
    }

    public JButton getSelectButton() {
        return selectButton;
    }

    public void displayResults(AnalysisResult result) {

        StringBuilder output = new StringBuilder();

        output.append("ANALYSIS RESULTS\n\n");

        output.append("Total Words: ")
              .append(result.getTotalWords())
              .append("\n\n");

        output.append("Unique Words: ")
              .append(result.getUniqueWords())
              .append("\n\n");

        output.append("Most Frequent Word: ")
              .append(result.getMostFrequentWord())
              .append("\n\n");

        output.append("TOP 5 WORDS\n\n");

        int rank = 1;

        for (var entry : result.getTopWords().entrySet()) {

            output.append(rank++)
                  .append(". ")
                  .append(entry.getKey())
                  .append(" : ")
                  .append(entry.getValue())
                  .append("\n");
        }

        resultArea.setText(output.toString());
    }  
}