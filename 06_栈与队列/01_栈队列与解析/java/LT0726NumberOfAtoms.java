package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.Map;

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
 * LeetCode 726 · 原子的数量 / Number of Atoms · Hard
 * 配套笔记  ../LT_0726_栈与队列_原子的数量.md
 * 手算样例 1（参数列表 → 参考结果）  ["H2O"] → "H2O"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1119
 * https://leetcode.cn/problems/number-of-atoms/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0726.Number%20of%20Atoms/README.md
 */
public class LT0726NumberOfAtoms {
    public String countOfAtoms(String formula) {
        return new Method1.Solution().countOfAtoms(formula);
    }

    /**
     * 解法 1 · 括号计数栈解析化学式
     * 化学式含括号与下标，需要统计每种原子的个数并按名字排序输出。公式长度 $≤ 1000$，递归下降或栈都可以处理嵌套。 括号的倍数作用在整个子式上，从右往左扫描时，先遇到的下标可以立刻乘进当前倍数：遇 `)` 把当前倍数压栈并乘上下标，遇 `(` 再弹出恢复。 按此逆向累加：数字拼成 $freq$，元素名（含后续小写）计入 $freq×multiplier$。最后对键排序，个数为 $1$ 时省略数字。
     * 长度 n，A 种原子。括号出栈合并计数时最坏 O(nA)，最终排序 O(A log A) 次键比较。栈和表保守 O(nA)，另计字符串键成本。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0726.Number%20of%20Atoms/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String countOfAtoms(String formula) {
                Map<String, Integer> map = new HashMap<>();
                int[] stack = new int[1000];
                int top = 0, multiplier = 1, freq = 0;
                char[] c = formula.toCharArray();
                for (int i = c.length - 1; i >= 0; i--) {
                    if (c[i] >= 'a' && c[i] <= 'z') {
                        int end = i--;
                        while (i >= 0 && c[i] >= 'a' && c[i] <= 'z') i--;
                        String key = new String(c, i, end - i + 1);
                        // 1. 查 map 时，键 key 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        map.put(key, map.getOrDefault(key, 0) + Math.max(freq, 1) * multiplier);
                        freq = 0;
                    } else if (c[i] >= 'A' && c[i] <= 'Z') {
                        // 2. 样例 1 中，观察本行执行后 key 的变化（节选）  "O" → "H"。
                        String key = new String(c, i, 1);
                        map.put(key, map.getOrDefault(key, 0) + Math.max(freq, 1) * multiplier);
                        freq = 0;
                    } else if (c[i] >= '0' && c[i] <= '9') {
                        freq = c[i] - '0';
                        int p = 10;
                        while (i - 1 >= 0 && c[i - 1] >= '0' && c[i - 1] <= '9') {
                            freq += p * (c[--i] - '0');
                            p *= 10;
                        }
                    } else if (c[i] == ')') {
                        stack[top++] = multiplier;
                        multiplier *= Math.max(freq, 1);
                        freq = 0;
                    } else {
                        multiplier = stack[--top];
                    }
                }
                List<String> keys = new ArrayList<>(map.keySet());
                Collections.sort(keys);
                StringBuilder sb = new StringBuilder();
                for (String key : keys) {
                    sb.append(key);
                    int f = map.get(key);
                    if (f > 1) sb.append(f);
                }
                return sb.toString();
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/726.%20Number%20of%20Atoms
     */
    public static class Method2 {
        public static class Solution {
          public String countOfAtoms(String formula) {
            StringBuilder sb = new StringBuilder();
            Map<String, Integer> count = parse(formula);

            for (final String elem : count.keySet())
              sb.append(elem + (count.get(elem) == 1 ? "" : String.valueOf(count.get(elem))));

            return sb.toString();
          }

          private int i = 0;

          private Map<String, Integer> parse(String s) {
            Map<String, Integer> count = new TreeMap<>();

            // 1. 边界自测  令 i 恰好等于 s.length()，不会进入循环体。若改变比较符号，最小反例是什么？
            while (i < s.length())
              if (s.charAt(i) == '(') {
                ++i; // Skip '('
                for (Map.Entry<String, Integer> entry : parse(s).entrySet()) {
                  final String elem = entry.getKey();
                  final int freq = entry.getValue();
                  count.merge(elem, freq, Integer::sum);
                }
              } else if (s.charAt(i) == ')') {
                ++i; // Skip ')'
                final int num = getNum(s);
                for (final String elem : count.keySet()) {
                  final int freq = count.get(elem);
                  count.put(elem, freq * num);
                }
                return count; // Return back to the previous scope.
              } else {
                final String elem = getElem(s);
                final int num = getNum(s);
                // 2. 样例 1 中，观察本行执行后 count 的变化（节选）  {"H":2} → {"H":2,"O":1}。
                count.merge(elem, num, Integer::sum);
              }

            return count;
          }

          private String getElem(final String s) {
            final int elemStart = i++; // `s[elemStart]` is uppercased.
            while (i < s.length() && Character.isLowerCase(s.charAt(i)))
              ++i;
            return s.substring(elemStart, i);
          }

          private int getNum(final String s) {
            final int numStart = i;
            while (i < s.length() && Character.isDigit(s.charAt(i)))
              ++i;
            final String numString = s.substring(numStart, i);
            return numString.isEmpty() ? 1 : Integer.parseInt(numString);
          }
        }
    }


    /**
     * 解法 3 · 单调栈、哈希表、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0726_number_of_atoms/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings({"java:S135", "java:S1149"})
        public static class Solution {
            private boolean isLower(char c) {
                return c >= 97 && c <= 122;
            }

            private boolean isDigit(char c) {
                return c >= 48 && c <= 57;
            }

            public String countOfAtoms(String formula) {
                int product = 1;
                Stack<Integer> mlrStack = new Stack<>();
                Map<String, Integer> count = new HashMap<>();
                int i = formula.length() - 1;
                // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                while (i >= 0) {
                    char c = formula.charAt(i);
                    if (c == '(') {
                        product /= mlrStack.pop();
                        i--;
                        continue;
                    }
                    int rank = 1;
                    int mlr = 0;
                    while (isDigit(c)) {
                        mlr += rank * (c - 48);
                        rank *= 10;
                        c = formula.charAt(--i);
                    }
                    if (mlr == 0) {
                        ++mlr;
                    }
                    // 2. 样例 1 中，观察本行执行后 mlrStack 的变化（节选）  [1] → [2]。
                    mlrStack.push(mlr);
                    product *= mlr;
                    if (c == ')') {
                        i--;
                        continue;
                    }
                    StringBuilder atom = new StringBuilder();
                    while (isLower(c)) {
                        atom.insert(0, c);
                        c = formula.charAt(--i);
                    }
                    atom.insert(0, c);
                    String name = atom.toString();
                    // 3. 查 count 时，键 name 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(name, count.getOrDefault(name, 0) + product);
                    product /= mlrStack.pop();
                    i--;
                }
                List<String> atomList = new ArrayList<>(count.keySet());
                atomList.sort(Comparator.naturalOrder());
                StringBuilder res = new StringBuilder();
                for (String atom : atomList) {
                    res.append(atom);
                    if (count.get(atom) > 1) {
                        res.append(count.get(atom));
                    }
                }
                return res.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(726, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":726,\"name\":\"countOfAtoms\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"H2O\"],\"expected\":\"H2O\"},{\"inputs\":[\"Mg(OH)2\"],\"expected\":\"H2MgO2\"},{\"inputs\":[\"K4(ON(SO3)2)2\"],\"expected\":\"K4N2O14S4\"}]}";
}
