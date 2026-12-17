package model;

public class TxtAnalysisStrategy implements AnalysisStrategy {

    private TextAnalyzer analyzer;

    public TxtAnalysisStrategy(TextAnalyzer analyzer) {
        this.analyzer = analyzer;
    }

    @Override
    public AnalysisResult analyze(String content) {
        return analyzer.analyze(content);
    }
}