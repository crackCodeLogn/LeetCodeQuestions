package leetcode.practise;

public class Q2256_M_MinimumAverageDifference {

  public int minimumAverageDifference(int[] nums) { // 7ms, beats 20.19%
    long sum = 0, running = 0, n = nums.length, val = Long.MAX_VALUE;
    int res = -1;
    for (int i = 0; i < nums.length; i++) sum += nums[i];

    for (int i = 0; i < nums.length; i++) {
      running += nums[i];
      long diff = getAvgDiff(running, i + 1, sum, n);
      if (diff < val) {
        val = diff;
        res = i;
      }
    }
    return res;
  }

  private long getAvgDiff(long running, long run, long total, long n) {
    return Math.abs((running / run) - (n == run ? 0 : (total - running) / (n - run)));
  }

  public static void main(String[] args) {
    Q2256_M_MinimumAverageDifference q2256MMinimumAverageDifference =
        new Q2256_M_MinimumAverageDifference();
    System.out.println(
        q2256MMinimumAverageDifference.minimumAverageDifference(new int[] {2, 5, 3, 9, 5, 3}));
    System.out.println(q2256MMinimumAverageDifference.minimumAverageDifference(new int[] {0}));
  }
}
