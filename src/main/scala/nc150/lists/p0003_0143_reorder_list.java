package nc150.lists;

import java.util.List;

public class p0003_0143_reorder_list {
  public static void main(String[] args) {
    // list1: 1 -> 3 -> 5
    ListNode head = new ListNode(
        1,
        new ListNode(2,
          new ListNode(3,
            new ListNode(4,
              new ListNode(5,
                new ListNode(6)
        )))));
    
    reorderList(head);
  }
  
  public static void reorderList(ListNode head) {
    if (head == null || head.next == null) return;
    
    ListNode mid = findMid(head);
    
    ListNode reversedList = reverseList(mid);
    ListNode.print(mergeTwoSortedLists(head, reversedList));
  }
  
  
  public static ListNode findMid(ListNode head) {
    ListNode sp = head;
    ListNode fp = head;
    
    while (fp.next != null && fp.next.next != null) {
      sp = sp.next;
      fp = fp.next.next;
    }
    
    ListNode ans = sp.next;
    sp.next = null; // break the cycle
    
    return ans;
  }
  
  public static ListNode reverseList(ListNode head) {
    ListNode prev = head;
    ListNode curr = head.next;
    head.next = null;
    
    while (curr != null) {
      ListNode tmp = curr.next;
      curr.next = prev;
      
      prev = curr;
      curr = tmp;
    }
    
    return prev;
  }
  
  public static ListNode mergeTwoSortedLists(ListNode head1, ListNode head2) {
    ListNode curr1 = head1;
    ListNode curr2 = head2;
    
    ListNode dummy = new ListNode(-1);
    ListNode ans = dummy;
    
    while (curr1 != null && curr2 != null) {
      ans.next = curr1;
      curr1 = curr1.next;
      ans = ans.next;

      ans.next = curr2;
      curr2 = curr2.next;
      ans = ans.next;
    }
    ans.next = curr1 == null ? curr2 : curr1;
    
    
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
    
    static void print(ListNode head) {
      ListNode curr = head;
      
      while (curr != null) {
        System.out.println(curr.val);
        curr = curr.next;
      }
    }
  }
}
