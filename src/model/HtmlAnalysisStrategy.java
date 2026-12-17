package model;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Attribute;

public class HtmlAnalysisStrategy implements AnalysisStrategy {

    private TextAnalyzer analyzer;

    public HtmlAnalysisStrategy(TextAnalyzer analyzer) {
        this.analyzer = analyzer;
    }

    @Override
    public AnalysisResult analyze(String html) {

        Document document = Jsoup.parse(html);

        StringBuilder content = new StringBuilder();

        // Extract HTML tags and attributes
        for (Element element : document.getAllElements()) {

            content.append(element.tagName()).append(" ");

            for (Attribute attribute : element.attributes()) {

                content.append(attribute.getKey()).append(" ");
                content.append(attribute.getValue()).append(" ");
            }
        }

        // Extract text
        content.append(document.text());

        return analyzer.analyze(content.toString());
    }
}