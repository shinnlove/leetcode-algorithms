package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 2064 · 分配给商店的最多商品的最小值 / Minimized Maximum of Products Distributed to Any Store · Medium
 * 配套笔记  ../LT_2064_二分查找_分配给商店的最多商品的最小值.md
 * 手算样例 1（参数列表 → 参考结果）  [6,[11,6]] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #913
 * https://leetcode.cn/problems/minimized-maximum-of-products-distributed-to-any-store/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2064.Minimized%20Maximum%20of%20Products%20Distributed%20to%20Any%20Store/README.md
 */
public class LT2064MinimizedMaximumOfProductsDistributedToAnyStore {
    public int minimizedMaximum(int n, int[] quantities) {
        return new Method1.Solution().minimizedMaximum(n, quantities);
    }

    /**
     * 解法 1 · 二分查找
     * 把各类商品分给 $n$ 家店，最小化单店件数上限 $x$。 $x$ 越大越容易分完，具有单调性。种类与 $n$ 均为 $10^5$，须 $O(m)$ 检验。 给定 $x$，第 $i$ 类需要 $⌈ q_i/x ⌉$ 家店，总和 $≤ n$ 则可行。二分最小可行 $x$。 我们注意到，如果分配给任意商店商品数目的最大值为 $x$，且满足题目要求，那么 $x+1$ 也一定满足题目要求，这存在着单调性。因此我们可以通过二分查找，找到一个最小的 $x$，使得 $x$ 满足题目要求。 我们定义二分查找的左边界 $left=1$，右边界 $right=10^5$。对于二分查找的每一步，我们取中间值 $mid$，判断是否存在一个分配方案，使得分配给任意商店商品数目的最大值为 $mid$，如果存在，那么我们将右边界 $right$ 移动到 $mid$，否则将左边界 $left$ 移动到 $mid+1$。 二分查找结束后，答案即为 $left$。
     * 时间复杂度 O(m log M)，空间复杂度 O(1)。其中 m 为商品种类数，而 M 为商品数目的最大值，本题中 M ≤ 10^5。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2064.Minimized%20Maximum%20of%20Products%20Distributed%20to%20Any%20Store/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimizedMaximum(int n, int[] quantities) {
                // 把各类商品分给 n 家店，最小化单店件数上限 x。 x 越大越容易分完，具有单调性。种类与 n 均为 10^5，须 O(m) 检验。 给定 x，第 i 类需要 \lceil q_i/x \rceil 家店，总和 \le n 则可行。二分最小可行 x。
                int left = 1, right = (int) 1e5;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    int cnt = 0;
                    for (int v : quantities) {
                        // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 1 → 2。
                        cnt += (v + mid - 1) / mid;
                    }
                    if (cnt <= n) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2064_minimized_maximum_of_products_distributed_to_any_store/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimizedMaximum(int n, int[] q) {
                int min = 1;
                int max = maxi(q);
                int ans = 0;
                while (min <= max) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = min + (max - min) / 2;
                    if (condition(q, mid, n)) {
                        ans = mid;
                        max = mid - 1;
                    } else {
                        min = mid + 1;
                    }
                }
                return ans;
            }

            private boolean condition(int[] arr, int mid, int n) {
                int ans = 0;
                for (int num : arr) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 3 → 3 → 6。
                    ans += (num) / mid;
                    if (num % mid != 0) {
                        ans++;
                    }
                }
                return ans <= n;
            }

            private int maxi(int[] arr) {
                int ans = 0;
                for (int n : arr) {
                    // 3. ans 是滚动维护的历史最大值。新候选 n 不能改进时保留原值。
                    ans = Math.max(ans, n);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2064, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2064,\"name\":\"minimizedMaximum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[11,6]],\"expected\":3},{\"inputs\":[7,[15,10,10]],\"expected\":5},{\"inputs\":[1,[100000]],\"expected\":100000}]}";
}
