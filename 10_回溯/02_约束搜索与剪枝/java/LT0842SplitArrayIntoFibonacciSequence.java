package com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints;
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
 * LeetCode 842 · 将数组拆分成斐波那契序列 / Split Array into Fibonacci Sequence · Medium
 * 配套笔记  ../LT_0842_回溯_将数组拆分成斐波那契序列.md
 * 手算样例 1（参数列表 → 参考结果）  ["1101111"] → [11,0,11,11]
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #1509
 * https://leetcode.cn/problems/split-array-into-fibonacci-sequence/
 * 回溯 + 剪枝
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0842.Split%20Array%20into%20Fibonacci%20Sequence/README.md
 */
public class LT0842SplitArrayIntoFibonacciSequence {
    public List<Integer> splitIntoFibonacci(String num) {
        return new Method1.Solution().splitIntoFibonacci(num);
    }

    /**
     * 解法 1 · 回溯 + 剪枝
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 把数字串拆成至少三项的斐波那契序列，且每项为 $32$ 位整数。串长 $≤ 200$，前两项确定后其余被完全决定，适合回溯。 枚举下一项的结束位置，禁止前导零，超上界或已大于前两项之和则剪枝。已有两项时必须恰好等于其和。搜到末尾且长度大于 $2$ 即成功。
     * 时间复杂度 O(n log^2 M)，空间复杂度 O(n)。其中 n 和 M 分别是字符串 num 的长度和整型数的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0842.Split%20Array%20into%20Fibonacci%20Sequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer> ans = new ArrayList<>();
            private String num;

            public List<Integer> splitIntoFibonacci(String num) {
                this.num = num;
                dfs(0);
                return ans;
            }

            private boolean dfs(int i) {
                if (i == num.length()) {
                    return ans.size() >= 3;
                }
                long x = 0;
                for (int j = i; j < num.length(); ++j) {
                    if (j > i && num.charAt(i) == '0') {
                        break;
                    }
                    x = x * 10 + num.charAt(j) - '0';
                    if (x > Integer.MAX_VALUE
                        || (ans.size() >= 2 && x > ans.get(ans.size() - 1) + ans.get(ans.size() - 2))) {
                        break;
                    }
                    if (ans.size() < 2 || x == ans.get(ans.size() - 1) + ans.get(ans.size() - 2)) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,1] → [1,10] → [1,10,11]。
                        ans.add((int) x);
                        if (dfs(j + 1)) {
                            return true;
                        }
                        ans.remove(ans.size() - 1);
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0842_split_array_into_fibonacci_sequence/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("java:S5413")
        public static class Solution {
            public List<Integer> splitIntoFibonacci(String num) {
                List<Integer> res = new ArrayList<>();
                solve(num, res, 0);
                return res;
            }

            private boolean solve(String s, List<Integer> res, int idx) {
                if (idx == s.length() && res.size() >= 3) {
                    return true;
                }
                for (int i = idx; i < s.length(); i++) {
                    if (s.charAt(idx) == '0' && i > idx) {
                        return false;
                    }
                    // 样例 1 中，观察本行执行后 num 的变化（节选）  1 → 1 → 0 → 10。
                    long num = Long.parseLong(s.substring(idx, i + 1));
                    if (num > Integer.MAX_VALUE) {
                        return false;
                    }
                    int size = res.size();
                    if (size >= 2 && num > res.get(size - 1) + res.get(size - 2)) {
                        return false;
                    }
                    if (size <= 1 || num == res.get(size - 1) + res.get(size - 2)) {
                        res.add((int) num);
                        if (solve(s, res, i + 1)) {
                            return true;
                        }
                        res.remove(res.size() - 1);
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(842, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":842,\"name\":\"splitIntoFibonacci\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1101111\"],\"expected\":[11,0,11,11]},{\"inputs\":[\"112358130\"],\"expected\":[]},{\"inputs\":[\"0123\"],\"expected\":[]}]}";
}
