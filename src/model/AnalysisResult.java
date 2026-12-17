package model;

import java.util.Map;

public class AnalysisResult {

    private int totalWords;
    private int uniqueWords;
    private String mostFrequentWord;
    private Map<String, Integer> topWords;

    // Private constructor
    private AnalysisResult(Builder builder) {

        this.totalWords = builder.totalWords;
        this.uniqueWords = builder.uniqueWords;
        this.mostFrequentWord = builder.mostFrequentWord;
        this.topWords = builder.topWords;
    }

    // Getters
    public int getTotalWords() {
        return totalWords;
    }

    public int getUniqueWords() {
        return uniqueWords;
    }

    public String getMostFrequentWord() {
        return mostFrequentWord;
    }

    public Map<String, Integer> getTopWords() {
        return topWords;
    }

    // Builder Class
    public static class Builder {

        private int totalWords;
        private int uniqueWords;
        private String mostFrequentWord;
        private Map<String, Integer> topWords;

        public Builder setTotalWords(int totalWords) {
            this.totalWords = totalWords;
            return this;
        }

        public Builder setUniqueWords(int uniqueWords) {
            this.uniqueWords = uniqueWords;
            return this;
        }

        public Builder setMostFrequentWord(String mostFrequentWord) {
            this.mostFrequentWord = mostFrequentWord;
            return this;
        }

        public Builder setTopWords(Map<String, Integer> topWords) {
            this.topWords = topWords;
            return this;
        }

        public AnalysisResult build() {
            return new AnalysisResult(this);
        }
    }
}