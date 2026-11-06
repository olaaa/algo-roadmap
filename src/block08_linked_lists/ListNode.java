package block08_linked_lists;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Узел односвязного списка — общий для всех задач блока 8.
 * <p>
 * Имена полей {@code val} и {@code next} и три конструктора взяты из условия
 * LeetCode: там этот класс дан заранее, и на собеседовании его тоже приносят
 * готовым. Поэтому правило проекта о раскрывающих именах здесь не действует —
 * менять чужой контракт нельзя.
 * <p>
 * Статические методы ниже — вспомогательные для тестов, в решениях задач
 * не используются.
 */
public class ListNode {

    public int val;

    @Nullable
    public ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, @Nullable ListNode next) {
        this.val = val;
        this.next = next;
    }

    /**
     * Собирает список из значений в том порядке, в каком LeetCode печатает
     * примеры: {@code [1, 2, 3]} — это {@code 1 -> 2 -> 3}. Пустой вызов даёт
     * пустой список, то есть {@code null}.
     * <p>
     * Список строится с хвоста: каждый новый узел встаёт перед уже собранными,
     * поэтому ссылку на последний узел держать не нужно.
     */
    public static ListNode fromValues(int... values) {
        ListNode head = null;
        for (int position = values.length - 1; position >= 0; position--) {
            head = new ListNode(values[position], head);
        }
        return head;
    }

    /**
     * Обратная операция к {@link #fromValues}: значения узлов по порядку,
     * от начального узла до последнего. Пустой список даёт пустой список значений.
     */
    public static List<Integer> toValues(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode current = head; current != null; current = current.next) {
            values.add(current.val);
        }
        return values;
    }

    /**
     * Строит список заданной длины со значениями от нуля по порядку.
     * Нужно тестам, чтобы проверить поведение на самом длинном списке,
     * какой допускают ограничения задачи.
     */
    public static ListNode chainOfLength(int length) {
        ListNode head = null;
        for (int nodeValue = length - 1; nodeValue >= 0; nodeValue--) {
            head = new ListNode(nodeValue, head);
        }
        return head;
    }

    public static void main(String[] args) {
        /*
         * Ветви fromValues и тесты, которые их закрывают:
         *   1) цикл не начался ............................ пустой вызов
         *   2) цикл сделал один шаг ....................... один узел
         *   3) цикл сделал несколько шагов ................ [1, 2, 3]
         * Форма списка проверяется по полям напрямую, а не через toValues:
         * иначе ошибка, общая для обоих методов, осталась бы незамеченной.
         */
        check(fromValues() == null, "fromValues: пустой вызов даёт пустой список");

        ListNode single = fromValues(7);
        check(single.val == 7 && single.next == null, "fromValues: [7] — один узел, next пуст");

        ListNode three = fromValues(1, 2, 3);
        check(three.val == 1 && three.next.val == 2 && three.next.next.val == 3
                        && three.next.next.next == null,
                "fromValues: [1, 2, 3] — порядок узлов совпадает с порядком значений");

        /*
         * Ветви toValues:
         *   1) цикл не начался ............................ пустой список
         *   2) цикл прошёл несколько узлов ................ список, собранный конструкторами
         */
        check(toValues(null).isEmpty(), "toValues: пустой список даёт пустой список значений");
        ListNode builtByHand = new ListNode(4, new ListNode(5, new ListNode(6)));
        check(toValues(builtByHand).equals(List.of(4, 5, 6)),
                "toValues: список, собранный конструкторами, — [4, 5, 6]");

        /* Круговая проверка: значения → список → значения дают исходные значения. */
        int[][] records = {{1}, {1, 2}, {-5000, 0, 5000}, {3, 3, 3}};
        for (int[] record : records) {
            List<Integer> restored = toValues(fromValues(record));
            List<Integer> expected = new ArrayList<>();
            for (int value : record) {
                expected.add(value);
            }
            check(restored.equals(expected), "круг: " + expected + " -> " + restored);
        }

        /*
         * Ветви chainOfLength:
         *   1) цикл не начался ............................ длина 0
         *   2) цикл работал ............................... длина 3
         */
        check(chainOfLength(0) == null, "chainOfLength: длина 0 даёт пустой список");
        check(toValues(chainOfLength(3)).equals(List.of(0, 1, 2)),
                "chainOfLength: длина 3 — [0, 1, 2]");
    }

    private static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS" : "FAIL") + " — " + name);
    }
}
