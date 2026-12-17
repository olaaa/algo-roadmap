package block04_sliding_window;

import java.util.Arrays;

/**
 * Тренировка: максимальная сумма среди всех непрерывных подмассивов длины
 * ровно k. Скользящее окно фиксированной ширины, тот же приём, что в
 * {@link MaxAverageSubarray} (LeetCode 643), только без деления на k.
 * <p>
 * Ограничения (как в 643): 1 <= k <= nums.length <= 10^5,
 * -10^4 <= nums[i] <= 10^4. Сумма окна не больше 10^9 — помещается в int.
 * <p>
 * Ожидается: время O(n), память O(1).
 *
 * @see <a href="../../docs/problems/block04_sliding_window/MaxAverageSubarray.md">MaxAverageSubarray.md</a>
 */
public class MaxSumSubarrayPractice {

    public static int findMaxSum(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxSum = sum;
        for (int i = 1, j = k; j < nums.length; i++, j++) {
            sum = sum - nums[i - 1] + nums[j];
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        /*
         * Что проверяет каждый тест:
         *   1) пример из разбора ............................. [2,1,5,1,3,2], k = 3
         *   2) лучшее окно первое ............................ максимум не обновляется
         *   3) лучшее окно последнее ......................... сдвиг доезжает до края
         *   4) окно во весь массив ........................... k == n, сдвигов нет
         *   5) окно из одного элемента ....................... k = 1
         *   6) все числа отрицательные ....................... начальный максимум не 0
         *   7) все окна с одинаковой суммой
         * Охранных проверок нет: ограничения задают 1 <= k <= n.
         */
        record TestCase(int[] nums, int windowSize, int expected, String name) {
        }

        TestCase[] testCases = {
                new TestCase(new int[]{2, 1, 5, 1, 3, 2}, 3, 9, "пример из разбора"),
                new TestCase(new int[]{9, 1, 1, 1, 1}, 2, 10, "лучшее окно первое"),
                new TestCase(new int[]{1, 1, 1, 1, 9}, 2, 10, "лучшее окно последнее"),
                new TestCase(new int[]{1, 2, 3}, 3, 6, "окно во весь массив, сдвигов нет"),
                new TestCase(new int[]{5}, 1, 5, "один элемент, окно в него"),
                new TestCase(new int[]{0, 4, 0, 3, 2}, 1, 4, "k = 1, ищем максимум"),
                new TestCase(new int[]{-5, -2, -8}, 2, -7, "все числа отрицательные"),
                new TestCase(new int[]{4, 0, 4, 0}, 2, 4, "все окна с одинаковой суммой"),
                new TestCase(new int[]{-10000, 10000}, 2, 0, "края диапазона значений"),
        };

        for (TestCase testCase : testCases) {
            int actual = findMaxSum(testCase.nums(), testCase.windowSize());
            check(actual == testCase.expected(),
                    testCase.name() + ": " + Arrays.toString(testCase.nums())
                    + ", k = " + testCase.windowSize()
                    + " -> " + actual + " (ожидалось " + testCase.expected() + ")");
        }

        /* Предельная сумма: сто тысяч раз по десять тысяч — миллиард, int выдержит. */
        int length = 100_000;
        int[] maxValues = new int[length];
        Arrays.fill(maxValues, 10_000);
        check(findMaxSum(maxValues, length) == 1_000_000_000,
                "предельная сумма 10^9 помещается в int");
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
