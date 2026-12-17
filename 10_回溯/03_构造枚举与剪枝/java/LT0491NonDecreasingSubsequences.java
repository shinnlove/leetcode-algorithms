package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 491 · 非递减子序列 / Non-decreasing Subsequences · Medium
 * 配套笔记  ../LT_0491_回溯_非递减子序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,6,7,7]] → [[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1559
 * https://leetcode.cn/problems/non-decreasing-subsequences/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0491.Non-decreasing%20Subsequences/README.md
 */
public class LT0491NonDecreasingSubsequences {
    public List<List<Integer>> findSubsequences(int[] nums) {
        return new Method1.Solution().findSubsequences(nums);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(u + 1, nums[u], t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 所有长度至少为 $2$ 的非严格递增子序列，且结果不能重复。数组未排序，不能先排序再选。 DFS 到下标 $u$：若 $nums[u]≥ last$ 则可选入；仅当 $nums[u]\ne last$ 才走「不选」分支。后者避免「跳过一个值再选相同值」与「选了再继续」重复。 $last$ 初值为足够小的哨兵，保证第一个数总能被选。长度大于 $1$ 才收录。
     * 子序列最多 2ⁿ 个。枚举并复制每个结果，保守 O(n·2ⁿ) 时间，返回 O(n·2ⁿ)，搜索路径 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0491.Non-decreasing%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private List<List<Integer>> ans;

            public List<List<Integer>> findSubsequences(int[] nums) {
                this.nums = nums;
                ans = new ArrayList<>();
                dfs(0, -1000, new ArrayList<>());
                return ans;
            }

            private void dfs(int u, int last, List<Integer> t) {
                if (u == nums.length) {
                    if (t.size() > 1) {
                        // 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                        ans.add(new ArrayList<>(t));
                    }
                    return;
                }
                if (nums[u] >= last) {
                    t.add(nums[u]);
                    dfs(u + 1, nums[u], t);
                    t.remove(t.size() - 1);
                }
                if (nums[u] != last) {
                    dfs(u + 1, last, t);
                }
            }
        }
    }


    /**
     * 解法 2 · 深度优先搜索、哈希集合
     * 时间 O(n · 2^n)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/491.%20Increasing%20Subsequences
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> findSubsequences(int[] nums) {
            List<List<Integer>> ans = new LinkedList<>();
            dfs(nums, 0, new LinkedList<>(), ans);
            return ans;
          }

          private void dfs(int[] nums, int s, LinkedList<Integer> path, List<List<Integer>> ans) {
            if (path.size() > 1)
              // 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
              ans.add(new LinkedList<>(path));

            Set<Integer> used = new HashSet<>();

            for (int i = s; i < nums.length; ++i) {
              if (used.contains(nums[i]))
                continue;
              if (path.isEmpty() || nums[i] >= path.getLast()) {
                // 2. 样例 1 中，观察本行执行后 used 的变化（节选）  [4] → [6] → [7] → [7]。
                used.add(nums[i]);
                path.addLast(nums[i]);
                dfs(nums, i + 1, path, ans);
                path.removeLast();
              }
            }
          }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0491_increasing_subsequences/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S5413")
        public static class Solution {
            public List<List<Integer>> findSubsequences(int[] nums) {
                if (nums == null || nums.length == 1) {
                    return new ArrayList<>();
                }
                Set<List<Integer>> answer = new HashSet<>();
                List<Integer> list = new ArrayList<>();
                return new ArrayList<>(backtracking(nums, 0, list, answer));
            }

            private Set<List<Integer>> backtracking(
                    int[] nums, int start, List<Integer> currList, Set<List<Integer>> answer) {
                if (currList.size() >= 2) {
                    answer.add(new ArrayList<>(currList));
                }
                for (int i = start; i < nums.length; i++) {
                    if (currList.isEmpty() || currList.get(currList.size() - 1) <= nums[i]) {
                        // 样例 1 中，观察本行执行后 currList 的变化（节选）  [4] → [4,6] → [4,6,7] → [4,6,7,7]。
                        currList.add(nums[i]);
                        backtracking(nums, i + 1, currList, answer);
                        currList.remove(currList.size() - 1);
                    }
                }
                return answer;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(491, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":491,\"name\":\"findSubsequences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,6,7,7]],\"expected\":[[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]},{\"inputs\":[[4,4,3,2,1]],\"expected\":[[4,4]]}]}";
}
