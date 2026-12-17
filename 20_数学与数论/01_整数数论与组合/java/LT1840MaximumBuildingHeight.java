package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 1840 · 最高建筑高度 / Maximum Building Height · Hard
 * 配套笔记  ../LT_1840_数学与数论_最高建筑高度.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[2,1],[4,1]]] → 2
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1206
 * https://leetcode.cn/problems/maximum-building-height/
 * 排序 + 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1840.Maximum%20Building%20Height/README.md
 */
public class LT1840MaximumBuildingHeight {
    public int maxBuilding(int n, int[][] restrictions) {
        return new Method1.Solution().maxBuilding(n, restrictions);
    }

    /**
     * 解法 1 · 排序 + 数学
     * 相邻楼高度差至多为 $1$，若干位置还有上限，求可能出现的最大高度。楼数 $n$ 可达 $10^9$，不能逐栋模拟。 限制点把数轴分成 $O(m)$ 段。先按编号排序，再左右各传一遍「高度差不能超过距离」，得到每个限制点的真实上界。两限制点之间最优轮廓先升后降，峰高由两端上界与间距的闭式给出，取最大即可。
     * 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为限制条件的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1840.Maximum%20Building%20Height/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxBuilding(int n, int[][] restrictions) {
                List<int[]> r = new ArrayList<>();
                r.addAll(Arrays.asList(restrictions));
                r.add(new int[] {1, 0});
                Collections.sort(r, (a, b) -> a[0] - b[0]);
                if (r.get(r.size() - 1)[0] != n) {
                    r.add(new int[] {n, n - 1});
                }
                int m = r.size();
                for (int i = 1; i < m; ++i) {
                    int[] a = r.get(i - 1), b = r.get(i);
                    b[1] = Math.min(b[1], a[1] + b[0] - a[0]);
                }
                for (int i = m - 2; i > 0; --i) {
                    int[] a = r.get(i), b = r.get(i + 1);
                    a[1] = Math.min(a[1], b[1] + b[0] - a[0]);
                }
                int ans = 0;
                for (int i = 0; i < m - 1; ++i) {
                    int[] a = r.get(i), b = r.get(i + 1);
                    int t = (a[1] + b[1] + b[0] - a[0]) / 2;
                    // ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                    ans = Math.max(ans, t);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1840, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1840,\"name\":\"maxBuilding\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[2,1],[4,1]]],\"expected\":2},{\"inputs\":[6,[]],\"expected\":5},{\"inputs\":[10,[[5,3],[2,5],[7,4],[10,3]]],\"expected\":5}]}";
}
