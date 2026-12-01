package nc150.lists;

import java.util.Arrays;

public class p0007_0023_merge_k_sorted_lists {
  
  public static void main(String[] args) {
    ListNode l1 = new ListNode(1, new ListNode(4, new ListNode(5)));
    ListNode l2 = new ListNode(1, new ListNode(3, new ListNode(4)));
    ListNode l3 = new ListNode(2, new ListNode(6));
    ListNode[] lists = {l1, l2, l3};
    
    ListNode merged = mergeKLists(lists);
    ListNode.print(merged);
  }
  
  public static ListNode mergeKLists(ListNode[] lists) {
    
    int N = lists.length;
    while (N > 1) {
      ListNode[] newLol = new ListNode[(N + 1) / 2];
      int n = N;
      for (int i = 0; i < n; i = i + 2) {
        if (i + 1 < lists.length) {
          newLol[i / 2] = mergeTwoSortedLists(lists[i], lists[i + 1]);
        } else {
          newLol[i / 2] = lists[i];
        }
      }
      
      N = (N + 1) / 2;
      lists = newLol;
    }
    
    return lists.length > 0 ? lists[0] : null;
  }

  public static ListNode mergeTwoSortedLists(ListNode h1, ListNode h2) {
    ListNode preHead = new ListNode(-1);
    ListNode curr = preHead;
    
    while (h1 != null && h2 != null) {
      if (h1.val > h2.val) {
        curr.next = h2;
        h2 = h2.next;
      } else {
        curr.next = h1;
        h1 = h1.next;
      }
      
      curr = curr.next;
    }
    
    curr.next = h1 != null ? h1 : h2;
    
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
