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
 * LeetCode 3208 · 交替组 II / Alternating Groups II · Medium
 * 配套笔记  ../LT_3208_滑动窗口_交替组_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,0,1,0],3] → 3
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1013
 * https://leetcode.cn/problems/alternating-groups-ii/
 * 一次遍历、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3208.Alternating%20Groups%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3208.%20Alternating%20Groups%20II
 */
public class LT3208AlternatingGroupsII {
    public int numberOfAlternatingGroups(int[] colors, int k) {
        return new Method1.Solution().numberOfAlternatingGroups(colors, k);
    }

    public int numberOfAlternatingGroupsV2(int[] colors, int k) {
        return new Method2.Solution().numberOfAlternatingGroups(colors, k);
    }

    /**
     * 解法 1 · 一次遍历
     * 组长度变为给定的 $k$，且 $n≤ 10^5$。若对每个起点再扫 $k$ 格，则时间达 $O(nk)$，无法接受。 与长度为 $3$ 时相同，交替性是一段连续性质：把环展开为 $2n$，维护当前交替段长度 $cnt$，在 $i≥ n$ 且 $cnt≥ k$ 时计数。每个右端点 $O(1)$ 判定，总时间线性。 我们可以将环展开成一个长度为 $2n$ 的数组，然后从左到右遍历这个数组，用一个变量 $cnt$ 记录当前交替组的长度，如果遇到了相同的颜色，就将 $cnt$ 重置为 $1$，否则将 $cnt$ 加一。如果 $cnt ≥ k$，并且当前位置 $i$ 大于等于 $n$，那么就找到了一个交替组，答案加一。 遍历结束后，返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 colors 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3208.Alternating%20Groups%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfAlternatingGroups(int[] colors, int k) {
                // 组长度变为给定的 k，且 n\le 10^5。若对每个起点再扫 k 格，则时间达 O(nk)，无法接受。 与长度为 3 时相同，交替性是一段连续性质：把环展开为 2n，维护当前交替段长度 cnt，在 i\ge n 且 cnt\ge k 时计数。每个右端点 O(1) 判定，总时间线性。
                int n = colors.length;
                int ans = 0, cnt = 0;
                for (int i = 0; i < n << 1; ++i) {
                    if (i > 0 && colors[i % n] == colors[(i - 1) % n]) {
                        cnt = 1;
                    } else {
                        ++cnt;
                    }
                    ans += i >= n && cnt >= k ? 1 : 0;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3208.%20Alternating%20Groups%20II
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfAlternatingGroups(int[] colors, int k) {
            final int n = colors.length;
            int ans = 0;
            int alternating = 1;

            for (int i = 0; i < n + k - 2; ++i) {
              alternating = colors[i % n] == colors[(i - 1 + n) % n] ? 1 : alternating + 1;
              // 边界自测  令 alternating 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
              if (alternating >= k)
                ++ans;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3208, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3208,\"name\":\"numberOfAlternatingGroups\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,0,1,0],3],\"expected\":3},{\"inputs\":[[0,1,0,0,1,0,1],6],\"expected\":2},{\"inputs\":[[1,1,0,1],4],\"expected\":0}]}";
}
