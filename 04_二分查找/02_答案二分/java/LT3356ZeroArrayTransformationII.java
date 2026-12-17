package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.math.BigInteger;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3356 · 零数组变换 II / Zero Array Transformation II · Medium
 * 配套笔记  ../LT_3356_二分查找_零数组变换_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,0,2],[[0,2,1],[0,2,1],[1,1,3]]] → 2
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #652
 * https://leetcode.cn/problems/zero-array-transformation-ii/
 * 差分数组 + 二分查找、逐项迭代、0-1 背包
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3356.Zero%20Array%20Transformation%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3356.%20Zero%20Array%20Transformation%20II
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/441/c/README.md
 */
public class LT3356ZeroArrayTransformationII {
    public int minZeroArray(int[] nums, int[][] queries) {
        return new Method1.Solution().minZeroArray(nums, queries);
    }

    public int minZeroArrayV2(int[] nums, int[][] queries) {
        return new Method2.Solution().minZeroArray(nums, queries);
    }

    /**
     * 解法 1 · 差分数组 + 二分查找
     * 与 I 不同，询问带权且必须取前缀中最短的一段。前缀越长越容易归零，存在单调性。 对长度 $k$ 做可行性判定时，仍用差分数组写入前 $k$ 个 $[l,r,val]$，再检查覆盖是否处处足够。 二分最小可行 $k$；若 $m$ 个仍不够则返回 $-1$。 我们注意到，查询的个数越多，越容易使得数组变成零数组，这存在单调性。因此，我们可以二分枚举查询的个数，判断在前 k 个查询下，是否可以将数组变成零数组。 我们定义二分查找的左边界 $l$ 和右边界 $r$，初始时 $l = 0$, $r = m + 1$，其中 $m$ 是查询的个数。我们定义一个函数 $check(k)$，表示在前 $k$ 个查询下，是否可以将数组变成零数组。我们可以使用差分数组来维护每个元素的值。 定义一个长度为 $n + 1$ 的数组 $d$，初始值全部为 $0$。
     * 时间复杂度 O((n + m) log m)，空间复杂度 O(n)。其中 n 和 m 分别为数组 nums 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3356.Zero%20Array%20Transformation%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int[] nums;
            private int[][] queries;

            public int minZeroArray(int[] nums, int[][] queries) {
                // 与 I 不同，询问带权且必须取前缀中最短的一段。前缀越长越容易归零，存在单调性。 对长度 k 做可行性判定时，仍用差分数组写入前 k 个 [l,r,val]，再检查覆盖是否处处足够。 二分最小可行 k；若 m 个仍不够则返回 -1。
                this.nums = nums;
                this.queries = queries;
                n = nums.length;
                int m = queries.length;
                int l = 0, r = m + 1;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (check(mid)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l > m ? -1 : l;
            }

            private boolean check(int k) {
                int[] d = new int[n + 1];
                for (int i = 0; i < k; ++i) {
                    int l = queries[i][0], r = queries[i][1], val = queries[i][2];
                    d[l] += val;
                    d[r + 1] -= val;
                }
                for (int i = 0, s = 0; i < n; ++i) {
                    // 4. 样例 1 中，观察本行执行后 s 的变化（节选）  2 → 2 → 2 → 1。
                    s += d[i];
                    if (nums[i] > s) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3356.%20Zero%20Array%20Transformation%20II
     */
    public static class Method2 {
        public static class Solution {
          public int minZeroArray(int[] nums, int[][] queries) {
            int[] line = new int[nums.length + 1];
            int decrement = 0;
            int k = 0;

            for (int i = 0; i < nums.length; ++i) {
              while (decrement + line[i] < nums[i]) {
                if (k == queries.length)
                  return -1;
                final int l = queries[k][0];
                final int r = queries[k][1];
                final int val = queries[k][2];
                ++k;
                // 边界自测  令 r 恰好等于 i，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (r < i)
                  continue;
                line[Math.max(l, i)] += val;
                line[r + 1] -= val;
              }
              decrement += line[i];
            }

            return k;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3356, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3356,\"name\":\"minZeroArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,0,2],[[0,2,1],[0,2,1],[1,1,3]]],\"expected\":2},{\"inputs\":[[4,3,2,1],[[1,3,2],[0,2,1]]],\"expected\":-1}]}";
}
