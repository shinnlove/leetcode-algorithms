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
 * 配套笔记  ../LT_2426_高级查询数据结构_满足不等式的数对数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,5],[2,2,1],1] → 3
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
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
                // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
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
                    // 2. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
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
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 3。
                    ans += tree.query(v + diff + 40000);
                    tree.update(v + 40000, 1);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2426_number_of_pairs_satisfying_inequality/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private long[] cnt;

            private long find(int x, int n) {
                long res = 0;
                // 1. x 是滚动维护的历史最小值。新候选 n 不能改进时保留原值。
                x = Math.min(x, n);
                while (x > 0) {
                    // 2. 本轮对 res 的贡献是 cnt[x]。手推时保留累加前后的两个值，检查是否多算了一次。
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
                // 3. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int min = Integer.MAX_VALUE;
                int max = Integer.MIN_VALUE;
                for (int i = 0; i < n; i++) {
                    nums[i] = nums1[i] - nums2[i];
                    // 4. 样例 1 中，观察本行执行后 min 的变化（节选）  1 → 0 → 0。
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
