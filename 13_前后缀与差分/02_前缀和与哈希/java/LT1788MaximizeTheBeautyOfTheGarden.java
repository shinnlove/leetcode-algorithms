package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;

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
 * LeetCode 1788 · 最大化花园的美观度 / Maximize the Beauty of the Garden · Hard
 * 配套笔记  ../LT_1788_前后缀与差分_最大化花园的美观度.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1,2]] → 8
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1960
 * https://leetcode.cn/problems/maximize-the-beauty-of-the-garden/
 * 哈希表 + 前缀和、哈希计数、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1788.Maximize%20the%20Beauty%20of%20the%20Garden/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1788.%20Maximize%20the%20Beauty%20of%20the%20Garden
 */
public class LT1788MaximizeTheBeautyOfTheGarden {
    public int maximumBeauty(int[] flowers) {
        return new Method1.Solution().maximumBeauty(flowers);
    }

    public int maximumBeautyV2(int[] flowers) {
        return new Method2.Solution().maximumBeauty(flowers);
    }

    /**
     * 解法 1 · 哈希表 + 前缀和
     * 有效花园两端花色相同，中间可删负值花。枚举左右同色端点，中间正数应全部保留。 哈希表记下每种美观度首次出现的位置，前缀和只累加正数。再次遇到 $v$ 时，用「两端各计一次 $v$、中间取正前缀和」更新答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为花朵的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1788.Maximize%20the%20Beauty%20of%20the%20Garden/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumBeauty(int[] flowers) {
                int n = flowers.length;
                int[] s = new int[n + 1];
                Map<Integer, Integer> d = new HashMap<>();
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MIN_VALUE;
                for (int i = 0; i < n; ++i) {
                    int v = flowers[i];
                    if (d.containsKey(v)) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, s[i] - s[d.get(v) + 1] + v * 2);
                    } else {
                        // 3. 样例 1 中，观察本行执行后 d 的变化（节选）  {1:0} → {1:0,2:1} → {1:0,2:1,3:2}。
                        d.put(v, i);
                    }
                    s[i + 1] = s[i] + Math.max(v, 0);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1788.%20Maximize%20the%20Beauty%20of%20the%20Garden
     */
    public static class Method2 {
        public static class Solution {
          public int maximumBeauty(int[] flowers) {
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MIN_VALUE;
            int prefix = 0;
            Map<Integer, Integer> flowerToPrefix = new HashMap<>();

            for (final int flower : flowers) {
              if (flowerToPrefix.containsKey(flower))
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, prefix - flowerToPrefix.get(flower) + flower * 2);
              prefix += Math.max(0, flower);
              flowerToPrefix.putIfAbsent(flower, prefix);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1788, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1788,\"name\":\"maximumBeauty\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1,2]],\"expected\":8},{\"inputs\":[[100,1,1,-3,1]],\"expected\":3},{\"inputs\":[[-1,-2,0,-1]],\"expected\":-2}]}";
}
