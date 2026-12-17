package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;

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
 * LeetCode 3935 · 插入后第 K 大更新的幂 I / Power Update After K-th Largest Insertion I · Medium
 * 配套笔记  ../LT_3935_高级查询数据结构_插入后第_K_大更新的幂_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[2],4,[[3,1],[1,2]]] → [64,4096]
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1805
 * https://leetcode.cn/problems/power-update-after-k-th-largest-insertion-i/
 * 两个有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
 */
public class LT3935PowerUpdateAfterKThLargestInsertionI {
    public List<Integer> powerUpdate(int[] nums, int p, int[][] queries) {
        return new Method1.Solution().powerUpdate(nums, p, queries);
    }

    /**
     * 解法 1 · 两个有序集合
     * 询问中 $k$ 在相邻两次之间变化不超过 $10$，适合把「当前第 $k$ 大所在的一侧」做成滑动窗口。用两个有序集合 $l$、 $r$ 分割数组： $r$ 始终保存最大的 $k$ 个元素。 插入新值后先放进 $r$，再按 $|r|$ 与 $k$ 的关系在两侧之间搬运最小/最大元素，使 $r[0]$ 恰为第 $k$ 大，再快速幂更新 $p$。 相邻 $k$ 变化很小，摊还搬运次数有限。
     * 时间复杂度 O((n + m) log (n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是 nums 和 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            private void add(TreeMap<Integer, Integer> t, int x) {
                // 1. t 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                t.merge(x, 1, Integer::sum);
            }

            private void remove(TreeMap<Integer, Integer> t, int x) {
                int v = t.get(x);

                if (v == 1) {
                    t.remove(x);
                } else {
                    t.put(x, v - 1);
                }
            }

            private long qpow(long a, int b, int mod) {
                long ans = 1;

                while (b > 0) {
                    if ((b & 1) == 1) {
                        ans = ans * a % mod;
                    }

                    a = a * a % mod;
                    b >>= 1;
                }

                return ans;
            }

            public List<Integer> powerUpdate(int[] nums, int p, int[][] queries) {
                TreeMap<Integer, Integer> l = new TreeMap<>();
                TreeMap<Integer, Integer> r = new TreeMap<>();

                int sz1 = 0, sz2 = nums.length;

                for (int x : nums) {
                    add(r, x);
                }

                int mod = 1_000_000_007;

                List<Integer> ans = new ArrayList<>();

                for (int[] q : queries) {
                    // 2. 样例 1 中，观察本行执行后 val 的变化（节选）  3 → 1。
                    int val = q[0];
                    int k = q[1];

                    add(r, val);
                    ++sz2;

                    int v = r.firstKey();

                    remove(r, v);
                    --sz2;

                    add(l, v);
                    ++sz1;

                    while (sz2 < k) {
                        v = l.lastKey();

                        remove(l, v);
                        --sz1;

                        add(r, v);
                        ++sz2;
                    }

                    while (sz2 > k) {
                        v = r.firstKey();

                        remove(r, v);
                        --sz2;

                        add(l, v);
                        ++sz1;
                    }

                    int x = r.firstKey();

                    p = (int) qpow(p, x, mod);

                    ans.add(p);
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3935, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3935,\"name\":\"powerUpdate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2],4,[[3,1],[1,2]]],\"expected\":[64,4096]},{\"inputs\":[[7,5],6,[[4,3],[7,2]]],\"expected\":[1296,220296870]}]}";
}
