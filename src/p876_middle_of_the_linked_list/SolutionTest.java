package p876_middle_of_the_linked_list;

import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

import common.ListNode;

class SolutionTest {

    private final Solution s = new Solution();

    private ListNode createList(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int value : values) {
            current.next = new ListNode(value);
            current = current.next;
        }

        return dummy.next;
    }

    @Test
    void shouldReturnMiddleNodeForOddLengthList() {
        ListNode head = createList(1, 2, 3, 4, 5);

        assertSame(head.next.next, s.middleNode(head));
    }

    @Test
    void shouldReturnSecondMiddleForEvenLengthList() {
        ListNode head = createList(1, 2, 3, 4, 5, 6);

        assertSame(head.next.next.next, s.middleNode(head));
    }

    @Test
    void shouldHandleSingleNodeList() {
        ListNode head = createList(1);

        assertSame(head, s.middleNode(head));
    }

    @Test
    void shouldHandleTwoNodeList() {
        ListNode head = createList(1, 2);

        assertSame(head.next, s.middleNode(head));
    }

    @Test
    void shouldHandleThreeNodeList() {
        ListNode head = createList(1, 2, 3);

        assertSame(head.next, s.middleNode(head));
    }

    @Test
    void shouldHandleFourNodeList() {
        ListNode head = createList(1, 2, 3, 4);

        assertSame(head.next.next, s.middleNode(head));
    }

    @Test
    void shouldReturnSecondMiddleForLongEvenList() {
        ListNode head = createList(1, 2, 3, 4, 5, 6, 7, 8);

        assertSame(head.next.next.next.next, s.middleNode(head));
    }

    @Test
    void shouldHandleMaximumAllowedLength() {
        int[] values = new int[100];

        for (int i = 0; i < values.length; i++) {
            values[i] = i + 1;
        }

        ListNode head = createList(values);

        // Second middle: position 51 (1-based).
        assertSame(getNodeAt(head, 50), s.middleNode(head));
    }

    @Test
    void shouldReturnOriginalNodeReference() {
        ListNode head = createList(10, 20, 30, 40, 50);

        ListNode result = s.middleNode(head);

        assertSame(head.next.next, result);
    }

    private ListNode getNodeAt(ListNode head, int index) {
        ListNode current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current;
    }

}
