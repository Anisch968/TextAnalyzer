package model;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class StopWordsDecorator extends TextDecorator {

    private static final Set<String> STOP_WORDS = new HashSet<>(
        Arrays.asList(
            // English
            "the", "is", "a", "an", "and", "or", "of", "to",
            "in", "on", "for", "with", "this", "that", "are",
            "was", "were", "be", "it", "as", "at", "by", "from",

            // French
            "le", "la", "les", "un", "une", "des", "du", "de",
            "et", "ou", "est", "sont", "dans", "en", "pour",
            "avec", "ce", "cette", "ces", "sur", "au", "aux",
            "qui", "que", "par", "pas", "plus", "son", "sa"
        )
    );

    public StopWordsDecorator(TextProcessor processor) {
        super(processor);
    }

    @Override
    public String process(String text) {

        String processedText = processor.process(text);

        String[] words = processedText.split("\\s+");

        StringBuilder result = new StringBuilder();

        for (String word : words) {

            if (!STOP_WORDS.contains(word)) {

                if (result.length() > 0) {
                    result.append(" ");
                }

                result.append(word);
            }
        }

        return result.toString();
    }
}