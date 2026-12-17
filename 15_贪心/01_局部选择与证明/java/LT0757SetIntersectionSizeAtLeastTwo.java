package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 757 · 设置交集大小至少为2 / Set Intersection Size At Least Two · Hard
 * 配套笔记  ../LT_0757_贪心_设置交集大小至少为2.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3],[3,7],[8,9]]] → 5
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1241
 * https://leetcode.cn/problems/set-intersection-size-at-least-two/
 * 排序 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0757.Set%20Intersection%20Size%20At%20Least%20Two/README.md
 */
public class LT0757SetIntersectionSizeAtLeastTwo {
    public int intersectionSizeTwo(int[][] intervals) {
        return new Method1.Solution().intersectionSizeTwo(intervals);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 选尽量少的点，使每个区间至少盖住两个。区间 $3000$ 个，枚举子集不可行。应让点尽量靠右，以便被后续区间复用。 按右端升序、同右端按左端降序排序后，先处理更「紧」的区间。维护已放置的最后两点 $s<e$。 区间已含两点则跳过；只含 $e$ 则在右端补 $b$；两点都不含则放 $b-1$ 与 $b$。这样每步补点最少且最靠右。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为区间的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0757.Set%20Intersection%20Size%20At%20Least%20Two/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int intersectionSizeTwo(int[][] intervals) {
                Arrays.sort(intervals, (a, b) -> a[1] == b[1] ? b[0] - a[0] : a[1] - b[1]);
                int ans = 0;
                int s = -1, e = -1;
                for (int[] v : intervals) {
                    int a = v[0], b = v[1];
                    if (a <= s) {
                        continue;
                    }
                    if (a > e) {
                        // 1. 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += 2;
                        s = b - 1;
                        // 2. 样例 1 中，观察本行执行后 e 的变化（节选）  3 → 9。
                        e = b;
                    } else {
                        // 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += 1;
                        s = e;
                        e = b;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(757, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":757,\"name\":\"intersectionSizeTwo\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3],[3,7],[8,9]]],\"expected\":5},{\"inputs\":[[[1,3],[1,4],[2,5],[3,5]]],\"expected\":3},{\"inputs\":[[[1,2],[2,3],[2,4],[4,5]]],\"expected\":5}]}";
}
