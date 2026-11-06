package block08_linked_lists;

import java.util.List;
import java.util.function.UnaryOperator;

/**
 * LeetCode 206 — Reverse Linked List (Easy). Перестановка ссылок в односвязном
 * списке.
 * <p>
 * Развернуть список на месте: новых узлов не создаётся, у каждого узла
 * меняется только ссылка {@code next}. Условие просит оба способа —
 * итеративный и рекурсивный.
 * <p>
 * {@link #reverseList} — итеративный: три ссылки previous, current, next идут
 * по списку, и на каждом шаге ссылка текущего узла поворачивается назад.
 * Время O(n), память O(1).
 * <p>
 * {@link #reverseListRecursive} — рекурсивный: сначала развернуть хвост, затем
 * подвесить текущий узел в конец развёрнутого хвоста. Время O(n), память O(n)
 * на стек вызовов.
 *
 * @see <a href="../../docs/problems/block08_linked_lists/ReverseLinkedList.md">ReverseLinkedList.md</a>
 */
public class ReverseLinkedList {

    public static ListNode reverseList(ListNode head) {
        /*
         * previous — начальный узел уже развёрнутой части; в начале она пуста.
         * current — первый узел ещё не развёрнутой части.
         */
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            /*
             * Ссылка current.next — единственный путь к остатку списка.
             * Её надо сохранить ДО того, как переписать: после присваивания
             * current.next = previous остаток недостижим.
             */
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        /* current дошёл до null, значит previous стоит на последнем узле исходного списка. */
        return previous;
    }

    /*
     * Проверка head == null — не охранная, а часть базового случая: условие
     * прямо допускает пустой список. head.next == null — второй базовый случай:
     * список из одного узла уже развёрнут, и его узел станет новым началом.
     * Он же останавливает спуск: каждый вызов получает список на узел короче.
     */
    public static ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseListRecursive(head.next);
        /*
         * После разворота хвоста head.next по-прежнему указывает на тот узел,
         * который был вторым, — а теперь он последний в развёрнутом хвосте.
         * Подвешиваем head за ним и обрываем старую ссылку вперёд.
         */
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    public static void main(String[] args) {
        /*
         * Ветви reverseList и тесты, которые их закрывают:
         *   1) цикл не начался ............................ пустой список
         *   2) цикл сделал один шаг ....................... один узел
         *   3) цикл сделал несколько шагов ................ примеры 1 и 2
         * Ветви reverseListRecursive:
         *   1) head == null ............................... пустой список
         *   2) head.next == null .......................... один узел
         *   3) рекурсивный спуск .......................... примеры 1 и 2
         * Отдельно проверено то, что легко сломать: разворот идёт на месте
         * (новых узлов нет, бывший последний узел стал начальным), у бывшего
         * начального узла next обнулён, и предельный по условию список
         * из 5000 узлов рекурсия выдерживает.
         */
        record TestCase(int[] values, List<Integer> expected, String name) {
        }

        TestCase[] testCases = {
                new TestCase(new int[]{1, 2, 3, 4, 5}, List.of(5, 4, 3, 2, 1), "пример 1 из условия"),
                new TestCase(new int[]{1, 2}, List.of(2, 1), "пример 2: два узла"),
                new TestCase(new int[]{}, List.of(), "пример 3: пустой список"),
                new TestCase(new int[]{7}, List.of(7), "один узел — список не меняется"),
                new TestCase(new int[]{3, 3, 1}, List.of(1, 3, 3), "повторяющиеся значения"),
                new TestCase(new int[]{-5000, 0, 5000}, List.of(5000, 0, -5000), "края диапазона значений"),
        };

        record Variant(String name, UnaryOperator<ListNode> reverse) {
        }
        Variant[] variants = {
                new Variant("Iterative", ReverseLinkedList::reverseList),
                new Variant("Recursive", ReverseLinkedList::reverseListRecursive),
        };

        for (Variant variant : variants) {
            for (TestCase testCase : testCases) {
                List<Integer> actual = ListNode.toValues(
                        variant.reverse().apply(ListNode.fromValues(testCase.values())));
                check(actual.equals(testCase.expected()),
                        variant.name() + ": " + testCase.name() + " -> " + actual
                                + " (ожидалось " + testCase.expected() + ")");
            }

            /* Разворот на месте: узлы те же, переставлены только ссылки. */
            ListNode head = ListNode.fromValues(1, 2, 3);
            ListNode last = head.next.next;
            ListNode reversed = variant.reverse().apply(head);
            check(reversed == last && head.next == null,
                    variant.name() + ": бывший последний узел стал начальным, у бывшего начального next пуст");

            /* Предельный список по ограничениям: 5000 узлов. */
            int limit = 5000;
            List<Integer> reversedChain = ListNode.toValues(
                    variant.reverse().apply(ListNode.chainOfLength(limit)));
            check(reversedChain.size() == limit && reversedChain.get(0) == limit - 1
                            && reversedChain.get(limit - 1) == 0,
                    variant.name() + ": список из " + limit + " узлов развёрнут целиком");
        }
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
