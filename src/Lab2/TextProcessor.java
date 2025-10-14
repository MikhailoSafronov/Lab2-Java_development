package Lab2;
import java.util.ArrayList;
import java.util.List;

class TextProcessor {

    /**
     * Знаходить усі унікальні слова заданої довжини у питальних реченнях тексту.
     * @param text текст (StringBuffer, не null)
     * @param targetLen довжина слова (>0)
     * @return список унікальних слів (у вигляді StringBuffer)
     */
    public static List<StringBuffer> findUniqueWordsInQuestions(StringBuffer text, int targetLen) {
        if (text == null) throw new IllegalArgumentException("Текст не може бути null");
        if (targetLen <= 0) throw new IllegalArgumentException("Довжина слова має бути додатньою");

        List<StringBuffer> unique = new ArrayList<>();
        StringBuffer sentenceBuffer = new StringBuffer();

        int n = text.length();
        for (int i = 0; i < n; i++) {
            char c = text.charAt(i);
            sentenceBuffer.append(c);

            // Якщо зустріли кінець речення
            if (c == '.' || c == '!' || c == '?') {
                if (c == '?') {
                    extractWordsFromSentence(sentenceBuffer, targetLen, unique);
                }
                sentenceBuffer.setLength(0); // обнуляємо буфер речення
            }
        }

        // Якщо останнє речення не закінчилось крапкою/знаком питання
        if (sentenceBuffer.length() > 0) {
            if (sentenceBuffer.charAt(sentenceBuffer.length() - 1) == '?') {
                extractWordsFromSentence(sentenceBuffer, targetLen, unique);
            }
        }

        return unique;
    }

    /**
     * Виділяє слова з речення, додає унікальні слова потрібної довжини у список.
     */
    private static void extractWordsFromSentence(StringBuffer sentence, int targetLen, List<StringBuffer> unique) {
        StringBuffer word = new StringBuffer();
        int len = sentence.length();

        for (int i = 0; i < len; i++) {
            char ch = sentence.charAt(i);

            // символ вважається частиною слова, якщо це літера, цифра, апостроф або дефіс
            if (Character.isLetterOrDigit(ch) || ch == '\'' || ch == '’' || ch == '-') {
                word.append(Character.toLowerCase(ch));
            } else {
                if (word.length() > 0) {
                    processWord(word, targetLen, unique);
                    word.setLength(0); // очистка для наступного слова
                }
            }
        }

        // перевірка останнього слова (якщо речення закінчилось на слово)
        if (word.length() > 0) {
            processWord(word, targetLen, unique);
        }
    }

    /**
     * Перевіряє слово та додає його у список, якщо воно потрібної довжини та унікальне.
     */
    private static void processWord(StringBuffer word, int targetLen, List<StringBuffer> unique) {
        if (word.length() == targetLen && !containsSameContent(unique, word)) {
            StringBuffer copy = new StringBuffer();
            for (int k = 0; k < word.length(); k++) copy.append(word.charAt(k));
            unique.add(copy);
        }
    }

    /**
     * Перевіряє, чи містить список слово з таким самим вмістом.
     */
    private static boolean containsSameContent(List<StringBuffer> list, StringBuffer candidate) {
        for (StringBuffer sb : list) {
            if (sb.length() != candidate.length()) continue;
            boolean same = true;
            for (int i = 0; i < sb.length(); i++) {
                if (sb.charAt(i) != candidate.charAt(i)) {
                    same = false;
                    break;
                }
            }
            if (same) return true;
        }
        return false;
    }
}