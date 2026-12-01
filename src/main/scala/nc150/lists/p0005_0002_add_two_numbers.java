package nc150.lists;

import java.lang.Math;
import java.util.List;

public class p0005_0002_add_two_numbers {

  public static void main(String[] args) {
    // list1: 1 -> 3 -> 5
    ListNode head1 = new ListNode(1);
    head1.next = new ListNode(3, new ListNode(5));
    
    // list2: 2 -> 4 -> 6
    ListNode head2 = new ListNode(2);
    head2.next = new ListNode(4, new ListNode(6));
    
    ListNode result = addTwoNumbers(head1, head2);
    
    ListNode.print(result);
  }
  
  public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode curr1 = l1;
    ListNode curr2 = l2;

    ListNode preHead = new ListNode(-1);
    ListNode curr = preHead;
    
    int carry = 0;
    
    while (curr1 != null || curr2 != null) {
      int tmp = 0;
      tmp += carry;
      
      if (curr1 != null) tmp += curr1.val;
      if (curr2 != null) tmp += curr2.val;
      
      carry = tmp > 10 ? 1 : 0;
      
      ListNode tmpNode = new ListNode(carry + tmp % 10);
      
      curr.next = tmpNode;
      curr = curr.next;
      
      curr1 = curr1.next;
      curr2 = curr2.next;
    }
    
    curr.next = (curr1 == null) ? curr2 : curr1;
    
    return preHead.next;
  }
  
  static class ListNode {
    int val;
    ListNode next;
    ListNode(int x, ListNode other) {
      val = x;
      next = other;
    }
    
    ListNode(int x) {
      val = x;
      next = null;
    }
    
    static void print(ListNode head) {
      ListNode curr = head;
      
      while (curr != null) {
        System.out.println(curr.val);
        curr = curr.next;
      }
    }
  }
  
}
