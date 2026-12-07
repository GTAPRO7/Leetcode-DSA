import java.util.ArrayList;
import java.util.List;

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class DeleteDuplicatesII {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {
            if (curr.next != null && curr.val == curr.next.val) {
                int dupVal = curr.val;
                while (curr != null && curr.val == dupVal) {
                    curr = curr.next;
                }
                prev.next = curr;
            } else {
                prev = curr;
                curr = curr.next;
            }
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
        DeleteDuplicatesII solution = new DeleteDuplicatesII();

        ListNode head1 = buildList(new int[] { 1, 2, 3, 3, 4, 4, 5 });
        System.out.println("Test Case 1:");
        System.out.println("Input:    [1, 2, 3, 3, 4, 4, 5]");
        System.out.println("Output:   " + toList(solution.deleteDuplicates(head1)));
        System.out.println("Expected: [1, 2, 5]\n");

        ListNode head2 = buildList(new int[] { 1, 1, 1, 2, 3 });
        System.out.println("Test Case 2:");
        System.out.println("Input:    [1, 1, 1, 2, 3]");
        System.out.println("Output:   " + toList(solution.deleteDuplicates(head2)));
        System.out.println("Expected: [2, 3]\n");

        ListNode head3 = buildList(new int[] { 2, 2, 5, 5 });
        System.out.println("Test Case 3 (All duplicates):");
        System.out.println("Input:    [2, 2, 5, 5]");
        System.out.println("Output:   " + toList(solution.deleteDuplicates(head3)));
        System.out.println("Expected: []");
    }
}