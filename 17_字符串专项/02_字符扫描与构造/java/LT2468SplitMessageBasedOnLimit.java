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
 * LeetCode 2468 · 根据限制分割消息 / Split Message Based on Limit · Hard
 * 配套笔记  ../LT_2468_字符串专项_根据限制分割消息.md
 * 手算样例 2（参数列表 → 参考结果）  ["short message",15] → ["short mess<1/2>","age<2/2>"]
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1928
 * https://leetcode.cn/problems/split-message-based-on-limit/
 * 枚举分段数量 + 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2468.Split%20Message%20Based%20on%20Limit/README.md
 */
public class LT2468SplitMessageBasedOnLimit {
    public String[] splitMessage(String message, int limit) {
        return new Method1.Solution().splitMessage(message, limit);
    }

    /**
     * 解法 1 · 枚举分段数量 + 模拟
     * 每段带后缀 $<j/k>$，总长度上限 $limit$。 $n ≤ 10^4$，从 $k=1$ 枚举段数：所有下标数字、总段数字与三个符号的长度可 $O(1)$ 累加。剩余容量 $≥ n$ 时按 $limit$ 切正文并接上后缀。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为字符串 message 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2468.Split%20Message%20Based%20on%20Limit/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String[] splitMessage(String message, int limit) {
                int n = message.length();
                int sa = 0;
                String[] ans = new String[0];
                for (int k = 1; k <= n; ++k) {
                    int lk = (k + "").length();
                    // 样例 1 中，观察本行执行后 sa 的变化（节选）  1 → 2 → 3 → 4。
                    sa += lk;
                    int sb = lk * k;
                    int sc = 3 * k;
                    if (limit * k - (sa + sb + sc) >= n) {
                        int i = 0;
                        ans = new String[k];
                        for (int j = 1; j <= k; ++j) {
                            String tail = String.format("<%d/%d>", j, k);
                            String t = message.substring(i, Math.min(n, i + limit - tail.length())) + tail;
                            ans[j - 1] = t;
                            i += limit - tail.length();
                        }
                        break;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2468.%20Split%20Message%20Based%20on%20Limit
     */
    public static class Method2 {
        public static class Solution {
          public String[] splitMessage(String message, int limit) {
            final int MESSAGE_LENGTH = message.length();
            int b = 1;
            // the total length of a: initialized with the length of "1"
            int aLength = sz(1);

            // the total length of b := b * sz(b)
            // The total length of "</>" := b * 3
            while (b * limit < b * (sz(b) + 3) + aLength + MESSAGE_LENGTH) {
              // If the length of the last suffix "<b/b>" := sz(b) * 2 + 3 >= limit,
              // then it's impossible that the length of "*<b/b>" <= limit.
              if (sz(b) * 2 + 3 >= limit)
                return new String[] {};
              // 样例 1 中，观察本行执行后 aLength 的变化（节选）  2 → 3 → 4 → 5。
              aLength += sz(++b);
            }

            String[] ans = new String[b];

            for (int i = 0, a = 1; a <= b; ++a) {
              // the length of "<a/b>" := sz(a) + sz(b) + 3
              final int j = limit - (sz(a) + sz(b) + 3);
              ans[a - 1] = message.substring(i, Math.min(message.length(), i + j)) + "<" +
                           String.valueOf(a) + "/" + String.valueOf(b) + ">";
              i += j;
            }

            return ans;
          }

          private int sz(int num) {
            return String.valueOf(num).length();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2468, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2468,\"name\":\"splitMessage\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"this is really a very awesome message\",9],\"expected\":[\"thi<1/14>\",\"s i<2/14>\",\"s r<3/14>\",\"eal<4/14>\",\"ly <5/14>\",\"a v<6/14>\",\"ery<7/14>\",\" aw<8/14>\",\"eso<9/14>\",\"me<10/14>\",\" m<11/14>\",\"es<12/14>\",\"sa<13/14>\",\"ge<14/14>\"]},{\"inputs\":[\"short message\",15],\"expected\":[\"short mess<1/2>\",\"age<2/2>\"]}]}";
}
