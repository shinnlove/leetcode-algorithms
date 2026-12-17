package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3413 · 收集连续 K 个袋子可以获得的最多硬币数量 / Maximum Coins From K Consecutive Bags · Medium
 * 配套笔记  ../LT_3413_滑动窗口_收集连续_K_个袋子可以获得的最多硬币数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[[8,10,1],[1,3,2],[5,6,4]],4] → 10
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #958
 * https://leetcode.cn/problems/maximum-coins-from-k-consecutive-bags/
 * 排序
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3413.%20Maximum%20Coins%20From%20K%20Consecutive%20Bags
 */
public class LT3413MaximumCoinsFromKConsecutiveBags {
    public long maximumCoins(int[][] coins, int k) {
        return new Method1.Solution().maximumCoins(coins, k);
    }

    /**
     * 解法 1 · 排序
     * 时间 O(sort)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3413.%20Maximum%20Coins%20From%20K%20Consecutive%20Bags
     */
    public static class Method1 {
        public static class Solution {
          public long maximumCoins(int[][] coins, int k) {
            int[][] negatedCoins = negateLeftRight(coins);
            return Math.max(slide(coins, k), slide(negatedCoins, k));
          }

          private int[][] negateLeftRight(int[][] coins) {
            int[][] res = new int[coins.length][3];
            for (int i = 0; i < coins.length; ++i) {
              final int l = coins[i][0];
              final int r = coins[i][1];
              final int c = coins[i][2];
              res[i][0] = -r;
              res[i][1] = -l;
              res[i][2] = c;
            }
            return res;
          }

