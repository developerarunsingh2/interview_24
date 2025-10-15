package org.example.interview;

public class ListNode {
    ListNode next;
    int val;

    ListNode(){}

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(ListNode next, int val) {
        this.next = next;
        this.val = val;
    }
}
