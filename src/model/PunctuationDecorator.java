package model;

public class PunctuationDecorator extends TextDecorator {

    public PunctuationDecorator(TextProcessor processor) {
        super(processor);
    }

    @Override
    public String process(String text) {

        String processedText = processor.process(text);

        return processedText.replaceAll(
            "[^\\p{L}\\p{N}\\s]",
            " "
        );
    }
}