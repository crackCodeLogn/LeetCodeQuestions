package leetcode.practise;

import java.util.Stack;

public class Q3561_M_ResultingStringAfterAdjacentRemovals {
  public String resultingString(String s) { // 296ms, beats 32.11%
    StringBuilder result = new StringBuilder();
    Stack<Character> stack = new Stack<>();
    for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      if (!stack.isEmpty() && isAdjacent(stack.peek(), ch)) stack.pop();
      else stack.push(ch);
    }
    while (!stack.isEmpty()) result.append(stack.pop());
    return result.reverse().toString();
  }

  private boolean isAdjacent(char c1, char c2) {
    return c1 + 1 == c2 || c2 + 1 == c1 || (c1 == 'a' && c2 == 'z') || (c1 == 'z' && c2 == 'a');
  }

  public static void main(String[] args) {
    Q3561_M_ResultingStringAfterAdjacentRemovals q3561MResultingStringAfterAdjacentRemovals =
        new Q3561_M_ResultingStringAfterAdjacentRemovals();
    System.out.println(q3561MResultingStringAfterAdjacentRemovals.resultingString("abc"));
    System.out.println(q3561MResultingStringAfterAdjacentRemovals.resultingString("adcb"));
    System.out.println(q3561MResultingStringAfterAdjacentRemovals.resultingString("zadb"));
  }
}
