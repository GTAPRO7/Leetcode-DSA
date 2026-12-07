import java.util.ArrayList;
import java.util.List;

class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class ReverseLinkedListII {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        ListNode curr = prev.next;

        for (int i = 0; i < right - left; i++) {
            ListNode nodeToMove = curr.next;
            curr.next = nodeToMove.next;
            nodeToMove.next = prev.next;
            prev.next = nodeToMove;
        }

        return dummy.next;
    }

    private static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.val);
            head = head.next;
        }
        return result;
    }

    public static void main(String[] args) {
        ReverseLinkedListII solution = new ReverseLinkedListII();

        ListNode head1 = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test Case 1:");
        System.out.println("Input:    head = [1, 2, 3, 4, 5], left = 2, right = 4");
        System.out.println("Output:   " + toList(solution.reverseBetween(head1, 2, 4)));
        System.out.println("Expected: [1, 4, 3, 2, 5]\n");

        ListNode head2 = buildList(new int[]{5});
        System.out.println("Test Case 2:");
        System.out.println("Input:    head = [5], left = 1, right = 1");
        System.out.println("Output:   " + toList(solution.reverseBetween(head2, 1, 1)));
        System.out.println("Expected: [5]\n");

        ListNode head3 = buildList(new int[]{1, 2, 3, 4});
        System.out.println("Test Case 3 (left = 1):");
        System.out.println("Input:    head = [1, 2, 3, 4], left = 1, right = 3");
        System.out.println("Output:   " + toList(solution.reverseBetween(head3, 1, 3)));
        System.out.println("Expected: [3, 2, 1, 4]");
    }
}