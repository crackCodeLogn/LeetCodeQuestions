package leetcode.practise;

import java.util.*;

public class Q2295_M_ReplaceElementsInAnArray {

  public int[] arrayChange(int[] nums, int[][] operations) { // 95ms, beats 5.34%
    Map<Integer, List<Integer>> valIndicesMap = new HashMap<>();
    for (int i = 0; i < nums.length; i++) valIndicesMap.put(nums[i], List.of(i));

    for (int[] ops : operations) {
      int oldKey = ops[0], newKey = ops[1];
      valIndicesMap
          .compute(newKey, (k, v) -> v == null ? new ArrayList<>() : v)
          .addAll(valIndicesMap.get(oldKey));
      valIndicesMap.remove(oldKey);
    }

    int[] result = new int[nums.length];
    for (Map.Entry<Integer, List<Integer>> integerListEntry : valIndicesMap.entrySet())
      for (int i = 0; i < integerListEntry.getValue().size(); i++)
        result[integerListEntry.getValue().get(i)] = integerListEntry.getKey();
    return result;
  }

  public static void main(String[] args) {
    Q2295_M_ReplaceElementsInAnArray q2295MReplaceElementsInAnArray =
        new Q2295_M_ReplaceElementsInAnArray();
    System.out.println(
        Arrays.toString(
            q2295MReplaceElementsInAnArray.arrayChange(
                new int[] {1, 2, 4, 6},
                new int[][] {
                  {1, 3},
                  {4, 7},
                  {6, 1},
                })));
    System.out.println(
        Arrays.toString(
            q2295MReplaceElementsInAnArray.arrayChange(
                new int[] {1, 2},
                new int[][] {
                  {1, 3},
                  {2, 1},
                  {3, 2},
                })));
  }
}
