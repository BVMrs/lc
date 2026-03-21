package nc150.lists;

import java.util.Arrays;
import java.util.List;

public class p0001_021_merge_two_sorted_lists {
  public static void main(String[] args) {
    // list1: 1 -> 3 -> 5
    ListNode head1 = new ListNode(1);
    head1.next = new ListNode(3, new ListNode(5));

    // list2: 2 -> 4 -> 6
    ListNode head2 = new ListNode(2);
    head2.next = new ListNode(4, new ListNode(6));
    
    ListNode result = mergeTwoLists(head1, head2);
    
    while (result != null) {
      System.out.println(result.val);
      result = result.next;
    }
  }
  
  public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    ListNode dummy = new ListNode(-1);
    ListNode curr = dummy;
    
    while (list1 != null && list2 != null) {
      if (list1.val < list2.val) {
        curr.next = list1;
        list1 = list1.next;
      } else {
        curr.next = list2;
        list2 = list2.next;
      }
      
      curr = curr.next;
    }
    
    curr.next = (list1 == null) ? list2 : list1;
    
    return dummy.next;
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
  }
  
}
