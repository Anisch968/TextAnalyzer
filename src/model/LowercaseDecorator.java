package model;

import java.util.Locale;

public class LowercaseDecorator extends TextDecorator {

    public LowercaseDecorator(TextProcessor processor) {
        super(processor);
    }

    @Override
    public String process(String text) {

        String processedText = processor.process(text);

        return processedText.toLowerCase(Locale.ROOT);
    }
}