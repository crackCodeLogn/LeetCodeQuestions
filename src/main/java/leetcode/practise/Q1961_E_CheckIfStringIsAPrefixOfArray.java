package leetcode.practise;

/**
 * @author Vivek
 * @since 2026-12-18
 */
public class Q1961_E_CheckIfStringIsAPrefixOfArray {
  public boolean isPrefixString(String s, String[] words) { // 1ms, beats 99.27%
    StringBuilder sb = new StringBuilder();
    for (String w : words) {
      sb.append(w);
      if (s.contentEquals(sb)) return true;
    }
    return false;
  }

  public static void main(String[] args) {
    Q1961_E_CheckIfStringIsAPrefixOfArray q1961ECheckIfStringIsAPrefixOfArray =
        new Q1961_E_CheckIfStringIsAPrefixOfArray();

    System.out.println(
        q1961ECheckIfStringIsAPrefixOfArray.isPrefixString(
            "ileetcode", new String[] {"i", "love", "leetcode", "apples"}));
    System.out.println(
        q1961ECheckIfStringIsAPrefixOfArray.isPrefixString(
            "iloveleetcode", new String[] {"i", "love", "leetcode", "apples"}));
    System.out.println(
        q1961ECheckIfStringIsAPrefixOfArray.isPrefixString(
            "iloveleetcode", new String[] {"apples", "i", "love", "leetcode"}));
  }
}
