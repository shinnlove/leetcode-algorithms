package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 3163 · 压缩字符串 III / String Compression III · Medium
 * 配套笔记  ../LT_3163_字符串专项_压缩字符串_III.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcde"] → "1a1b1c1d1e"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #942
 * https://leetcode.cn/problems/string-compression-iii/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3163.String%20Compression%20III/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3163.%20String%20Compression%20III
 */
public class LT3163StringCompressionIII {
    public String compressedString(String word) {
        return new Method1.Solution().compressedString(word);
    }

    public String compressedStringV2(String word) {
        return new Method2.Solution().compressedString(word);
    }

    /**
     * 解法 1 · 双指针
     * 压缩规则是把连续相同字符写成次数（至多 $9$）加字符。手写下标容易在跨 $9$ 时出错。 `groupby` 已按字符分段，每段长度再按 $9$ 切开即可。 对每段 $k$ 反复取 $x=min(9,k)$ 追加 `str(x)+c`。一遍线性拼接。 我们可以利用双指针，统计每个字符的连续出现次数。假如当前字符 $c$ 连续出现了 $k$ 次，然后我们将 $k$ 划分成若干个 $x$，每个 $x$ 最大为 $9$，然后将 $x$ 和 $c$ 拼接起来，将每个 $x$ 和 $c$ 拼接起来到结果中。 最后返回结果即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 word 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3163.String%20Compression%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String compressedString(String word) {
                // 压缩规则是把连续相同字符写成次数（至多 9）加字符。手写下标容易在跨 9 时出错。 groupby 已按字符分段，每段长度再按 9 切开即可。 对每段 k 反复取 x=\min(9,k) 追加 str(x)+c。一遍线性拼接。
                StringBuilder ans = new StringBuilder();
                int n = word.length();
                for (int i = 0; i < n;) {
                    int j = i + 1;
                    while (j < n && word.charAt(j) == word.charAt(i)) {
                        ++j;
                    }
                    int k = j - i;
                    // 边界自测  令 k 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (k > 0) {
                        int x = Math.min(9, k);
                        ans.append(x).append(word.charAt(i));
                        k -= x;
                    }
                    i = j;
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3163.%20String%20Compression%20III
     */
    public static class Method2 {
        public static class Solution {
          public String compressedString(String word) {
            final int n = word.length();
            StringBuilder sb = new StringBuilder();

            for (int i = 0, j = 0; i < n; i = j) {
              int count = 0;
              while (j < n && word.charAt(j) == word.charAt(i) && count < 9) {
                ++j;
                ++count;
              }
              sb.append(String.valueOf(count)).append(word.charAt(i));
            }

            return sb.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3163, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3163,\"name\":\"compressedString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcde\"],\"expected\":\"1a1b1c1d1e\"},{\"inputs\":[\"aaaaaaaaaaaaaabb\"],\"expected\":\"9a5a2b\"}]}";
}
