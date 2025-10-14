package Lab2;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");

        System.out.println("Введіть текст (кілька рядків).");
        System.out.println("Для завершення введення введіть окремим рядком: END");

        // Основний буфер для тексту
        StringBuffer text = new StringBuffer();
        while (true) {
            String line = sc.nextLine();
            if (line.equals("END")) break;   // кінець введення
            text.append(line);
            text.append('\n');               // перенос рядка (не обов'язково)
        }

        // Запитуємо довжину слова
        System.out.print("Введіть довжину слова (ціле додатне число): ");
        int wordLen;
        try {
            String lenLine = sc.nextLine().trim();
            wordLen = Integer.parseInt(lenLine);
            if (wordLen <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            System.err.println("Помилка: некоректна довжина слова.");
            sc.close();
            return;
        }

        try {
            List<StringBuffer> result = TextProcessor.findUniqueWordsInQuestions(text, wordLen);
            if (result.isEmpty()) {
                System.out.println("Слів потрібної довжини у питальних реченнях не знайдено.");
            } else {
                System.out.println("Унікальні слова довжини " + wordLen + ":");
                for (StringBuffer sb : result) {
                    // Для виводу можна перетворити у String
                    System.out.println(sb.toString());
                }
            }
        } catch (IllegalArgumentException ex) {
            System.err.println("Помилка: " + ex.getMessage());
        }

        sc.close();
    }
}