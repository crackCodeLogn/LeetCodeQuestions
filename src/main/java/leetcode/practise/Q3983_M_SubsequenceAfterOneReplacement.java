package leetcode.practise;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class Q3983_M_SubsequenceAfterOneReplacement {
  public boolean canMakeSubsequence(String s, String t) { // 17ms, beats 61.76% - gemini augmented
    int n = s.length(), m = t.length();
    if (n > m) return false;

    int[] prefLen = new int[m];
    int i = 0;
    for (int j = 0; j < m; j++) {
      if (i < n && s.charAt(i) == t.charAt(j)) i++;
      prefLen[j] = i;
    }
    if (prefLen[m - 1] == n) return true; // already a subsequence (0 replacements)

    // suffLen[j]: max suffix of s matched in t[j..m-1]
    int[] suffLen = new int[m];
    int k = n - 1;
    for (int j = m - 1; j >= 0; j--) {
      if (k >= 0 && s.charAt(k) == t.charAt(j)) k--;
      suffLen[j] = (n - 1) - k;
    }

    for (int j = 0; j < m; j++) {
      int left = (j > 0) ? prefLen[j - 1] : 0;
      int right = (j + 1 < m) ? suffLen[j + 1] : 0;
      if (left + right >= n - 1) return true;
    }
    return false;
  }

  public boolean canMakeSubsequenceNOTWORKING(String s, String t) {
    if (s.length() > t.length()) return false;

    Map<Character, TreeSet<Integer>> charIndices = new HashMap<>();
    for (int j = 0; j < t.length(); j++)
      charIndices.compute(t.charAt(j), (k, v) -> v == null ? new TreeSet<>() : v).add(j);

    int[] prefix = new int[s.length()], suffix = new int[s.length() + 1];
    Arrays.fill(prefix, Integer.MAX_VALUE);
    Arrays.fill(suffix, Integer.MAX_VALUE);
    for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      if (!charIndices.containsKey(ch)) break;
      if (i == 0) {
        prefix[i] = charIndices.get(ch).first();
      } else {
        int base = prefix[i - 1];
        Integer val = charIndices.get(ch).ceiling(base + 1);
        if (val == null) break;
        prefix[i] = val;
      }
    }
    for (int i = s.length() - 1; i >= 0; i--) {
      char ch = s.charAt(i);
      if (!charIndices.containsKey(ch)) break;
      if (i == s.length() - 1) {
        suffix[i] = charIndices.get(ch).last();
      } else {
        int base = suffix[i + 1];
        Integer val = charIndices.get(ch).floor(base - 1);
        if (val == null) break;
        suffix[i] = val;
      }
    }

    System.out.println(Arrays.toString(prefix));
    System.out.println(Arrays.toString(suffix));

    for (int i = 0; i < prefix.length; i++) {
      int p = prefix[i];
      int su = suffix[i + 1];
      if (p != Integer.MAX_VALUE && su != Integer.MAX_VALUE && su - p > 1) return true;
    }

    return false;
  }

  public static void main(String[] args) {
    Q3983_M_SubsequenceAfterOneReplacement q3983MSubsequenceAfterOneReplacement =
        new Q3983_M_SubsequenceAfterOneReplacement();
    System.out.println(q3983MSubsequenceAfterOneReplacement.canMakeSubsequence("az", "bzy"));
    System.out.println(q3983MSubsequenceAfterOneReplacement.canMakeSubsequence("cat", "chat"));
    System.out.println(q3983MSubsequenceAfterOneReplacement.canMakeSubsequence("plane", "apple"));
  }
}
