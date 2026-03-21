package nc150.lists;

import java.util.Arrays;

public class p0002_141_linked_list_cycle {
  
  public static void main(String[] args) {
    ListNode head1 = new ListNode(3);
    head1.next = new ListNode(2);
    head1.next.next = new ListNode(0);
    head1.next.next.next = new ListNode(-4);
    head1.next.next.next.next = head1.next; // cycle: -4 -> 2
    
    boolean result = hasCycle(head1);
    
    System.out.println(result);
  }
  
  public static boolean hasCycle(ListNode head) {
    ListNode sp = head;
    ListNode fp = head;
    
    while (sp != null && fp != null && fp.next != null) {
      sp = sp.next;
      fp = fp.next.next;
      
      if (sp == fp) return true;
    }
    
    return false;
  }
  
  static class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
      val = x;
      next = null;
    }
  }
}
