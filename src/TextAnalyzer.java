import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class TextAnalyzer {

    // 1. Читает файл целиком
    static String readFile(String path) throws Exception {
        return Files.readString(Path.of(path));
    }

    // 2. Делит текст на слова (буквы и цифры, в нижнем регистре)
    static List<String> getWords(String text) {
        List<String> words = new ArrayList<>();
        for (String w : text.toLowerCase().split("[^\\p{L}\\p{N}]+")) {
            if (!w.isEmpty()) words.add(w);
        }
        return words;
    }

    // 3. Считает символы
    static int countChars(String text) {
        return text.length();
    }

    // 4. Считает предложения (. ! ?)
    static int countSentences(String text) {
        int count = 0;
        for (String s : text.split("[.!?]+")) {
            if (!s.isBlank()) count++;
        }
        return count;
    }

    // 5. Считает непустые строки
    static int countLines(String text) {
        int count = 0;
        for (String line : text.split("\\R")) {
            if (!line.isBlank()) count++;
        }
        return count;
    }

    // 6. Частота слов
    static Map<String, Integer> wordFrequency(List<String> words) {
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) freq.merge(w, 1, Integer::sum);
        return freq;
    }

    // 7. Топ-N самых частых слов
    static List<Map.Entry<String, Integer>> topWords(Map<String, Integer> freq, int n) {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort((a, b) -> b.getValue() != a.getValue().intValue()
                ? b.getValue() - a.getValue()
                : a.getKey().compareTo(b.getKey()));
        return list.subList(0, Math.min(n, list.size()));
    }

    // 8. Самое длинное слово
    static String longestWord(List<String> words) {
        String best = "";
        for (String w : words) {
            if (w.length() > best.length()) best = w;
        }
        return best;
    }

    // 9. Средняя длина слова
    static double averageWordLength(List<String> words) {
        if (words.isEmpty()) return 0;
        int total = 0;
        for (String w : words) total += w.length();
        return (double) total / words.size();
    }

    // 10. Палиндром ли слово (от 3 букв)
    static boolean isPalindrome(String w) {
        return w.length() >= 3 && w.equals(new StringBuilder(w).reverse().toString());
    }

    // 11. Все палиндромы текста
    static Set<String> findPalindromes(List<String> words) {
        Set<String> result = new TreeSet<>();
        for (String w : words) {
            if (isPalindrome(w)) result.add(w);
        }
        return result;
    }

    // 12. Печатает отчёт
    static void printReport(String text) {
        List<String> words = getWords(text);
        Map<String, Integer> freq = wordFrequency(words);

        System.out.println("=== TEXT ANALYSIS REPORT ===");
        System.out.println("Characters: " + countChars(text));
        System.out.println("Words: " + words.size());
        System.out.println("Unique words: " + freq.size());
        System.out.println("Sentences: " + countSentences(text));
        System.out.println("Lines: " + countLines(text));
        System.out.printf(Locale.ROOT, "Average word length: %.2f%n", averageWordLength(words));
        System.out.println("Longest word: " + longestWord(words));
        System.out.println("Top 5 words:");
        for (Map.Entry<String, Integer> e : topWords(freq, 5)) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }
        System.out.println("Palindromes: " + findPalindromes(words));
    }

    // 13. Точка входа
    public static void main(String[] args) {
        // Без аргументов берём sample.txt из корня проекта (удобно для IntelliJ)
        String path = args.length > 0 ? args[0] : "sample.txt";
        try {
            printReport(readFile(path));
        } catch (Exception e) {
            System.out.println("Error: cannot read file '" + path + "'");
        }
    }
}
