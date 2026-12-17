package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.HashMap;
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
 * LeetCode 833 · 字符串中的查找与替换 / Find And Replace in String · Medium
 * 配套笔记  ../LT_0833_字符串专项_字符串中的查找与替换.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcd",[0,2],["a","cd"],["eee","ffff"]] → "eeebffff"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1768
 * https://leetcode.cn/problems/find-and-replace-in-string/
 * 模拟、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0833.Find%20And%20Replace%20in%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/833.%20Find%20And%20Replace%20in%20String
 */
public class LT0833FindAndReplaceInString {
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        return new Method1.Solution().findReplaceString(s, indices, sources, targets);
    }

    public String findReplaceStringV2(String s, int[] indices, String[] sources, String[] targets) {
        return new Method2.Solution().findReplaceString(s, indices, sources, targets);
    }

    /**
     * 解法 1 · 模拟
     * 多组替换同时生效，且只有 $source$ 与 $s$ 在给定下标精确匹配才替换。从左扫描时若立即改写，后续下标会错位。 先在原串下标上标记哪些位置匹配成功，再从左到右拼接：命中则写入 $target$ 并跳过 $source$ 长度，否则抄原字符。
     * 时间复杂度 O(L)，空间复杂度 O(n)。其中 L 是所有字符串的长度之和，而 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0833.Find%20And%20Replace%20in%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
                int n = s.length();
                var d = new int[n];
                Arrays.fill(d, -1);
                for (int k = 0; k < indices.length; ++k) {
                    int i = indices[k];
                    if (s.startsWith(sources[k], i)) {
                        d[i] = k;
                    }
                }
                var ans = new StringBuilder();
                for (int i = 0; i < n;) {
                    if (d[i] >= 0) {
                        ans.append(targets[d[i]]);
                        i += sources[d[i]].length();
                    } else {
                        ans.append(s.charAt(i++));
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(nlog n + n／s／), 其中 n = ／indices／，空间 O(n + ／s／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/833.%20Find%20And%20Replace%20in%20String
     */
    public static class Method2 {
        public static class Solution {
          public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
            record Operation(int index, String source, String target) {}
            Operation[] operations = new Operation[indices.length];

            for (int i = 0; i < indices.length; ++i)
              operations[i] = new Operation(indices[i], sources[i], targets[i]);

            Arrays.sort(operations, Comparator.comparing(Operation::index, Comparator.reverseOrder())
                                        .thenComparing(Operation::source, Comparator.reverseOrder())
                                        .thenComparing(Operation::target, Comparator.reverseOrder()));

            for (Operation op : operations)
              if (s.substring(op.index, Math.min(op.index + op.source.length(), s.length()))
                      .equals(op.source))
                s = s.substring(0, op.index) + op.target + s.substring(op.index + op.source.length());

            return s;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0833_find_and_replace_in_string/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
                StringBuilder sb = new StringBuilder();
                Map<Integer, Integer> stringIndexToKIndex = new HashMap<>();
                for (int i = 0; i < indices.length; ++i) {
                    // 1. 样例 1 中，观察本行执行后 stringIndexToKIndex 的变化（节选）  {0:0} → {0:0,2:1}。
                    stringIndexToKIndex.put(indices[i], i);
                }
                int indexIntoS = 0;
                // 2. 边界自测  令 indexIntoS 恰好等于 s.length()，不会进入循环体。若改变比较符号，最小反例是什么？
                while (indexIntoS < s.length()) {
                    if (stringIndexToKIndex.containsKey(indexIntoS)) {
                        String substringInSources = sources[stringIndexToKIndex.get(indexIntoS)];
                        if (indexIntoS + substringInSources.length() <= s.length()) {
                            String substringInS =
                                    s.substring(indexIntoS, indexIntoS + substringInSources.length());
                            if (substringInS.equals(substringInSources)) {
                                sb.append(targets[stringIndexToKIndex.get(indexIntoS)]);
                                indexIntoS += substringInS.length() - 1;
                            } else {
                                sb.append(s.charAt(indexIntoS));
                            }
                        } else {
                            sb.append(s.charAt(indexIntoS));
                        }
                    } else {
                        sb.append(s.charAt(indexIntoS));
                    }
                    indexIntoS++;
                }
                return sb.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(833, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":833,\"name\":\"findReplaceString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",[0,2],[\"a\",\"cd\"],[\"eee\",\"ffff\"]],\"expected\":\"eeebffff\"},{\"inputs\":[\"abcd\",[0,2],[\"ab\",\"ec\"],[\"eee\",\"ffff\"]],\"expected\":\"eeecd\"}]}";
}
