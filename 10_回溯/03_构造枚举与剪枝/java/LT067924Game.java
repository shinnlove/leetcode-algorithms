package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 679 · 24 点游戏 / 24 Game · Hard
 * 配套笔记  ../LT_0679_回溯_24_点游戏.md
 * DFS：每次选有序两数并枚举四则运算，用结果替代它们递归。减法除法有顺序，除数不能为0；浮点结果用误差阈值比较24。
 * 手算样例 1（参数列表 → 参考结果）  [[4,1,8,7]] → true
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #844
 * https://leetcode.cn/problems/24-game/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0679.24%20Game/README.md
 */
public class LT067924Game {
    public boolean judgePoint24(int[] cards) {
        return new Method1.Solution().judgePoint24(cards);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(nums) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每次选有序两数并枚举四则运算，用结果替代它们递归。减法除法有顺序，除数不能为0；浮点结果用误差阈值比较24。 我们设计一个函数 $dfs(nums)$，其中 $nums$ 表示当前的数字序列，函数返回一个布尔值，表示是否存在一种排列方式，使得这个数字序列可以得到 $24$。 如果 $nums$ 的长度为 $1$，那么只有当这个数字等于 $24$ 时，我们才返回 $true$，否则返回 $false$。 否则，我们可以枚举 $nums$ 中的任意两个数 $a$ 和 $b$ 作为左右两个操作数，枚举 $a$ 和 $b$ 之间的运算符 $op$，那么 $a\ op\ b$ 的结果就可以作为新的数字序列的一个元素，我们将其加入到新的数字序列中，并从 $nums$ 中移除 $a$ 和 $b$，然后递归地调用 $dfs$ 函数，如果返回 $true$，那么我们就找到了一种排列方式，使得这个数字序列可以得到 $24$，我们就返回 $true$。
     * 题面固定4张牌，时间和空间均O(1)。若推广N个数，搜索上界O(4^N·(N!)²·N)，当前递归列表累计辅助空间O(N²)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0679.24%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final char[] ops = {'+', '-', '*', '/'};

            public boolean judgePoint24(int[] cards) {
                // 每次选有序两数并枚举四则运算，用结果替代它们递归。减法除法有顺序，除数不能为0；浮点结果用误差阈值比较24。
                List<Double> nums = new ArrayList<>();
                for (int num : cards) {
                    // 样例 1 中，观察本行执行后 nums 的变化（节选）  [4.0] → [4.0,1.0] → [4.0,1.0,8.0] → [4.0,1.0,8.0,7.0]。
                    nums.add((double) num);
                }
                return dfs(nums);
            }

            private boolean dfs(List<Double> nums) {
                int n = nums.size();
                if (n == 1) {
                    return Math.abs(nums.get(0) - 24) < 1e-6;
                }
                boolean ok = false;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i != j) {
                            List<Double> nxt = new ArrayList<>();
                            for (int k = 0; k < n; ++k) {
                                if (k != i && k != j) {
                                    nxt.add(nums.get(k));
                                        break;
                                }
                            }
                            for (char op : ops) {
                                switch (op) {
                                    case '/': {
                                        if (nums.get(j) == 0) {
                                            continue;
                                        }
                                        nxt.add(nums.get(i) / nums.get(j));
                                        break;
                                    }
                                    case '*': {
                                        nxt.add(nums.get(i) * nums.get(j));
                                        break;
                                    }
                                    case '+': {
                                        nxt.add(nums.get(i) + nums.get(j));
                                        break;
                                    }
                                    case '-': {
                                        nxt.add(nums.get(i) - nums.get(j));
                                        break;
                                    }
                                }
                                ok |= dfs(nxt);
                                if (ok) {
                                    return true;
                                }
                                nxt.remove(nxt.size() - 1);
                            }
                        }
                    }
                }
                return ok;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(679, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":679,\"name\":\"judgePoint24\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,1,8,7]],\"expected\":true},{\"inputs\":[[1,2,1,2]],\"expected\":false}]}";
}
