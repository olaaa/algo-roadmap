package block02_strings_stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/**
 * Тренировка: правильная скобочная последовательность.
 * Тот же приём, что в {@link ValidParentheses} (LeetCode 20).
 * <p>
 * Дана строка из символов ()[]{}. Вернуть true, если каждая открывающая
 * скобка закрыта скобкой того же типа и в правильном порядке.
 * <p>
 * Ограничения (как в LeetCode 20): 1 <= text.length() <= 10⁴,
 * строка состоит только из символов ()[]{}.
 * <p>
 * Ожидается: время O(n), память O(n).
 *
 * @see <a href="../../docs/problems/block02_strings_stack/ValidParentheses.md">ValidParentheses.md</a>
 */
public class ValidParenthesesPractice {
    // Immutable map
    static final Map<Character, Character> CLOSE_TO_OPEN_PARENTHESES = Map.of(
            ')', '(', ']', '[', '}', '{'
    );

    public static boolean isValid(String text) {
        Deque<Character> openParenthesisStack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char currParenthesis = text.charAt(i);
//            текущая -- закрывающая
            if (CLOSE_TO_OPEN_PARENTHESES.containsKey(currParenthesis)) {
                Character pairedOpen = CLOSE_TO_OPEN_PARENTHESES.get(currParenthesis);
                if (pairedOpen.equals(openParenthesisStack.peek())) { // peek() можешь вернуть null
                    openParenthesisStack.pop();
                } else {
                    return false;
                }
            } else {             // открывающую кладём
                openParenthesisStack.push(currParenthesis);
            }
        }

        return openParenthesisStack.isEmpty();
    }

    public static void main(String[] args) {
        /*
         * Что проверяет каждый тест:
         *   1) примеры из условия ............................ "()", "()[]{}", "(]", "([)]"
         *   2) вложенность ................................... "([{}])", "{[()]}"
         *   3) закрывающая не той скобкой .................... "(])"
         *   4) закрывающих больше, чем открывающих ........... ")", "())"
         *   5) открывающие остались незакрытыми .............. "(", "([{"
         */
        record TestCase(String text, boolean expected, String name) {
        }

        TestCase[] testCases = {
                new TestCase("()", true, "пример 1, одна пара"),
                new TestCase("()[]{}", true, "пример 2, три пары подряд"),
                new TestCase("(]", false, "пример 3, другой тип скобки"),
                new TestCase("([)]", false, "пример 4, нарушен порядок закрытия"),
                new TestCase("([{}])", true, "полная вложенность"),
                new TestCase("{[()]}", true, "вложенность в другом порядке"),
                new TestCase("(])", false, "лишняя закрывающая другого типа в середине"),
                new TestCase(")", false, "одна закрывающая"),
                new TestCase("())", false, "лишняя закрывающая в конце"),
                new TestCase("(", false, "одна открывающая"),
                new TestCase("([{", false, "три открывающих"),
        };

        for (TestCase testCase : testCases) {
            boolean actual = isValid(testCase.text());
            check(actual == testCase.expected(),
                    testCase.name() + ": \"" + testCase.text() + "\""
                    + " -> " + actual + " (ожидалось " + testCase.expected() + ")");
        }
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
