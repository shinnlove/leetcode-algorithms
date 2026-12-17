package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 11 · 盛最多水的容器 / Container With Most Water · Medium
 * 配套笔记  ../LT_0011_双指针_盛最多水的容器.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,8,6,2,5,4,8,3,7]] → 49
 * 自测  固定较短边时，向内移动较长边只能减小宽度，水高也不可能超过原来的短边。
 * 02_双指针 / 01_相向与同向指针 · 全局 #18
 * https://leetcode.cn/problems/container-with-most-water/
 * 双指针、枚举所有候选、按高度降序激活两端
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0011.Container%20With%20Most%20Water/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-water-container.md
 * 本版依据题面条件独立编写
 */
public class LT0011ContainerWithMostWater {
    public int maxArea(int[] height) {
        return new Method1.Solution().maxArea(height);
    }

    public int maxAreaV2(int[] heights) {
        return new Method2.Solution().maxArea(heights);
    }

    public int maxAreaV3(int[] height) {
        return new Method3.Solution().maxArea(height);
    }

    /**
     * 解法 1 · 双指针
     * 若枚举所有下标对 $(i, j)$，面积为 $min(height[i], height[j]) × (j - i)$，时间复杂度为 $O(n^2)$。 $n ≤ 10^5$，无法通过。 容器的高度由较短的那根线决定。从最宽的区间 $[0, n-1]$ 出发：若向内移动较高的一端，宽度减小，高度仍受较短边限制，面积不会变大。因此每次应当舍弃较短的那根，尝试碰到更高的边。用左右指针向中间收缩，每次移动较矮的一侧，每个下标至多访问一次。 我们使用两个指针 $l$ 和 $r$ 分别指向数组的左右两端，即 $l = 0$，而 $r = n - 1$，其中 $n$ 是数组的长度。 接下来，我们使用变量 $ans$ 记录容器的最大容量，初始化为 $0$。 然后，我们开始进行循环，每次循环中，我们计算当前容器的容量，即 $min(height[l], height[r]) × (r - l)$，并将其与 $ans$ 进行比较，将较大值赋给 $ans$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 height 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0011.Container%20With%20Most%20Water/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxArea(int[] height) {
                // 若枚举所有下标对 (i, j)，面积为 \min(height[i], height[j]) \times (j - i)，时间复杂度为 O(n^2)。 n \le 10^5，无法通过。 容器的高度由较短的那根线决定。从最宽的区间 [0, n-1] 出发：若向内移动较高的一端，宽度减小，高度仍受较短边限制，面积不会变大。因此每次应当舍弃较短的那根，尝试碰到更高的边。用左右指针向中间收缩，每次移动较矮的一侧，每个下标至多访问一次。
                int l = 0, r = height.length - 1;
                int ans = 0;
                while (l < r) {
                    // 1. 间距是下标差，不含额外的一格。可盛水高度只能取两端较低值。
                    int t = Math.min(height[l], height[r]) * (r - l);
                    ans = Math.max(ans, t);
                    // 2. 淘汰短边，因为固定它并将另一端内移只会缩小宽度，水高还受它限制。
                    if (height[l] < height[r]) {
                        ++l;
                    } else {
                        --r;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * We try every possible pair of lines and compute the area they form. For each pair `(i, j)`, the height of the container is the shorter of the two lines, and the width is the distance between them. By checking all pairs, we are guaranteed to find the maximum area.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-water-container.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxArea(int[] heights) {
                int res = 0;
                for (int i = 0; i < heights.length; i++) {
                    // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < heights.length; j++) {
                        res = Math.max(res, Math.min(heights[i], heights[j]) * (j - i));
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 按高度降序激活两端
     * 从高到低激活下标。当前高度是已激活端点的最低高度，只需比较最左、最右下标的距离。最优对的较矮端被激活时，其宽度已包含在这个区间内。
     * 时间 O(n log n)，辅助 O(n)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            public int maxArea(int[] height) {
                Integer[] order = new Integer[height.length];
                for (int i=0; i<order.length; ++i) order[i]=i;
                Arrays.sort(order, (a,b) -> Integer.compare(height[b],height[a]));
                int lo=order[0], hi=lo, best=0;
                for (int i : order) {
                    // hi 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
                    lo=Math.min(lo,i); hi=Math.max(hi,i);
                    best=Math.max(best,height[i]*(hi-lo));
                }
                return best;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(11, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":11,\"name\":\"maxArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,8,6,2,5,4,8,3,7]],\"expected\":49},{\"inputs\":[[1,1]],\"expected\":1},{\"inputs\":[[3,8,8,1]],\"expected\":8},{\"inputs\":[[7,8,7,1]],\"expected\":14},{\"inputs\":[[6,1,5,1]],\"expected\":10},{\"inputs\":[[1,8,6,7,1]],\"expected\":14},{\"inputs\":[[7,4,3,1,3,1]],\"expected\":12},{\"inputs\":[[6,6,5,5,7,5,1]],\"expected\":25},{\"inputs\":[[5,6,3,7,2,1]],\"expected\":15},{\"inputs\":[[1,1]],\"expected\":1},{\"inputs\":[[1,6,7,5,8,2,1]],\"expected\":18},{\"inputs\":[[6,2,6,6,7,7,5,3,2,1]],\"expected\":30},{\"inputs\":[[1,7,3,5,4,1,5,8,5,1]],\"expected\":42},{\"inputs\":[[2,5,5,7,3,6,6,1]],\"expected\":25},{\"inputs\":[[5,2,2,5,2,3,5,1]],\"expected\":30},{\"inputs\":[[1,3,7,8,3,1,3,1]],\"expected\":15},{\"inputs\":[[3,8,1]],\"expected\":3},{\"inputs\":[[1,2,1,5,2,4,1]],\"expected\":8},{\"inputs\":[[2,8,1,7,2,5,5,1]],\"expected\":25},{\"inputs\":[[5,7,3,5,1]],\"expected\":15},{\"inputs\":[[6,8,5,1,4,3,6,2,6,1]],\"expected\":48},{\"inputs\":[[1,8,7,4,1,3,1]],\"expected\":12},{\"inputs\":[[4,5,6,1,1]],\"expected\":8},{\"inputs\":[[6,7,2,3,4,4,4,7,7,1]],\"expected\":49},{\"inputs\":[[2,6,2,5,4,8,1]],\"expected\":24},{\"inputs\":[[8,2,8,5,1,2,8,1]],\"expected\":48},{\"inputs\":[[7,6,8,6,2,1]],\"expected\":18},{\"inputs\":[[7,3,5,6,5,1]],\"expected\":20},{\"inputs\":[[6,5,8,4,1]],\"expected\":12},{\"inputs\":[[3,8,1]],\"expected\":3},{\"inputs\":[[4,3,1,4,8,7,8,5,6,1]],\"expected\":32},{\"inputs\":[[3,3,1,2,8,5,1]],\"expected\":15},{\"inputs\":[[5,4,4,3,8,1]],\"expected\":20},{\"inputs\":[[2,8,3,4,7,3,1,1]],\"expected\":21}]}";
}
