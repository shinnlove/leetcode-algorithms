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
 * LeetCode 3234 · 统计 1 显著的字符串的数量 / Count the Number of Substrings With Dominant Ones · Medium
 * 配套笔记  ../LT_3234_字符串专项_统计_1_显著的字符串的数量.md
 * 手算样例 1（参数列表 → 参考结果）  ["00011"] → 5
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #832
 * https://leetcode.cn/problems/count-the-number-of-substrings-with-dominant-ones/
 * 预处理 + 枚举、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3234.Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3234.%20Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones
 */
public class LT3234CountTheNumberOfSubstringsWithDominantOnes {
    public int numberOfSubstrings(String s) {
        return new Method1.Solution().numberOfSubstrings(s);
    }

    public int numberOfSubstringsV2(String s) {
        return new Method2.Solution().numberOfSubstrings(s);
    }

    /**
     * 解法 1 · 预处理 + 枚举
     * 子串需满足 $c_1≥ c_0^2$。 $n≤ 4× 10^4$，枚举两端再计数为平方。由不等式知 $c_0≤\sqrt{n}$，固定左端后只需跳着枚举接下来的若干个 $0$。 预处理 $nxt[i]$ 为 $i$ 起第一个 $0$ 的位置。对每个左端 $i$，沿 $0$ 的位置跳转并更新 $c_0$，在 $c_1$ 足够时把右端可滑动的长度计入。每起点至多 $O(\sqrt{n})$ 次跳跃。 根据题目描述，显著字符串满足 $cnt_1 ≥ cnt_0^2$，那么 $cnt_0$ 的最大值不超过 $\sqrt{n}$，其中 $n$ 是字符串的长度。因此我们可以枚举 $cnt_0$ 的值，然后计算满足条件的子字符串数量。 我们首先预处理字符串中每个位置开始的第一个 $0$ 的位置，存储在数组 $nxt$ 中，其中 $nxt[i]$ 表示从位置 $i$ 开始的第一个 $0$ 的位置，如果不存在则为 $n$。
     * 时间复杂度 O(n √{n})，空间复杂度 O(n)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3234.Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfSubstrings(String s) {
                // 子串需满足 c_1\ge c_0^2。 n\le 4\times 10^4，枚举两端再计数为平方。由不等式知 c_0\le\sqrt{n}，固定左端后只需跳着枚举接下来的若干个 0。 预处理 nxt[i] 为 i 起第一个 0 的位置。对每个左端 i，沿 0 的位置跳转并更新 c_0，在 c_1 足够时把右端可滑动的长度计入。每起点至多 O(\sqrt{n}) 次跳跃。
                int n = s.length();
                int[] nxt = new int[n + 1];
                nxt[n] = n;
                for (int i = n - 1; i >= 0; --i) {
                    nxt[i] = nxt[i + 1];
                    if (s.charAt(i) == '0') {
                        nxt[i] = i;
                    }
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 cnt0 的变化（节选）  1 → 1 → 1 → 0。
                    int cnt0 = s.charAt(i) == '0' ? 1 : 0;
                    int j = i;
                    while (j < n && 1L * cnt0 * cnt0 <= n) {
                        int cnt1 = nxt[j + 1] - i - cnt0;
                        if (cnt1 >= cnt0 * cnt0) {
                            ans += Math.min(nxt[j + 1] - j, cnt1 - cnt0 * cnt0 + 1);
                        }
                        j = nxt[j + 1];
                        ++cnt0;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 时间 O(n√{n})，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3234.%20Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfSubstrings(String s) {
            int ans = 0;

            // Iterate through all possible number of 0s.
            for (int zero = 0; zero + zero * zero <= s.length(); ++zero) {
              int lastInvalidPos = -1;
              int[] count = new int[2];
              for (int l = 0, r = 0; r < s.length(); ++r) {
                // count 以 s.charAt(r) - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[s.charAt(r) - '0'];
                // Try to shrink the window to maintain the "minimum" length of the
                // valid substring.
                for (; l < r; ++l)
                  if (s.charAt(l) == '0' && count[0] > zero) {
                    --count[0]; // Remove an extra '0'.
                    lastInvalidPos = l;
                  } else if (s.charAt(l) == '1' && count[1] - 1 >= zero * zero) {
                    --count[1]; // Remove an extra '1'.
                  } else {
                    break; // Cannot remove more characters.
                  }
                if (count[0] == zero && count[1] >= zero * zero)
                  // Add valid substrings ending in s[r] to the answer. They are
                  // s[lastInvalidPos + 1..r], s[lastInvalidPos + 2..r], ..., s[l..r].
                  ans += l - lastInvalidPos;
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3234, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3234,\"name\":\"numberOfSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"00011\"],\"expected\":5},{\"inputs\":[\"101101\"],\"expected\":16}]}";
}
