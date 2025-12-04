package aoc2025;

import java.io.IOException;
import java.util.*;

import static aoc2025.Utils.loadContents;

public class d3 {
  
  public static void main(String[] args) throws IOException {
    String inputs = loadContents("3", "1", "2025");
    System.out.println(inputs);
    
//    inputs =
//        "987654321111111\n" +
//        "811111111111119\n" +
//        "234234234234278\n";
//        "818181911112111";
    
    Long ans_2s = Arrays.stream(inputs.split("\n")).map(d3::findLargestJoltage_2s).reduce(0L, Long::sum);;
    
    System.out.println(ans_2s);
  }
  
  static long findLargestJoltage_2s(String number) {
    long ans = 0L;
    char[] numberArr = number.toCharArray();
    int[] numberArrInt = new int[number.length()];
    for(int i = 0; i < number.length(); i++) {
      numberArrInt[i] = numberArr[i] - '0';
    }

    StringBuilder sb = new StringBuilder();
    int tmp = -1;
    for (int i = 11; i >= 0; i--) {
      tmp = largestIndex(numberArrInt, tmp + 1, number.length() - i);
      sb.append(numberArr[tmp]);
    }

    ans = Long.parseLong(sb.toString());
    System.out.println(ans);
    return ans;
  }

  static int largestIndex(int[] arr, int start, int end) {
    int maxNumber = arr[start];
    int maxIndex = start;

    for (int i = start + 1; i < end; i++) {
      if (arr[i] > maxNumber) {
        maxNumber = arr[i];
        maxIndex = i;
      }
//      System.out.println("i:\t" + i + "\t| maxNumber:\t" + maxNumber + " maxIndex:\t" + maxIndex);
    }

    return maxIndex;
  }
}