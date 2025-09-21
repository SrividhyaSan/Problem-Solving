package StudyOpedia;

    class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//        public static ListNode deserialize(String data) {
//            // Implement deserialization logic if required
//            return new ListNode(); // Placeholder
//        }

    }

public class CreateLinkedListAndAdd {
        public static void main(String[] args) {
            int a[]={9,9,9,9,9,9,9};
            int b[]={9,9,9,9};
            CreateLinkedListAndAdd obj=new CreateLinkedListAndAdd();
            obj.addTwoNumbers(obj.toLinkedList(a), obj.toLinkedList(b));
        }

        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            ListNode dummy = new ListNode(0);
            ListNode current = dummy;
            int carry = 0;
            while (l1 != null || l2 != null || carry != 0) {
                int sum = (l1 == null ? 0 : l1.val) + (l2 == null ? 0 : l2.val) + carry;
                carry = sum / 10;
                current.next = new ListNode(sum % 10);
                current = current.next;
                if (l1 != null) l1 = l1.next;
                if (l2 != null) l2 = l2.next;
            }
            printRes(dummy.next);
            return dummy.next;
        }

        private static void printRes(ListNode head) {
            ListNode current = head;
            while (current != null) {
                System.out.print(current.val + " ");
                current = current.next;
            }
        }

        public ListNode toLinkedList(int[] a) {
            ListNode dummy = new ListNode(0);
            ListNode current = dummy;
            for (int num : a) {
                current.next = new ListNode(num);
                current = current.next;
            }
            return dummy.next;
        }
    }