          private long slide(int[][] coins, int k) {
            long res = 0;
            long windowSum = 0;
            int j = 0;

            Arrays.sort(coins, Comparator.comparingInt((int[] coin) -> coin[0]));

            for (int[] coin : coins) {
              final int li = coin[0];
              final int ri = coin[1];
              final int ci = coin[2];
              final int rightBoundary = li + k;

              // [lj, rj] is fully in [li..li + k).
              while (j + 1 < coins.length && coins[j + 1][0] < rightBoundary) {
                final int lj = coins[j][0];
                final int rj = coins[j][1];
                final int cj = coins[j][2];
                windowSum += (long) (rj - lj + 1) * cj;
                ++j;
              }

              // [lj, rj] may be partially in [l..l + k).
              long last = 0;
              if (j < coins.length && coins[j][0] < rightBoundary) {
                final int lj = coins[j][0];
                final int rj = coins[j][1];
                final int cj = coins[j][2];
                // 1. 样例 1 中，观察本行执行后 last 的变化（节选）  6 → 1 → 3 → 3。
                last = (long) (Math.min(rightBoundary - 1, rj) - lj + 1) * cj;
              }

              // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              res = Math.max(res, windowSum + last);
              windowSum -= (long) (ri - li + 1) * ci;
            }

            return res;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3413, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3413,\"name\":\"maximumCoins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[8,10,1],[1,3,2],[5,6,4]],4],\"expected\":10},{\"inputs\":[[[1,10,3]],2],\"expected\":6},{\"inputs\":[[[10,10,6],[17,18,7],[24,28,4],[4,7,5],[34,35,4],[29,29,5],[22,23,3],[11,12,8]],17],\"expected\":56},{\"inputs\":[[[5,5,2],[4,4,7],[10,12,1],[16,18,8]],3],\"expected\":24},{\"inputs\":[[[19,23,3],[27,28,8],[3,6,3],[31,31,5],[15,16,5],[10,14,3]],14],\"expected\":41},{\"inputs\":[[[3,5,1],[11,15,3],[8,10,1]],18],\"expected\":21},{\"inputs\":[[[4,4,5]],8],\"expected\":5},{\"inputs\":[[[3,4,8],[1,1,5],[6,9,3]],8],\"expected\":30},{\"inputs\":[[[12,12,1],[16,18,7],[42,43,7],[28,28,8],[7,9,2],[3,3,7],[33,37,3],[21,25,3]],6],\"expected\":24},{\"inputs\":[[[9,11,2],[6,6,1],[1,5,4]],1],\"expected\":4},{\"inputs\":[[[2,6,5]],4],\"expected\":20},{\"inputs\":[[[41,41,5],[25,26,6],[28,31,7],[16,20,4],[11,12,3],[4,7,6],[38,40,8],[36,37,3]],6],\"expected\":35},{\"inputs\":[[[4,6,7],[11,12,6],[17,17,3]],5],\"expected\":21},{\"inputs\":[[[25,26,5],[4,7,8],[20,20,2],[23,23,5],[14,18,7],[9,10,7]],6],\"expected\":39},{\"inputs\":[[[13,13,5],[29,32,8],[4,6,5],[16,19,1],[22,24,7],[11,12,1]],2],\"expected\":16},{\"inputs\":[[[18,18,1],[14,15,3],[21,22,5],[3,5,8],[23,23,7],[10,12,1]],13],\"expected\":33},{\"inputs\":[[[14,16,5],[29,33,5],[18,19,4],[3,6,8],[24,28,1],[11,11,2]],3],\"expected\":24},{\"inputs\":[[[6,6,5],[2,5,2]],8],\"expected\":13},{\"inputs\":[[[3,5,1]],8],\"expected\":3},{\"inputs\":[[[17,17,6],[21,21,2],[13,16,8],[26,30,7],[9,10,7],[3,6,4],[19,19,7]],7],\"expected\":45},{\"inputs\":[[[4,7,4],[28,28,5],[30,33,2],[18,18,7],[11,13,4],[2,2,3],[22,25,3]],18],\"expected\":38},{\"inputs\":[[[3,6,4],[18,18,6],[23,25,7],[9,9,2],[16,16,4],[14,15,8],[32,34,4],[28,28,6]],16],\"expected\":53},{\"inputs\":[[[4,6,5],[30,30,3],[8,12,7],[18,21,8],[15,16,1],[23,26,6],[2,2,4]],16],\"expected\":75},{\"inputs\":[[[3,4,1],[14,16,6],[9,9,5],[10,11,4]],2],\"expected\":12},{\"inputs\":[[[3,3,4]],5],\"expected\":4},{\"inputs\":[[[27,31,5],[14,16,2],[9,10,1],[22,24,2],[5,8,1],[1,2,6],[36,39,1],[19,20,6]],7],\"expected\":25},{\"inputs\":[[[19,23,4],[10,12,2],[14,18,2],[1,5,4]],18],\"expected\":36},{\"inputs\":[[[25,29,4],[6,8,2],[30,31,8],[13,16,5],[1,2,2],[36,36,8],[20,22,1]],10],\"expected\":37},{\"inputs\":[[[2,5,4]],9],\"expected\":16},{\"inputs\":[[[14,16,7],[6,9,8],[4,5,2]],14],\"expected\":57},{\"inputs\":[[[22,24,1],[33,33,8],[18,20,7],[10,11,2],[1,5,7],[13,17,7],[35,39,7],[25,29,6]],1],\"expected\":8},{\"inputs\":[[[1,2,4]],15],\"expected\":8},{\"inputs\":[[[9,11,6],[19,23,8],[4,8,8],[14,15,7],[26,27,4]],1],\"expected\":8},{\"inputs\":[[[5,6,8],[11,14,3],[3,4,6]],3],\"expected\":22},{\"inputs\":[[[5,8,4],[1,2,1]],11],\"expected\":18},{\"inputs\":[[[9,13,6],[3,6,2]],15],\"expected\":38},{\"inputs\":[[[18,21,7],[26,30,6],[5,7,5],[11,15,8],[10,10,1],[4,4,4]],10],\"expected\":61},{\"inputs\":[[[13,16,4],[21,25,2],[8,11,8],[3,5,4]],1],\"expected\":8},{\"inputs\":[[[11,14,2],[2,6,2]],11],\"expected\":14},{\"inputs\":[[[21,23,4],[24,26,5],[19,20,8],[3,6,2],[10,11,5],[16,16,6]],17],\"expected\":59},{\"inputs\":[[[12,12,5],[8,10,3],[4,6,6]],18],\"expected\":32},{\"inputs\":[[[3,5,6],[6,6,2]],3],\"expected\":18},{\"inputs\":[[[1,1,2],[5,9,5]],14],\"expected\":27},{\"inputs\":[[[5,8,1],[26,30,7],[13,17,1],[20,24,3],[19,19,5],[1,4,2]],12],\"expected\":55},{\"inputs\":[[[29,31,6],[2,3,5],[33,34,8],[7,11,3],[13,16,3],[21,23,8],[24,25,5]],1],\"expected\":8},{\"inputs\":[[[3,7,6],[9,9,7],[26,30,7],[20,24,7],[12,16,6]],12],\"expected\":70},{\"inputs\":[[[2,5,4]],17],\"expected\":16},{\"inputs\":[[[25,28,2],[3,4,1],[11,13,2],[8,10,7],[18,20,6]],14],\"expected\":45},{\"inputs\":[[[3,7,4],[11,11,3],[12,15,5],[20,20,4]],13],\"expected\":43},{\"inputs\":[[[25,28,4],[33,33,2],[3,3,8],[11,13,8],[8,9,8],[35,39,7],[17,21,3]],2],\"expected\":16},{\"inputs\":[[[4,6,7],[11,14,3]],8],\"expected\":24},{\"inputs\":[[[6,8,7],[27,27,5],[31,35,2],[9,13,3],[22,23,2],[18,18,6],[1,1,7]],6],\"expected\":30},{\"inputs\":[[[4,7,4]],10],\"expected\":16},{\"inputs\":[[[4,7,1]],18],\"expected\":4},{\"inputs\":[[[2,2,4],[7,10,5]],17],\"expected\":24},{\"inputs\":[[[10,12,8],[31,34,1],[1,5,4],[26,30,4],[21,25,6],[14,15,4],[16,19,3]],11],\"expected\":51},{\"inputs\":[[[9,11,8],[6,6,3],[2,2,7],[16,17,2],[20,20,5]],16],\"expected\":38},{\"inputs\":[[[9,13,5],[4,4,3]],17],\"expected\":28},{\"inputs\":[[[8,10,2],[15,17,7],[11,14,6],[5,7,6],[1,4,5]],9],\"expected\":49},{\"inputs\":[[[12,16,7],[40,42,4],[25,28,3],[33,36,2],[24,24,4],[4,8,7],[1,2,7],[17,19,6]],4],\"expected\":28},{\"inputs\":[[[2,3,1],[5,8,3],[13,13,7],[14,17,3],[39,43,7],[32,34,8],[24,28,8],[18,22,3]],4],\"expected\":32},{\"inputs\":[[[22,25,7],[13,17,2],[18,20,6],[6,8,1],[30,31,7],[3,5,3]],18],\"expected\":68},{\"inputs\":[[[2,5,7],[13,14,2],[18,18,3],[10,12,7]],8],\"expected\":28},{\"inputs\":[[[20,22,7],[12,16,4],[17,19,6],[3,7,2]],3],\"expected\":21},{\"inputs\":[[[8,10,3],[2,6,2],[15,15,6]],15],\"expected\":25},{\"inputs\":[[[16,17,4],[2,6,5],[11,14,8]],12],\"expected\":52},{\"inputs\":[[[16,19,3],[10,11,2],[6,6,6],[1,3,2],[21,22,1]],14],\"expected\":22},{\"inputs\":[[[4,8,3],[3,3,7]],3],\"expected\":13},{\"inputs\":[[[29,30,1],[14,18,5],[1,2,6],[7,9,2],[20,24,7],[3,3,1]],11],\"expected\":60},{\"inputs\":[[[7,7,4],[1,4,3]],18],\"expected\":16},{\"inputs\":[[[11,11,7],[15,18,6],[4,6,7],[12,14,5]],17],\"expected\":67},{\"inputs\":[[[6,8,7],[4,4,3]],10],\"expected\":24},{\"inputs\":[[[3,4,2]],12],\"expected\":4},{\"inputs\":[[[20,21,1],[32,35,6],[39,41,3],[5,9,1],[2,4,2],[14,15,3],[24,27,6]],16],\"expected\":51},{\"inputs\":[[[18,20,8],[3,3,6],[5,9,5],[23,24,5],[13,16,4]],15],\"expected\":60},{\"inputs\":[[[3,4,4],[17,21,5],[13,15,1],[25,26,8],[24,24,8],[7,9,2]],8],\"expected\":39},{\"inputs\":[[[4,7,4],[17,18,1],[9,13,2],[21,21,3]],16],\"expected\":28},{\"inputs\":[[[2,3,5],[7,9,5],[10,11,1]],7],\"expected\":20},{\"inputs\":[[[3,4,7],[7,8,2]],7],\"expected\":18},{\"inputs\":[[[24,27,5],[15,16,7],[5,6,4],[17,21,7],[10,10,6],[2,2,7]],12],\"expected\":64},{\"inputs\":[[[2,3,7],[7,9,3]],3],\"expected\":14},{\"inputs\":[[[2,5,6]],17],\"expected\":24},{\"inputs\":[[[17,18,3],[7,10,5],[32,33,6],[2,2,4],[28,28,7],[20,23,1],[12,14,7]],14],\"expected\":48},{\"inputs\":[[[12,16,7],[20,24,4],[4,8,4]],3],\"expected\":21},{\"inputs\":[[[10,10,7],[32,33,8],[12,12,2],[38,42,4],[4,7,6],[29,29,3],[24,26,5],[17,19,8]],2],\"expected\":16},{\"inputs\":[[[25,26,5],[19,23,3],[3,7,7],[11,15,4]],17],\"expected\":58},{\"inputs\":[[[3,4,2],[7,10,3],[13,13,8],[1,2,4],[15,15,7]],14],\"expected\":35},{\"inputs\":[[[3,3,3],[1,1,6],[7,11,5]],4],\"expected\":20},{\"inputs\":[[[2,2,2],[11,11,2],[4,6,7]],16],\"expected\":25},{\"inputs\":[[[20,20,3],[25,26,7],[4,8,3],[11,14,5],[17,17,6],[31,31,8]],17],\"expected\":44},{\"inputs\":[[[6,9,5],[1,4,7]],15],\"expected\":48},{\"inputs\":[[[3,5,4],[7,8,3]],1],\"expected\":4},{\"inputs\":[[[22,23,2],[35,35,1],[33,33,1],[4,8,4],[9,11,6],[15,19,6],[28,28,3]],15],\"expected\":64},{\"inputs\":[[[3,6,5]],5],\"expected\":20},{\"inputs\":[[[2,5,3],[8,10,2]],4],\"expected\":12},{\"inputs\":[[[3,6,2]],5],\"expected\":8},{\"inputs\":[[[1,5,2],[6,7,4],[23,25,8],[12,15,7],[19,20,3]],10],\"expected\":36},{\"inputs\":[[[4,6,4],[8,8,7]],4],\"expected\":15},{\"inputs\":[[[26,29,8],[4,5,2],[10,12,6],[22,24,5],[33,34,7],[38,39,5],[17,21,5]],14],\"expected\":72},{\"inputs\":[[[2,4,3],[5,9,5],[12,16,1]],18],\"expected\":39},{\"inputs\":[[[12,16,1],[20,24,1],[4,8,1],[28,29,1]],17],\"expected\":11},{\"inputs\":[[[8,8,1],[32,33,3],[19,23,2],[12,16,8],[25,27,5],[6,7,5],[35,38,5],[2,5,3]],16],\"expected\":65},{\"inputs\":[[[1,1000000000,1000]],1000000000],\"expected\":1000000000000}]}";
}
