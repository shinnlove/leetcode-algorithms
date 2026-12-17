package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;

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
 * LeetCode 440 · 字典序的第K小数字 / K-th Smallest in Lexicographical Order · Hard
 * 配套笔记  ../LT_0440_Trie与字典检索_字典序的第K小数字.md
 * 手算样例 1（参数列表 → 参考结果）  [13,2] → 10
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1103
 * https://leetcode.cn/problems/k-th-smallest-in-lexicographical-order/
 * 字典树计数 + 贪心构造、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0440.K-th%20Smallest%20in%20Lexicographical%20Order/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/k-th-smallest-in-lexicographical-order.md
 */
public class LT0440KThSmallestInLexicographicalOrder {
    public int findKthNumber(int n, int k) {
        return new Method1.Solution().findKthNumber(n, k);
    }

    public int findKthNumberV2(int n, int k) {
        return new Method2.Solution().findKthNumber(n, k);
    }

    /**
     * 解法 1 · 字典树计数 + 贪心构造
     * $n$ 可达 $10^9$，不能列出再排序。字典序对应一棵十叉子树：结点 $x$ 的孩子是 $10x,\ldots,10x+9$（不超过 $n$）。 在当前前缀 $curr$ 上统计子树大小：把 $[curr,curr+1)$ 逐层乘 $10$ 并与 $n$ 取交。若子树大小 $≤ k$，则整棵跳过并 $curr{+}1$；否则进入孩子 $curr× 10$ 且 $k$ 减一（消耗前缀本身）。 先把 $k$ 减一表示从 $1$ 出发已选中当前前缀。按层计数避免枚举子树中的每个整数。
     * 时间复杂度 O(log^2 n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0440.K-th%20Smallest%20in%20Lexicographical%20Order/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;

            public int findKthNumber(int n, int k) {
                this.n = n;
                long curr = 1;
                --k;
                // 1. 边界自测  令 k 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (k > 0) {
                    int cnt = count(curr);
                    if (k >= cnt) {
                        k -= cnt;
                        ++curr;
                    } else {
                        --k;
                        curr *= 10;
                    }
                }
                return (int) curr;
            }

            public int count(long curr) {
                long next = curr + 1;
                long cnt = 0;
                while (curr <= n) {
                    // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 5。
                    cnt += Math.min(n - curr + 1, next - curr);
                    next *= 10;
                    curr *= 10;
                }
                return (int) cnt;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The simplest approach converts all numbers from `1` to `n` into strings and sorts them lexicographically. In lexicographical order, "10" comes before "2" because '1' < '2'. After sorting, we simply return the `k`-th element. This is straightforward but inefficient for large `n`.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/k-th-smallest-in-lexicographical-order.md
     */
    public static class Method2 {
        public static class Solution {
            public int findKthNumber(int n, int k) {
                List<String> nums = new ArrayList<>();
                for (int num = 1; num <= n; num++) {
                    // 样例 1 中，观察本行执行后 nums 的变化（节选）  ["1"] → ["1","2"] → ["1","2","3"] → ["1","2","3","4"]。
                    nums.add(Integer.toString(num));
                }
                Collections.sort(nums);
                return Integer.parseInt(nums.get(k - 1));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(440, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":440,\"name\":\"findKthNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[13,2],\"expected\":10},{\"inputs\":[1,1],\"expected\":1}]}";
}
