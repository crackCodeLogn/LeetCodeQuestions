package leetcode.practise;

public class Q3884_E_FirstMatchingCharacterFromBothEnds {

  public int firstMatchingIndex(String s) { // 1ms, beats 82.46%
    for (int i = 0; i < s.length(); i++) if (s.charAt(i) == s.charAt(s.length() - i - 1)) return i;
    return -1;
  }

  public static void main(String[] args) {
    Q3884_E_FirstMatchingCharacterFromBothEnds q3884EFirstMatchingCharacterFromBothEnds =
        new Q3884_E_FirstMatchingCharacterFromBothEnds();
    System.out.println(q3884EFirstMatchingCharacterFromBothEnds.firstMatchingIndex("abcacbd"));
    System.out.println(q3884EFirstMatchingCharacterFromBothEnds.firstMatchingIndex("abc"));
    System.out.println(q3884EFirstMatchingCharacterFromBothEnds.firstMatchingIndex("abcdab"));
  }
}
