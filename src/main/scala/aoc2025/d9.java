package aoc2025;

import java.io.IOException;
import java.util.*;

import static aoc2025.Utils.loadContents;

public class d9 {
  public static void main(String[] args) throws IOException {
    String inputs = loadContents("9", "1", "2025");
    System.out.println(inputs);
    
    inputs = "7,1\n" +
        "11,1\n" +
        "11,7\n" +
        "9,7\n" +
        "9,5\n" +
        "2,5\n" +
        "2,3\n" +
        "7,3";
    
    String [] inputLines = inputs.split("\n");
    
    Map<Long, Long> map = new HashMap<>();
    long ans_1s = 0;
    
    
    for (String input : inputLines) {
      String[] coordinates = input.split(",");
      
      map.put(
          Long.parseLong(coordinates[0]),
          Long.parseLong(coordinates[1])
      );
    }
    
    List<List<Long>> combinations = getCombinations(map);
    
    for (List<Long> combination : combinations) {
      ans_1s = Math.max(ans_1s, combination.get(0) * combination.get(1));
    }
    
    System.out.println(ans_1s);
  }
  
  private static List<List<Long>> getCombinations(Map<Long, Long> grid) {
    List<Long> arr = new ArrayList<>(grid.keySet());
    List<List<Long>> pairs = new ArrayList<>();
    
    
    for (int i = 0; i < arr.size(); i++) {
      for (int j = i + 1; j < arr.size(); j++) {
        pairs.add(Arrays.asList(arr.get(i), arr.get(j)));
      }
    }
    
    return pairs;
  }
}
