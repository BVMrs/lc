package nc150.lists;

import java.util.HashMap;
import java.util.Map;

public class p0006_0146_lru_cache {
  
  public static void main(String[] args) {
    LRUCache lRUCache = new LRUCache(2);
    lRUCache.put(1, 1);
    lRUCache.put(2, 2);
    System.out.println(lRUCache.get(1));
    lRUCache.put(3, 3);
    System.out.println(lRUCache.get(2));
    lRUCache.put(4, 4);
    System.out.println(lRUCache.get(1));
    System.out.println(lRUCache.get(3));
    System.out.println(lRUCache.get(4));
  }
  
  static class LRUCache {
    ListNode preHead = new ListNode(-1);
    ListNode postEnd = new ListNode(-2);
    
    int maxSize;
    
    Map<Integer, ListNode> cache;
    
    public LRUCache(int capacity) {
      cache = new HashMap<>();
      maxSize = capacity;
      
      preHead.next = postEnd;
      postEnd.prev = preHead;
    }
    
    public int get(int key) {
      if (cache.containsKey(key)) {
        ListNode tmp = cache.get(key);
        
        removeNode(tmp);
        insertAtNode(preHead, tmp);
        
        return cache.get(key).val;
      }
      
      return -1;
    }
    
    public void put(int key, int value) {
      if (cache.containsKey(key)) {
        ListNode existing = cache.get(key);
        existing.val = value;
        removeNode(existing);
        insertAtNode(preHead, existing);
        return;
      }
      
      if (cache.size() == maxSize) {
        ListNode lru = postEnd.prev;
        cache.remove(lru.key);
        removeNode(lru);
      }
      
      ListNode newNode = new ListNode(key, value);
      insertAtNode(preHead, newNode);
      
      cache.put(key, newNode);
    }
    
    public static void insertAtNode(ListNode node, ListNode curr) {
      ListNode tmp = node.next;
      node.next = curr;
      
      curr.next = tmp;
      curr.prev = node;
      
      if (curr.next != null) {
        curr.next.prev = curr;
      }
    }
    
    public static void removeNode(ListNode node) {
      if (node.prev != null) node.prev.next = node.next;
      if (node.next != null) node.next.prev = node.prev;
    }
    
  }
  

  static class ListNode {
    int val, key;
    ListNode next;
    ListNode prev;
    
    ListNode(int x, ListNode other) {
      val = x;
      next = other;
    }
    
    ListNode(int x) {
      val = x;
      next = null;
    }
    
    ListNode(int x, int y) {
      val = y;
      key = x;
      next = null;
    }
    
    static void print(ListNode head) {
      ListNode curr = head;
      
      while (curr != null) {
        System.out.println(curr.val);
        curr  = curr.next;
      }
    }
  }
  
}
