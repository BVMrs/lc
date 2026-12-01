package nc150.lists;

import java.util.HashMap;
import java.util.Stack;

public class p0009_0020_valid_parantheses {
  
  public static void main(String[] args) {
    // Valid
    assert(isValid("()"));        // true - basic pair
    assert(isValid("()[]{}"));    // true - multiple types sequential
    assert(isValid("{[]}"));      // true - nested

    // Invalid
    assert(!isValid("(]"));        // false - wrong closing type
    assert(!isValid("([)]"));      // false - interleaved wrong order
    assert(!isValid("{"));         // false - unmatched open (stack not empty at end)
    assert(!isValid("}"));         // false - closing with empty stack, hits '#' sentinel
    assert(!isValid(""));          // true - empty string, seen.isEmpty() = true
  }
  
  public static boolean isValid(String s) {
    HashMap<Character, Character> mappings = new HashMap<>();
    mappings.put(')', '(');
    mappings.put(']', '[');
    mappings.put('}', '{');
    
    
    Stack<Character> seen = new Stack<>();
    
    for (int i = 0; i < s.length(); i++) {
      char curr = s.charAt(i);
      
      if (mappings.containsKey(curr)) {
        
        char top = seen.isEmpty() ? '#' : seen.pop();
        
        if (mappings.get(curr) != top) return false;
      } else seen.push(curr);
    }
    
    return seen.isEmpty();
  }
  
}
