package nc150.lists;

import java.util.HashMap;
import java.util.Map;

public class p0004_0138_copy_list_with_random_pointer {
  public Node copyRandomList(Node head) {
    Map<Node, Node> visited = new HashMap<>();
    Node curr = head;
    
    while (curr != null) {
      visited.put(curr, new Node(curr.val));
      curr = curr.next;
    }
    
    curr = head;
    
    while (curr != null) {
      visited.get(curr).next = visited.get(curr.next);
      visited.get(curr).random = visited.get(curr.random);
      curr = curr.next;
    }
    
    return visited.get(head);
  }
  
  class Node {
    int val;
    Node next;
    Node random;
    
    public Node(int val) {
      this.val = val;
      this.next = null;
      this.random = null;
    }
  }
}
