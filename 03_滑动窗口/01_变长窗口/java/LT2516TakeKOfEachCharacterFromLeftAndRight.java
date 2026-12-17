package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2516 · 每种字符至少取 K 个 / Take K of Each Character From Left and Right · Medium
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1291
 * https://leetcode.cn/problems/take-k-of-each-character-from-left-and-right/
 * 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2516.Take%20K%20of%20Each%20Character%20From%20Left%20and%20Right/README.md
 */
public class LT2516TakeKOfEachCharacterFromLeftAndRight {
    public int takeCharacters(String s, int k) {
        return new Method1.Solution().takeCharacters(s, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 每次只能从当前串的左端或右端取走一个字符，要使 $a,b,c$ 各至少取到 $k$ 个，并最小化取走次数。枚举左右各取多少在 $n≤ 10^5$ 下为平方级。 取走的是一段前缀加一段后缀，留下的是中间一个窗口。等价于在剩余字符中每种仍不少于 $k$ 的前提下最大化窗口。先统计全串频次，不足则无解；再滑动窗口扩大右端、在某种字符不足 $k$ 时收缩左端，最长合法窗口对应最少取走长度。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2516.Take%20K%20of%20Each%20Character%20From%20Left%20and%20Right/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int takeCharacters(String s, int k) {
                int[] cnt = new int[3];
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    ++cnt[s.charAt(i) - 'a'];
                }
                for (int x : cnt) {
                    if (x < k) {
                        return -1;
                    }
                }
                int mx = 0, j = 0;
                for (int i = 0; i < n; ++i) {
                    int c = s.charAt(i) - 'a';
                    --cnt[c];
                    while (cnt[c] < k) {
                        ++cnt[s.charAt(j++) - 'a'];
                    }
                    mx = Math.max(mx, i - j + 1);
                }
                return n - mx;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 代码使用字符排序键、字符编码表。 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2516.%20Take%20K%20of%20Each%20Character%20From%20Left%20and%20Right
     */
    public static class Method2 {
        public static class Solution {
          public int takeCharacters(String s, int k) {
            final int n = s.length();
            int ans = n;
            int[] count = new int[3];

            for (final char c : s.toCharArray())
              ++count[c - 'a'];

            if (count[0] < k || count[1] < k || count[2] < k)
              return -1;

            for (int l = 0, r = 0; r < n; ++r) {
              --count[s.charAt(r) - 'a'];
              while (count[s.charAt(r) - 'a'] < k)
                ++count[s.charAt(l++) - 'a'];
              ans = Math.min(ans, n - (r - l + 1));
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2516, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2516,\"name\":\"takeCharacters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aabaaaacaabc\",2],\"expected\":8},{\"inputs\":[\"a\",1],\"expected\":-1}]}";
}
