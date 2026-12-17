package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3531 · 统计被覆盖的建筑 / Count Covered Buildings · Medium
 * 配套笔记  ../LT_3531_数组与哈希_统计被覆盖的建筑.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[1,2],[2,2],[3,2],[2,1],[2,3]]] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1293
 * https://leetcode.cn/problems/count-covered-buildings/
 * 哈希表 + 排序、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3531.Count%20Covered%20Buildings/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3531.%20Count%20Covered%20Buildings
 */
public class LT3531CountCoveredBuildings {
    public int countCoveredBuildings(int n, int[][] buildings) {
        return new Method1.Solution().countCoveredBuildings(n, buildings);
    }

    public int countCoveredBuildingsV2(int n, int[][] buildings) {
        return new Method2.Solution().countCoveredBuildings(n, buildings);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 覆盖条件是同一行左右、同一列上下都有建筑。若对每个点扫描整行整列，在点数较大时偏慢。 按横坐标、纵坐标分组并排序，则 $(x,y)$ 被覆盖当且仅当 $y$ 严格夹在该列最值之间且 $x$ 严格夹在该行最值之间。一次分组加线性检查即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是建筑物的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3531.Count%20Covered%20Buildings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countCoveredBuildings(int n, int[][] buildings) {
                Map<Integer, List<Integer>> g1 = new HashMap<>();
                Map<Integer, List<Integer>> g2 = new HashMap<>();

                for (int[] building : buildings) {
                    int x = building[0], y = building[1];
                    // 只有第一次遇到键 x 才创建并写入 g1，后续操作都复用同一份值。
                    g1.computeIfAbsent(x, k -> new ArrayList<>()).add(y);
                    g2.computeIfAbsent(y, k -> new ArrayList<>()).add(x);
                }

                for (var e : g1.entrySet()) {
                    Collections.sort(e.getValue());
                }
                for (var e : g2.entrySet()) {
                    Collections.sort(e.getValue());
                }

                int ans = 0;

                for (int[] building : buildings) {
                    int x = building[0], y = building[1];
                    List<Integer> l1 = g1.get(x);
                    List<Integer> l2 = g2.get(y);

                    if (l2.get(0) < x && x < l2.get(l2.size() - 1) && l1.get(0) < y
                        && y < l1.get(l1.size() - 1)) {
                        ans++;
                    }
                }

                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(／buildings／)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3531.%20Count%20Covered%20Buildings
     */
    public static class Method2 {
        public static class Solution {
          public int countCoveredBuildings(int n, int[][] buildings) {
            int ans = 0;
            int[] northernmost = new int[n + 1];
            int[] southernmost = new int[n + 1];
            int[] westernmost = new int[n + 1];
            int[] easternmost = new int[n + 1];
            Arrays.fill(northernmost, Integer.MAX_VALUE);
            Arrays.fill(southernmost, 0);
            Arrays.fill(westernmost, Integer.MAX_VALUE);
            Arrays.fill(easternmost, 0);

            for (int[] building : buildings) {
              final int x = building[0];
              final int y = building[1];
              northernmost[x] = Math.min(northernmost[x], y);
              southernmost[x] = Math.max(southernmost[x], y);
              westernmost[y] = Math.min(westernmost[y], x);
              easternmost[y] = Math.max(easternmost[y], x);
            }

            for (int[] building : buildings) {
              final int x = building[0];
              final int y = building[1];
              if (northernmost[x] < y && y < southernmost[x] //
                  && westernmost[y] < x && x < easternmost[y])
                ++ans;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3531, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3531,\"name\":\"countCoveredBuildings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[1,2],[2,2],[3,2],[2,1],[2,3]]],\"expected\":1},{\"inputs\":[3,[[1,1],[1,2],[2,1],[2,2]]],\"expected\":0},{\"inputs\":[5,[[1,3],[3,2],[3,3],[3,5],[5,3]]],\"expected\":1}]}";
}
