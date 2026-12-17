package com.shinnlove.springall.algorithm.leetcode.backtracking_10.combinations;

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
 * LeetCode 77 · 组合 / Combinations · Medium
 * 配套笔记  ../LT_0077_回溯_组合.md
 * 组合只向更大的下标递归。
 * 手算样例 1（参数列表 → 参考结果）  [4,2] → [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
 * 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
 * 10_回溯 / 01_排列组合与子集 · 全局 #164
 * https://leetcode.cn/problems/combinations/
 * 回溯（两种方式）、题解实现、Iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0077.Combinations/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combinations.md
 */
public class LT0077Combinations {
    public List<List<Integer>> combine(int n, int k) {
        return new Method1.Solution().combine(n, k);
    }

    public List<List<Integer>> combineV2(int n, int k) {
        return new Method2.Solution().combine(n, k);
    }

    public List<List<Integer>> combineV3(int n, int k) {
        return new Method3.Solution().combine(n, k);
    }

    /**
     * 解法 1 · 回溯（两种方式）
     * 以 dfs(1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 若先枚举 $\{1,\ldots,n\}$ 的全部 $2^n$ 个子集，再留下长度为 $k$ 的，则大量长度不符的子集被白白生成。 $n ≤ 20$，时间上可以接受，但搜索可以更早剪枝。 组合与顺序无关，每个数字只决定选或不选，路径长度达到 $k$ 即可停止。因此设计 $dfs(i)$ 处理数字 $i$：先将其放入路径再递归 $i+1$，回溯后走「不选」分支。另一种写法是在剩余数字中枚举下一个 $j$，两种搜索树形状不同，答案相同；下面代码采用前一种。 我们设计一个函数 $dfs(i)$，表示从数字 $i$ 开始搜索，当前搜索路径为 $t$，答案为 $ans$。 函数 $dfs(i)$ 的执行逻辑如下： - 如果当前搜索路径 $t$ 的长度等于 $k$，则将当前搜索路径加入答案，然后返回。 - 如果 $i \gt n$，则说明搜索已经结束，返回。
     * 时间复杂度 O(k × C_n^k)，空间复杂度 O(k)。其中 C_n^k 表示组合数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0077.Combinations/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int n;
            private int k;

            public List<List<Integer>> combine(int n, int k) {
                // 若先枚举 \{1,\ldots,n\} 的全部 2^n 个子集，再留下长度为 k 的，则大量长度不符的子集被白白生成。 n \le 20，时间上可以接受，但搜索可以更早剪枝。 组合与顺序无关，每个数字只决定选或不选，路径长度达到 k 即可停止。因此设计 dfs(i) 处理数字 i：先将其放入路径再递归 i+1，回溯后走「不选」分支。另一种写法是在剩余数字中枚举下一个 j，两种搜索树形状不同，答案相同；下面代码采用前一种。
                this.n = n;
                this.k = k;
                dfs(1);
                return ans;
            }

            private void dfs(int i) {
                if (t.size() == k) {
                    // 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                if (i > n) {
                    return;
                }
                t.add(i);
                dfs(i + 1);
                t.remove(t.size() - 1);
                dfs(i + 1);
            }
        }
    }

    /**
     * 解法 2 · DFS与位运算
     * 以 dfs(1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 方法一按「选或不选」走到深度 $n$，不选的那一支仍会把后面的数字走完。 方法二改为枚举下一个被选中的 $j \in [i, n]$，递归深度等于已经选出的个数，搜索树更贴近长度为 $k$ 的组合。答案不变，只是把剩余候选用循环展开。
     * 含输出的时间上界 O(2ⁿ + k·C(n,k))，递归栈和路径 O(n)，结果 O(k·C(n,k))。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0077.Combinations/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int n;
            private int k;

            public List<List<Integer>> combine(int n, int k) {
                this.n = n;
                this.k = k;
                dfs(1);
                return ans;
            }

            private void dfs(int i) {
                if (t.size() == k) {
                    // 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.add(new ArrayList<>(t));
                    return;
                }
                if (i > n) {
                    return;
                }
                for (int j = i; j <= n; ++j) {
                    t.add(j);
                    dfs(j + 1);
                    t.remove(t.size() - 1);
                }
            }
        }
    }

    /**
     * 解法 3 · 位运算
     * We can simulate backtracking iteratively using an array of size `k` to track our current combination. An index pointer moves forward when we find valid numbers and backward when we need to backtrack. This eliminates recursion overhead.
     * 时间: O(k * \frac {n!}{(n - k)! * k!}) 空间: O(k * \frac {n!}{(n - k)! * k!}) for the output array.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combinations.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> combine(int n, int k) {
                List<List<Integer>> res = new ArrayList<>();
                int[] comb = new int[k];
                int i = 0;

                // 1. 边界自测  令 i 恰好等于 0，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (i >= 0) {
                    comb[i]++;
                    if (comb[i] > n) {
                        i--;
                        continue;
                    }

                    if (i == k - 1) {
                        List<Integer> current = new ArrayList<>();
                        for (int num : comb) {
                            // 2. 样例 1 中，观察本行执行后 current 的变化（节选）  [1] → [1,2] → [1] → [1,3]。
                            current.add(num);
                        }
                        res.add(current);
                    } else {
                        i++;
                        comb[i] = comb[i - 1];
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(77, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":77,\"name\":\"combine\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,2],\"expected\":[[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]},{\"inputs\":[1,1],\"expected\":[[1]]}]}";
}
