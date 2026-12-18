package block04_sliding_window;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Тренировка: длина самой длинной подстроки без повторяющихся символов.
 * Скользящее окно переменной ширины, тот же приём, что в
 * {@link LongestSubstringNoRepeat} (LeetCode 3).
 * <p>
 * Ограничения (как в LeetCode 3): 0 <= text.length() <= 10^5,
 * строка состоит из английских букв, цифр, знаков и пробелов.
 * <p>
 * Ожидается: время O(n), память O(размер алфавита).
 *
 * @see <a href="../../docs/problems/block04_sliding_window/LongestSubstringNoRepeat.md">LongestSubstringNoRepeat.md</a>
 */
public class LongestSubstringNoRepeatPractice {

    public static int lengthOfLongestSubstring(String text) {
        Set<Character> symbolsInWindow = new HashSet<>();
        int maxWindowLength = 0;
        int leftPointer = 0;
        for (int rightPointer = 0; rightPointer < text.length(); rightPointer++) {
            while (symbolsInWindow.contains(text.charAt(rightPointer))) {
                symbolsInWindow.remove(text.charAt(leftPointer));
                leftPointer++;
            }

            symbolsInWindow.add(text.charAt(rightPointer));
            int windowLength = rightPointer - leftPointer + 1;
            maxWindowLength = Math.max(maxWindowLength, windowLength);
       }

        return maxWindowLength;
    }

    public static void main(String[] args) {
        /*
         * Что проверяет каждый тест:
         *   1) примеры из условия ............................ "abcabcbb", "bbbbb", "pwwkew"
         *   2) пустая строка ................................. цикл не начался, ответ 0
         *   3) один символ
         *   4) все символы разные ............................ левый край не двигается
         *   5) повтор не соседний ............................ "dvdf": левый край идёт на несколько шагов
         *   6) лучшее окно в конце ........................... "tmmzuxt"
         *   7) пробелы — тоже символы
         */
        record TestCase(String text, int expected, String name) {}

        TestCase[] testCases = {
            new TestCase("abcabcbb", 3, "пример 1, подстрока abc"),
            new TestCase("bbbbb", 1, "пример 2, все символы одинаковые"),
            new TestCase("pwwkew", 3, "пример 3, подстрока wke"),
            new TestCase("", 0, "пустая строка"),
            new TestCase("a", 1, "один символ"),
            new TestCase("abcdef", 6, "все символы разные"),
            new TestCase("dvdf", 3, "повтор не соседний, подстрока vdf"),
            new TestCase("abba", 2, "повтор внутри, подстроки ab и ba"),
            new TestCase("tmmzuxt", 5, "лучшее окно в конце, подстрока mzuxt"),
            new TestCase("a b c a", 3, "пробелы — тоже символы"),
        };

        for (TestCase testCase : testCases) {
            int actual = lengthOfLongestSubstring(testCase.text());
            check(actual == testCase.expected(),
                  testCase.name() + ": \"" + testCase.text() + "\""
                          + " -> " + actual + " (ожидалось " + testCase.expected() + ")");
        }
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
