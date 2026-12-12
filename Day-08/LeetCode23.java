// --------------LeetCode 23 : Merge k Sorted Lists---------------------
// 1. PriorityQueue (Min Heap)
// 2. Linked Lists


// There are two common approaches:
// - Brute force: Put all elements into an array, sort them, and create a linked list.
// - Optimal: Use a Min Heap (PriorityQueue).


import java.util.*;

public class LeetCode23{

    static class ListNode{
        int val;
        ListNode next;

        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists){
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        for (ListNode node : lists){
            if(node != null){
                pq.add(node);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (!pq.isEmpty()){
            ListNode small = pq.poll();

            if(small.next != null){
                pq.add(small.next);
            }

            tail.next = small;
            tail = tail.next;
            tail.next = null;
        }

        return dummy.next;
    }

    public static void printList(ListNode head){
        ListNode temp = head;

        while(temp != null){
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        // First list: 1 -> 4 -> 5
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(5);

        // Second list: 1 -> 3 -> 4
        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(3);
        l2.next.next = new ListNode(4);

        // Third list: 2 -> 6
        ListNode l3 = new ListNode(2);
        l3.next = new ListNode(6);

        ListNode[] lists = {l1, l2, l3};

        System.out.println("Original Linked Lists:");

        for (int i = 0; i < lists.length; i++) {
            System.out.print("List " + (i + 1) + ": ");
            printList(lists[i]);
        }

        ListNode result = mergeKLists(lists);

        System.out.println("\nMerged Sorted Linked List:");
        printList(result);
    }
}
