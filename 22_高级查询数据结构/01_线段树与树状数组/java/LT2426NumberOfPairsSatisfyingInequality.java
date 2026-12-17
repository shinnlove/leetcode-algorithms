package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 2426 · 满足不等式的数对数目 / Number of Pairs Satisfying Inequality · Hard
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1153
 * https://leetcode.cn/problems/number-of-pairs-satisfying-inequality/
 * 树状数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2426.Number%20of%20Pairs%20Satisfying%20Inequality/README.md
 */
public class LT2426NumberOfPairsSatisfyingInequality {
    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        return new Method1.Solution().numberOfPairs(nums1, nums2, diff);
    }

    /**
     * 解法 1 · 树状数组
     * 不等式 $nums1[i]-nums2[i] ≤ nums1[j]-nums2[j]+diff$（ $i<j$）在 $n ≤ 10^5$ 下不能双重循环。令 $v=a-b$，即统计左侧有多少 $v_i ≤ v_j+diff$。 值域经平移后可用树状数组维护已出现的 $v$。按 $j$ 从左到右：先查询不超过 $v_j+diff$ 的个数，再把 $v_j$ 插入。
     * 时间复杂度 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2426.Number%20of%20Pairs%20Satisfying%20Inequality/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public static final int lowbit(int x) {
                return x & -x;
            }

            public void update(int x, int delta) {
                while (x <= n) {
                    c[x] += delta;
                    x += lowbit(x);
                }
            }

            public int query(int x) {
                int s = 0;
                while (x > 0) {
                    s += c[x];
                    x -= lowbit(x);
                }
                return s;
            }
        }

        public static class Solution {
            public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
                BinaryIndexedTree tree = new BinaryIndexedTree(100000);
                long ans = 0;
                for (int i = 0; i < nums1.length; ++i) {
                    int v = nums1[i] - nums2[i];
                    ans += tree.query(v + diff + 40000);
                    tree.update(v + 40000, 1);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2426_number_of_pairs_satisfying_inequality/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private long[] cnt;

            private long find(int x, int n) {
                long res = 0;
                x = Math.min(x, n);
                while (x > 0) {
                    res += cnt[x];
                    x -= (x & (-x));
                }
                return res;
            }

            private void update(int x, int n) {
                while (x <= n) {
                    cnt[x] += 1;
                    x += (x & (-x));
                }
            }

            public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
                int n = nums1.length;
                int[] nums = new int[n];
                int min = Integer.MAX_VALUE;
                int max = Integer.MIN_VALUE;
                for (int i = 0; i < n; i++) {
                    nums[i] = nums1[i] - nums2[i];
                    min = Math.min(min, nums[i]);
                    max = Math.max(max, nums[i]);
                }
                max = max - min + 2;
                long ans = 0;
                cnt = new long[50000];
                for (int i = 0; i < n; i++) {
                    nums[i] = nums[i] - min + 1;
                    ans += find(nums[i] + diff, max);
                    update(nums[i], max);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2426, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2426,\"name\":\"numberOfPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,5],[2,2,1],1],\"expected\":3},{\"inputs\":[[3,-1],[-2,2],-1],\"expected\":0}]}";
}
