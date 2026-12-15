package org.example.repository_and_services;

public class TextProcessor {
    public static String normalizeText(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }
        return text
                .toLowerCase()
                .replace('ё', 'е')                        // выравниваем ё и е
                .replaceAll("[^\\p{L}\\p{N}\\s-]+", " ") // убираем всё, кроме букв, цифр, пробелов и дефисов
                .replaceAll("\\s+", " ")                  // схлопываем любые пробелы/табы/переносы строк в один пробел
                .trim();                                  // убираем пробелы по краям
    }

    public static String stem(String word) {
        if (word.length() <= 3) return word;
        if (word.endsWith("ами") || word.endsWith("ями")) return word.substring(0, word.length() - 3);
        if (word.endsWith("ах") || word.endsWith("ях") || word.endsWith("ов") ||
                word.endsWith("ев") || word.endsWith("ей") || word.endsWith("ом") || word.endsWith("ем")) {
            return word.substring(0, word.length() - 2);
        }
        if (word.endsWith("а") || word.endsWith("я") || word.endsWith("о") ||
                word.endsWith("е") || word.endsWith("ы") || word.endsWith("и") || word.endsWith("у") || word.endsWith("ю")) {
            return word.substring(0, word.length() - 1);
        }
        return word;
    }
}
