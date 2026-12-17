package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;
import java.util.List;
import java.util.LinkedList;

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
 * LeetCode 241 · 为运算表达式设计优先级 / Different Ways to Add Parentheses · Medium
 * 配套笔记  ../LT_0241_动态规划_为运算表达式设计优先级.md
 * 手算样例 1（参数列表 → 参考结果）  ["2-1-1"] → [0,2]
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1199
 * https://leetcode.cn/problems/different-ways-to-add-parentheses/
 * 记忆化搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0241.Different%20Ways%20to%20Add%20Parentheses/README.md
 */
public class LT0241DifferentWaysToAddParentheses {
    public List<Integer> diffWaysToCompute(String expression) {
        return new Method1.Solution().diffWaysToCompute(expression);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 以 dfs(expression) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 不同加括号方式对应以某个运算符为根的划分，枚举划分后左右各自求值再组合。子表达式会被重复计算。 对每个运算符切开，递归求左右所有可能值并按该运算符合并，用记忆化缓存同一子串的结果。
     * 设 k 为运算符数，返回项数由 Catalan(k) 控制；每个区间组合左右结果，含输出的保守上界 O(k²·Catalan(k)) 时间与缓存空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0241.Different%20Ways%20to%20Add%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static Map<String, List<Integer>> memo = new HashMap<>();

            public List<Integer> diffWaysToCompute(String expression) {
                return dfs(expression);
            }

            private List<Integer> dfs(String exp) {
                if (memo.containsKey(exp)) {
                    return memo.get(exp);
                }
                List<Integer> ans = new ArrayList<>();
                if (exp.length() < 3) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [2] → [1] → [1] → [2]。
                    ans.add(Integer.parseInt(exp));
                    return ans;
                }
                for (int i = 0; i < exp.length(); ++i) {
                    char c = exp.charAt(i);
                    if (c == '-' || c == '+' || c == '*') {
                        List<Integer> left = dfs(exp.substring(0, i));
                        List<Integer> right = dfs(exp.substring(i + 1));
                        for (int a : left) {
                            for (int b : right) {
                                if (c == '-') {
                                    ans.add(a - b);
                                } else if (c == '+') {
                                    ans.add(a + b);
                                } else {
                                    ans.add(a * b);
                                }
                            }
                        }
                    }
                }
                memo.put(exp, ans);
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 记忆化
     * 时间 O(2^n)，空间 O(n · 2^n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/241.%20Different%20Ways%20to%20Add%20Parentheses
     */
    public static class Method2 {
        public static class Solution {
          public List<Integer> diffWaysToCompute(String expression) {
            return ways(expression, new HashMap<>());
          }

          private List<Integer> ways(final String s, Map<String, List<Integer>> mem) {
            if (mem.containsKey(s))
              return mem.get(s);

            List<Integer> ans = new ArrayList<>();

            for (int i = 0; i < s.length(); ++i)
              if (!Character.isDigit(s.charAt(i)))
                for (final int a : ways(s.substring(0, i), mem))
                  for (final int b : ways(s.substring(i + 1), mem))
                    if (s.charAt(i) == '+')
                      ans.add(a + b);
                    else if (s.charAt(i) == '-')
                      ans.add(a - b);
                    else
                      ans.add(a * b);

            if (ans.isEmpty()) { // Single number
              mem.put(s, Arrays.asList(Integer.parseInt(s)));
              return mem.get(s);
            }
            // 样例 1 中，观察本行执行后 mem 的变化（节选）  {"1":[1],"2":[2],"1-1":[0]} → {"1":[1],"2":[2],"1-1":[0],"2-1":[1]}。
            mem.put(s, ans);
            return ans;
          }
        }
    }


    /**
     * 解法 3 · 双端队列实现
     * 设 k 为运算符数，返回项数由 Catalan(k) 控制；每个区间组合左右结果，含输出的保守上界 O(k²·Catalan(k)) 时间与缓存空间。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_241.java
     */
    public static class Method3 {
        public static class Solution {
        /*Time:  O(n * 4^n / n^(3/2)) ~= n * Catalan numbers = n * (C(2n, n) - C(2n, n - 1)),
        due to the size of the results is Catalan numbers,
        and every way of evaluation is the length of the string,
        so the time complexity is at most n * Catalan numbers.
        Space: O(n * 4^n / n^(3/2)), the cache size of lookup is at most n * Catalan numbers.*/

        /*
         * Credit: https://discuss.leetcode.com/topic/19901/a-recursive-java-solution-284-ms
         */
        public List<Integer> diffWaysToCompute(String input) {
            List<Integer> answer = new LinkedList<>();
            // 样例 1 中，观察本行执行后 len 的变化（节选）  5 → 1 → 3 → 1。
            int len = input.length();
            for (int i = 0; i < len; i++) {
                if (input.charAt(i) == '+' || input.charAt(i) == '-' || input.charAt(i) == '*') {
                    String part1 = input.substring(0, i);
                    String part2 = input.substring(i + 1);
                    List<Integer> answer1 = diffWaysToCompute(part1);
                    List<Integer> answer2 = diffWaysToCompute(part2);
                    for (int a1 : answer1) {
                        for (int a2 : answer2) {
                            int result = 0;
                            switch (input.charAt(i)) {
                                case '+':
                                    result = a1 + a2;
                                    break;
                                case '-':
                                    result = a1 - a2;
                                    break;
                                case '*':
                                    result = a1 * a2;
                                    break;
                                default:
                                    break;
                            }
                            answer.add(result);
                        }
                    }
                }
            }
            if (answer.size() == 0) {
                answer.add(Integer.valueOf(input));
            }
            return answer;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(241, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":241,\"name\":\"diffWaysToCompute\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"2-1-1\"],\"expected\":[0,2]},{\"inputs\":[\"2*3-4*5\"],\"expected\":[-34,-14,-10,-10,10]}]}";
}
