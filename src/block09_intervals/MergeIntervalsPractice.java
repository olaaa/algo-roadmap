package block09_intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Тренировка: слияние пересекающихся интервалов (LeetCode 56, Merge Intervals).
 * <p>
 * Дан массив интервалов {@code [start, end]}. Объединить все пересекающиеся
 * интервалы и вернуть массив непересекающихся, покрывающих все входные.
 * Интервалы, которые касаются в одной точке ({@code [1,4]} и {@code [4,5]}),
 * тоже считаются пересекающимися.
 * <p>
 * Ограничения (как в LeetCode 56): 1 <= intervals.length <= 10⁴,
 * intervals[i].length == 2, 0 <= start <= end <= 10⁴.
 * Порядок интервалов на входе произвольный.
 * <p>
 * Порядок интервалов в ответе в тестах — по возрастанию начала.
 *
 * @see <a href="https://leetcode.com/problems/merge-intervals/">LeetCode 56</a>
 * [[a, b], [c, d]]
 */
public class MergeIntervalsPractice {

    public static int[][] merge(int[][] intervals) {
        if (intervals.length < 2) {
            return intervals;
        }

        // сортировкой добиваемся того, чтобы стало a <= c
        Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));
        List<int[]> result = new ArrayList<>();
//        первый шаг, берем два первых интервала
        result.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            inner(result.getLast(), intervals[i], result);
        }

        return result.toArray(new int[0][]);
    }

    private static void inner(int[] ab, int[] cd, List<int[]> result) {
        int a = ab[0];
        int c = cd[0];
        int b = ab[1];

//  "c" находится между a и b
        boolean isOverlapping = a <= c && c <= b;
        if (isOverlapping) {
            int d = cd[1];
            result.set(result.size() - 1, new int[]{a, Math.max(b, d)});
        } else {
            result.add(cd);
        }
    }

    public static void main(String[] args) {
        /*
         * Что проверяет каждый тест:
         *   1) примеры из условия ............................ 1, 2, 3
         *   2) один интервал
         *   3) ни одного пересечения
         *   4) все интервалы сливаются в один
         *   5) интервал целиком внутри другого
         *   6) несколько интервалов внутри одного длинного ... [[1,10],[2,3],[4,5]]
         *   7) одинаковые начала
         *   8) интервал нулевой длины ........................ [5,5]
         *   9) края диапазона значений ....................... 0 и 10⁴
         */
        record TestCase(int[][] intervals, int[][] expected, String name) {
        }

        TestCase[] testCases = {
                new TestCase(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}},
                        new int[][]{{1, 6}, {8, 10}, {15, 18}}, "пример 1"),
                new TestCase(new int[][]{{1, 4}, {4, 5}},
                        new int[][]{{1, 5}}, "пример 2, касаются в точке 4"),
                new TestCase(new int[][]{{4, 7}, {1, 4}},
                        new int[][]{{1, 7}}, "пример 3, вход не по порядку"),
                new TestCase(new int[][]{{2, 3}},
                        new int[][]{{2, 3}}, "один интервал"),
                new TestCase(new int[][]{{8, 9}, {1, 2}, {4, 6}},
                        new int[][]{{1, 2}, {4, 6}, {8, 9}}, "ни одного пересечения"),
                new TestCase(new int[][]{{3, 5}, {1, 3}, {5, 8}, {7, 12}},
                        new int[][]{{1, 12}}, "все сливаются в один"),
                new TestCase(new int[][]{{1, 6}, {2, 5}},
                        new int[][]{{1, 6}}, "второй целиком внутри первого"),
                new TestCase(new int[][]{{1, 10}, {2, 3}, {4, 5}},
                        new int[][]{{1, 10}}, "несколько внутри одного длинного"),
                new TestCase(new int[][]{{1, 4}, {1, 2}},
                        new int[][]{{1, 4}}, "одинаковые начала"),
                new TestCase(new int[][]{{5, 5}, {1, 3}, {5, 7}},
                        new int[][]{{1, 3}, {5, 7}}, "интервал нулевой длины"),
                new TestCase(new int[][]{{10000, 10000}, {0, 0}, {0, 10000}},
                        new int[][]{{0, 10000}}, "края диапазона значений"),
        };

        for (TestCase testCase : testCases) {
            String input = Arrays.deepToString(testCase.intervals());
            int[][] actual = merge(testCase.intervals());
            check(Arrays.deepEquals(actual, testCase.expected()),
                    testCase.name() + ": " + input
                    + " -> " + Arrays.deepToString(actual)
                    + " (ожидалось " + Arrays.deepToString(testCase.expected()) + ")");
        }
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
