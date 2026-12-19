package block08_linked_lists;

import java.util.List;

/**
 * Тренировка: развернуть односвязный список на месте.
 * Тот же приём, что в {@link ReverseLinkedList} (LeetCode 206).
 * <p>
 * Ограничения (как в LeetCode 206): число узлов от 0 до 5000,
 * -5000 <= Node.val <= 5000.
 * <p>
 * Ожидается: время O(n), память O(1), новых узлов не создавать.
 *
 * @see <a href="../../docs/problems/block08_linked_lists/ReverseLinkedList.md">ReverseLinkedList.md</a>
 */
public class ReverseLinkedListPractice {

    public static ListNode reverseList(ListNode head) {
        ListNode next = head;
        ListNode current = null;
        ListNode previous = null;

        while (next != null) {
            current = next;
            next = current.next;
            current.next = previous;
            previous = current;
        }

        return current;
    }

    public static void main(String[] args) {
        /*
         * Что проверяет каждый тест:
         *   1) примеры из условия ............................ [1,2,3,4,5], [1,2], []
         *   2) один узел
         *   3) повторяющиеся значения и края диапазона
         *   4) разворот на месте ............................. узлы те же, переставлены ссылки
         *   5) самый длинный список по ограничениям .......... 5000 узлов
         */
        record TestCase(int[] values, List<Integer> expected, String name) {}

        TestCase[] testCases = {
            new TestCase(new int[]{1, 2, 3, 4, 5}, List.of(5, 4, 3, 2, 1), "пример 1"),
            new TestCase(new int[]{1, 2}, List.of(2, 1), "пример 2, два узла"),
            new TestCase(new int[]{}, List.of(), "пример 3, пустой список"),
            new TestCase(new int[]{7}, List.of(7), "один узел"),
            new TestCase(new int[]{3, 3, 1}, List.of(1, 3, 3), "повторяющиеся значения"),
            new TestCase(new int[]{-5000, 0, 5000}, List.of(5000, 0, -5000), "края диапазона значений"),
        };

        for (TestCase testCase : testCases) {
            List<Integer> actual = ListNode.toValues(
                    reverseList(ListNode.fromValues(testCase.values())));
            check(actual.equals(testCase.expected()),
                  testCase.name() + " -> " + actual
                          + " (ожидалось " + testCase.expected() + ")");
        }

        /* Разворот на месте: бывший последний узел стал первым, у бывшего первого next пуст. */
        ListNode head = ListNode.fromValues(1, 2, 3);
        ListNode last = head.next.next;
        ListNode reversed = reverseList(head);
        check(reversed == last && head.next == null,
              "на месте: узел 3 стал первым, у узла 1 next равен null");

        /* Самый длинный список по ограничениям. */
        int maxLength = 5000;
        List<Integer> reversedChain = ListNode.toValues(
                reverseList(ListNode.chainOfLength(maxLength)));
        check(reversedChain.size() == maxLength
                      && reversedChain.get(0) == maxLength - 1
                      && reversedChain.get(maxLength - 1) == 0,
              "список из " + maxLength + " узлов развёрнут целиком");
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
