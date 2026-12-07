package leetcode.practise;

import java.util.*;

public class Q2086_M_MinimumNumberOfFeedBucketsToFeedTheHamsters {

  public int minimumBuckets(String hamsters) { // 10ms, beats 18.26%
    if (hamsters.length() == 1) {
      return hamsters.charAt(0) == '.' ? 0 : -1;
    }

    List<int[]> data = new ArrayList<>(hamsters.length());
    for (int i = 0; i < hamsters.length(); i++) {
      if (hamsters.charAt(i) == 'H') {
        int[] vals = getVals(hamsters, i);
        if (vals == null) return -1;

        data.add(vals);
      }
    }
    if (data.isEmpty()) return 0; // no hamsters to feed

    int cnt = 0;
    int i = 0;
    for (; i < data.size() - 1; i++) {
      if (intersect(data.get(i), data.get(i + 1))) {
        i++; // move to h at i+2
      }
      cnt++;
    }
    if (i == data.size() - 1) { // last hamster left alone without getting paired up / picked
      cnt++;
    }
    return cnt;
  }

  private boolean intersect(Set<Integer> s1, Set<Integer> s2) {
    for (Integer v1 : s1) if (s2.contains(v1)) return true;
    return false;
  }

  private boolean intersect(int[] s1, int[] s2) {
    if (s1[0] != -1) {
      if (s1[0] == s2[0] || s1[0] == s2[1]) return true;
    }
    if (s1[1] != -1) {
      if (s1[1] == s2[0] || s1[1] == s2[1]) return true;
    }
    return false;
  }

  private int[] getVals(String hamsters, int i) {
    int[] vals = new int[2];
    Arrays.fill(vals, -1);

    if (i == 0) {
      if (hamsters.charAt(1) == '.') vals[0] = 1;
    } else if (i == hamsters.length() - 1) {
      if (hamsters.charAt(hamsters.length() - 2) == '.') vals[0] = hamsters.length() - 2;
    } else {
      if (hamsters.charAt(i - 1) == '.') vals[0] = i - 1;
      if (hamsters.charAt(i + 1) == '.') vals[1] = i + 1;
    }
    return vals[0] == -1 && vals[1] == -1 ? null : vals;
  }

  public static void main(String[] args) {
    Q2086_M_MinimumNumberOfFeedBucketsToFeedTheHamsters
        q2086MMinimumNumberOfFeedBucketsToFeedTheHamsters =
            new Q2086_M_MinimumNumberOfFeedBucketsToFeedTheHamsters();
    System.out.println(q2086MMinimumNumberOfFeedBucketsToFeedTheHamsters.minimumBuckets("...."));
    System.out.println(q2086MMinimumNumberOfFeedBucketsToFeedTheHamsters.minimumBuckets("H..H"));
    System.out.println(q2086MMinimumNumberOfFeedBucketsToFeedTheHamsters.minimumBuckets(".H.H."));
    System.out.println(q2086MMinimumNumberOfFeedBucketsToFeedTheHamsters.minimumBuckets(".HHH."));
  }
}
