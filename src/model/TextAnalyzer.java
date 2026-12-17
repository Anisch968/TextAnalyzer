package model;

import java.util.*;

public class TextAnalyzer {

    // Singleton instance
    private static final TextAnalyzer instance = new TextAnalyzer();

    // Private constructor
    private TextAnalyzer() {
    }

    // Global access point
    public static TextAnalyzer getInstance() {
        return instance;
    }

    public AnalysisResult analyze(String text) {

        // Build Decorator chain
        TextProcessor processor = new BasicTextProcessor();
        processor = new LowercaseDecorator(processor);
        processor = new PunctuationDecorator(processor);
        processor = new StopWordsDecorator(processor);

        // Process the text
        String processedText = processor.process(text);

        // Extract words
        String[] words = processedText.split("\\s+");

        Map<String, Integer> frequencies = new HashMap<>();
        int totalWords = 0;

        for (String word : words) {
            if (word.isEmpty()) continue;

            totalWords++;

            frequencies.put(
                word,
                frequencies.getOrDefault(word, 0) + 1
            );
        }

        // Sort words by frequency
        List<Map.Entry<String, Integer>> sortedWords =
                new ArrayList<>(frequencies.entrySet());

        sortedWords.sort((a, b) -> {
            int comparison = b.getValue().compareTo(a.getValue());

            if (comparison == 0) {
                return a.getKey().compareTo(b.getKey());
            }

            return comparison;
        });

        // Most frequent word
        String mostFrequentWord = "None";

        if (!sortedWords.isEmpty()) {
            mostFrequentWord = sortedWords.get(0).getKey();
        }

        // Top 5
        Map<String, Integer> topWords = new LinkedHashMap<>();

        for (int i = 0; i < Math.min(5, sortedWords.size()); i++) {

            Map.Entry<String, Integer> entry = sortedWords.get(i);

            topWords.put(entry.getKey(), entry.getValue());
        }

        return new AnalysisResult.Builder()
                .setTotalWords(totalWords)
                .setUniqueWords(frequencies.size())
                .setMostFrequentWord(mostFrequentWord)
                .setTopWords(topWords)
                .build();
    }
}