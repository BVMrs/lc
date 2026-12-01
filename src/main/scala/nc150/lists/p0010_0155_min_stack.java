package nc150.lists;

public class p0010_0155_min_stack {
  
  public static void main(String[] args) {
   MinStack obj = new MinStack();
   int val = -1;
   obj.push(val);
   obj.pop();
   int param_3 = obj.top();
   int param_4 = obj.getMin();
  }
  
  static class MinStack {
    ListNode preHead;
    ListNode postEnd;
    
    public MinStack() {
      this.preHead = new ListNode();
      this.postEnd = new ListNode();
      
      this.preHead.next = this.postEnd;
      this.postEnd.prev = this.preHead;
    }
    
    public void push(int val) {
      ListNode curr = new ListNode(val);
      this.postEnd.prev = curr;
      curr.next = postEnd;
    }
    
    public void pop() {
      ListNode curr = this.postEnd.prev;
      
      curr.prev.next = this.postEnd;
      this.postEnd = curr.prev;
    }
    
    public int top() {
      return this.postEnd.prev.val;
    }
    
    public int getMin() {
      // O(1) => HashMap / HashSet
      
    }
    
    private static class ListNode {
      int val;
      ListNode next;
      ListNode prev;
      
      ListNode() {}
      
      ListNode(int val) {
        this.val = val;
      }
      
      ListNode(int val, ListNode next, ListNode prev) {
        this.val = val;
        this.next = next;
        this.prev = prev;
      }
    }
  }
  
}
