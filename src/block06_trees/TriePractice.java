package block06_trees;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Префиксное дерево (trie) с автодополнением. Заготовка для самостоятельного
 * решения: insert, search и startsWith готовы, тело wordsWithPrefix пустое,
 * тесты в main готовы.
 * <p>
 * Узел хранит карту детей «буква → узел» и флаг «здесь кончается слово».
 * insert, search и startsWith — O(L), где L — длина слова или префикса.
 */
public class TriePractice {

    static class Node {
        /* Буква лежит не в узле, а ключом в карте родителя */
        final Map<Character, Node> children = new HashMap<>();
        boolean endOfWord;
    }

    static class Trie {
        private final Node root = new Node();

        void insert(String word) {
            Node current = root;
            for (char letter : word.toCharArray()) {
                current = current.children.computeIfAbsent(letter, key -> new Node());
            }
            current.endOfWord = true;
        }

        boolean search(String word) {
            Node last = walk(word);
            return last != null && last.endOfWord;
        }

        boolean startsWith(String prefix) {
            return walk(prefix) != null;
        }

        /**
         * Вернуть все слова дерева, которые начинаются с prefix, в любом порядке.
         * Если таких слов нет, вернуть пустой список.
         * Пример: в дереве car, card, care, dog для префикса "ca" ответ — car, card, care.
         */
        List<String> wordsWithPrefix(String prefix) {
            Node last = walk(prefix);
            if (last == null) {
                return List.of();
            }

            List<String> foundWords = new ArrayList<>();
            wordsWithPrefixInner(last, prefix, foundWords);
            return foundWords;
        }

        /**
         * Обход в глубину (DFS) в прямом порядке: сначала текущий узел, потом дети.
         * Два параметра кроме узла — общий шаблон рекурсивного сбора результата:
         *
         * @param currentNode узел, который обрабатывается сейчас
         * @param prefixSoFar состояние пути (рабочее название, устоявшегося термина нет):
         *                    буквы от корня до currentNode; ребёнок получает его плюс свою букву
         * @param foundWords  накопитель результата (accumulator): один список на все вызовы,
         *                    заводится снаружи, каждый вызов дописывает в него найденные слова
         */
        private void wordsWithPrefixInner(Node currentNode, String prefixSoFar, List<String> foundWords) {
            if (currentNode.endOfWord) {
                foundWords.add(prefixSoFar);
            }

            for (Map.Entry<Character, Node> entry : currentNode.children.entrySet()) {
                Character letter = entry.getKey();
                Node childNode = entry.getValue();
                String childPrefix = prefixSoFar + letter;

                wordsWithPrefixInner(childNode, childPrefix, foundWords);
            }
        }

        /* Спуск по буквам от корня; null — такого пути в дереве нет */
        private Node walk(String text) {
            Node current = root;
            for (char letter : text.toCharArray()) {
                current = current.children.get(letter);
                if (current == null) {
                    return null;
                }
            }
            return current;
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("car");
        trie.insert("card");
        trie.insert("care");
        trie.insert("dog");

        /* Готовые методы */
        check(!trie.search("ca"), "search: \"ca\" — только префикс, не слово");
        check(trie.search("car"), "search: \"car\" — слово, хотя под ним есть ещё узлы");
        check(trie.search("card"), "search: \"card\" — слово в листе");
        check(!trie.search("cat"), "search: \"cat\" — пути нет");
        check(trie.startsWith("ca"), "startsWith: \"ca\" — префикс есть");
        check(!trie.startsWith("cat"), "startsWith: \"cat\" — префикса нет");

        /*
         * wordsWithPrefix. Порядок слов в ответе не важен, поэтому ответ
         * сортируется перед сравнением.
         *   1) префикса нет в дереве .............................. пустой список
         *   2) префикс ведёт к нескольким словам .................. "ca"
         *   3) префикс сам является словом и продолжается дальше .. "car"
         *   4) префикс — слово в листе, продолжений нет ........... "card"
         *   5) префикс из одной буквы другой ветки ................ "d"
         *   6) пустой префикс — все слова дерева .................. ""
         */
        record TestCase(String prefix, List<String> expected, String name) {}

        TestCase[] testCases = {
            new TestCase("x", List.of(), "префикса нет в дереве"),
            new TestCase("ca", List.of("car", "card", "care"), "несколько слов под префиксом"),
            new TestCase("car", List.of("car", "card", "care"), "префикс сам слово и продолжается"),
            new TestCase("card", List.of("card"), "префикс — слово в листе"),
            new TestCase("d", List.of("dog"), "другая ветка дерева"),
            new TestCase("", List.of("car", "card", "care", "dog"), "пустой префикс — все слова"),
        };

        for (TestCase testCase : testCases) {
            List<String> actual = new ArrayList<>(trie.wordsWithPrefix(testCase.prefix()));
            actual.sort(null);
            check(actual.equals(testCase.expected()),
                  testCase.name() + ": \"" + testCase.prefix() + "\" -> " + actual
                          + " (ожидалось " + testCase.expected() + ")");
        }
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
