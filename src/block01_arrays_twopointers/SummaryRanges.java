package block01_arrays_twopointers;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 228 — Summary Ranges (Easy). Паттерн «два указателя»,
 * однонаправленное движение, форма «границы диапазона» (рабочее название).
 * <p>
 * Дан отсортированный массив различных чисел. Разбить его на диапазоны подряд
 * идущих чисел и записать каждый диапазон строкой: {@code "a->b"} или {@code "a"},
 * если в диапазоне одно число. rangeStartIndex стоит на начале диапазона,
 * rangeEndIndex бежит вперёд, пока следующее число больше текущего ровно
 * на единицу; затем начало прыгает за конец. Время O(n), память O(1) сверх ответа.
 *
 * @see <a href="../../docs/problems/block01_arrays_twopointers/SummaryRanges.md">SummaryRanges.md</a>
 */
public class SummaryRanges {

    public static List<String> summaryRanges(int[] nums) {
        List<String> ranges = new ArrayList<>();

        int rangeStartIndex = 0;
        while (rangeStartIndex < nums.length) {
            /*
             * Конец диапазона сначала совпадает с началом: диапазон из одного
             * числа — законный диапазон. Дальше конец идёт вперёд, пока следующее
             * число продолжает диапазон.
             *
             * Порядок проверок в условии важен: сначала «следующий элемент
             * существует», потом обращение к nums[rangeEndIndex + 1].
             * Сложение nums[rangeEndIndex] + 1 переполнилось бы только на
             * Integer.MAX_VALUE, но такое число в отсортированном массиве
             * различных значений может стоять лишь последним — и тогда до
             * сложения дело не доходит.
             */
            int rangeEndIndex = rangeStartIndex;
            while (rangeEndIndex + 1 < nums.length
                    && nums[rangeEndIndex + 1] == nums[rangeEndIndex] + 1) {
                rangeEndIndex++;
            }

            if (rangeStartIndex == rangeEndIndex) {
                ranges.add(String.valueOf(nums[rangeStartIndex]));
            } else {
                ranges.add(nums[rangeStartIndex] + "->" + nums[rangeEndIndex]);
            }

            /*
             * Следующий диапазон начинается сразу за концом текущего. Начало
             * сдвигается минимум на единицу, поэтому внешний цикл конечен.
             */
            rangeStartIndex = rangeEndIndex + 1;
        }
        return ranges;
    }

    public static void main(String[] args) {
        /*
         * Ветви метода и тесты, которые их закрывают:
         *   1) внешний цикл не начался .................... пустой массив
         *   2) внутренний цикл не сделал ни шага .......... диапазоны из одного числа
         *   3) внутренний цикл дошёл до конца массива ..... весь массив — один диапазон
         *   4) внутренний цикл остановлен разрывом ........ примеры 1 и 2
         *   5) if: начало равно концу / не равно .......... примеры 1 и 2
         * Отдельно проверены края int: сложение + 1 на Integer.MAX_VALUE
         * и отрицательные числа, где разность легко посчитать с ошибкой знака.
         */
        record TestCase(int[] nums, List<String> expected, String name) {
        }

        TestCase[] testCases = {
                new TestCase(new int[]{0, 1, 2, 4, 5, 7}, List.of("0->2", "4->5", "7"),
                        "пример 1 из условия"),
                new TestCase(new int[]{0, 2, 3, 4, 6, 8, 9}, List.of("0", "2->4", "6", "8->9"),
                        "пример 2 из условия"),
                new TestCase(new int[]{}, List.of(), "пустой массив — пустой список"),
                new TestCase(new int[]{5}, List.of("5"), "одно число — диапазон без стрелки"),
                new TestCase(new int[]{1, 2, 3, 4}, List.of("1->4"), "весь массив — один диапазон"),
                new TestCase(new int[]{1, 3, 5}, List.of("1", "3", "5"), "ни одной пары соседних чисел"),
                new TestCase(new int[]{-3, -2, -1, 1}, List.of("-3->-1", "1"),
                        "отрицательные числа и разрыв через ноль"),
                new TestCase(new int[]{2147483646, 2147483647}, List.of("2147483646->2147483647"),
                        "верхний край int: последний диапазон кончается на MAX_VALUE"),
                new TestCase(new int[]{-2147483648, 2147483647}, List.of("-2147483648", "2147483647"),
                        "оба края int: разность не помещается в int, но и не нужна"),
                new TestCase(new int[]{-2147483648, -2147483647}, List.of("-2147483648->-2147483647"),
                        "нижний край int: диапазон начинается с MIN_VALUE"),
        };

        for (TestCase testCase : testCases) {
            List<String> actual = summaryRanges(testCase.nums());
            check(actual.equals(testCase.expected()),
                    testCase.name() + " -> " + actual + " (ожидалось " + testCase.expected() + ")");
        }
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
