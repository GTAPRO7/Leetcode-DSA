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

public class AddTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
        }

        return dummy.next;
    }

    private static ListNode buildList(int[] digits) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int d : digits) {
            tail.next = new ListNode(d);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> out = new ArrayList<>();
        while (head != null) {
            out.add(head.val);
            head = head.next;
        }
        return out;
    }

    public static void main(String[] args) {
        AddTwoNumbers solution = new AddTwoNumbers();

        ListNode l1_1 = buildList(new int[]{2, 4, 3});
        ListNode l2_1 = buildList(new int[]{5, 6, 4});
        System.out.println("Test Case 1:");
        System.out.println("Input:    l1 = [2, 4, 3], l2 = [5, 6, 4]");
        System.out.println("Output:   " + toList(solution.addTwoNumbers(l1_1, l2_1)));
        System.out.println("Expected: [7, 0, 8]\n");

        ListNode l1_2 = buildList(new int[]{0});
        ListNode l2_2 = buildList(new int[]{0});
        System.out.println("Test Case 2:");
        System.out.println("Input:    l1 = [0], l2 = [0]");
        System.out.println("Output:   " + toList(solution.addTwoNumbers(l1_2, l2_2)));
        System.out.println("Expected: [0]\n");

        ListNode l1_3 = buildList(new int[]{9, 9, 9, 9, 9, 9, 9});
        ListNode l2_3 = buildList(new int[]{9, 9, 9, 9});
        System.out.println("Test Case 3:");
        System.out.println("Input:    l1 = [9, 9, 9, 9, 9, 9, 9], l2 = [9, 9, 9, 9]");
        System.out.println("Output:   " + toList(solution.addTwoNumbers(l1_3, l2_3)));
        System.out.println("Expected: [8, 9, 9, 9, 0, 0, 0, 1]");
    }
}