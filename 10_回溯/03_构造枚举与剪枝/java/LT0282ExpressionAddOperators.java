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
 * LeetCode 282 · 给表达式添加运算符 / Expression Add Operators · Hard
 * 配套笔记  ../LT_0282_回溯_给表达式添加运算符.md
 * 手算样例 1（参数列表 → 参考结果）  ["123",6] → ["1*2*3","1+2+3"]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #511
 * https://leetcode.cn/problems/expression-add-operators/
 * DFS
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/282.%20Expression%20Add%20Operators
 */
public class LT0282ExpressionAddOperators {
    public List<String> addOperators(String num, int target) {
        return new Method1.Solution().addOperators(num, target);
    }

    /**
     * 解法 1 · DFS
     * 时间 O(n4^{n - 1})，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/282.%20Expression%20Add%20Operators
     */
    public static class Method1 {
        public static class Solution {
          public List<String> addOperators(String num, int target) {
            List<String> ans = new ArrayList<>();
            dfs(num, target, 0, 0, 0, new StringBuilder(), ans);
            return ans;
          }

          private void dfs(String num, int target, int s, long prev, long eval, StringBuilder sb,
                           List<String> ans) {
            if (s == num.length()) {
              if (eval == target)
                ans.add(sb.toString());
              return;
            }

            for (int i = s; i < num.length(); ++i) {
              if (i > s && num.charAt(s) == '0')
                return;
              final long curr = Long.parseLong(num.substring(s, i + 1));
              final int length = sb.length();
              if (s == 0) { // the first number
                dfs(num, target, i + 1, curr, curr, sb.append(curr), ans);
                sb.setLength(length);
              } else {
                dfs(num, target, i + 1, curr, eval + curr, sb.append("+").append(curr), ans);
                sb.setLength(length);
                dfs(num, target, i + 1, -curr, eval - curr, sb.append("-").append(curr), ans);
                sb.setLength(length);
                dfs(num, target, i + 1, prev * curr, eval - prev + prev * curr, sb.append("*").append(curr),
                    ans);
                sb.setLength(length);
              }
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(282, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":282,\"name\":\"addOperators\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"123\",6],\"expected\":[\"1*2*3\",\"1+2+3\"]},{\"inputs\":[\"232\",8],\"expected\":[\"2*3+2\",\"2+3*2\"]},{\"inputs\":[\"3456237490\",9191],\"expected\":[]}]}";
}
