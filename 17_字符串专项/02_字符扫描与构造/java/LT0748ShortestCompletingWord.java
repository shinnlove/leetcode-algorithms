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
 * LeetCode 748 · 最短补全词 / Shortest Completing Word · Easy
 * 配套笔记  ../LT_0748_字符串专项_最短补全词.md
 * 手算样例 1（参数列表 → 参考结果）  ["1s3 PSt",["step","steps","stripe","stepple"]] → "steps"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1976
 * https://leetcode.cn/problems/shortest-completing-word/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0748.Shortest%20Completing%20Word/README.md
 */
public class LT0748ShortestCompletingWord {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        return new Method1.Solution().shortestCompletingWord(licensePlate, words);
    }

    /**
     * 解法 1 · 计数
     * 单词需覆盖车牌中的字母（忽略大小写与非字母），并在满足条件者中取最短、先出现的。词数 $1000$、词长短，计数比较即可。 先统计车牌字母频次，再扫单词：更长或同样长的跳过（以保留更早的最短词），再用计数判断是否覆盖。 字母表大小为 $26$，单次判断线性于词长。
     * 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是数组 words 的长度，而 \Sigma 是字符集，这里字符集为所有小写字母，因此 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0748.Shortest%20Completing%20Word/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String shortestCompletingWord(String licensePlate, String[] words) {
                int[] cnt = new int[26];
                for (int i = 0; i < licensePlate.length(); ++i) {
                    char c = licensePlate.charAt(i);
                    if (Character.isLetter(c)) {
                        cnt[Character.toLowerCase(c) - 'a']++;
                    }
                }
                String ans = "";
                for (String w : words) {
                    if (!ans.isEmpty() && w.length() >= ans.length()) {
                        continue;
                    }
                    int[] t = new int[26];
                    for (int i = 0; i < w.length(); ++i) {
                        // t 以 w.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        t[w.charAt(i) - 'a']++;
                    }
                    boolean ok = true;
                    for (int i = 0; i < 26; ++i) {
                        if (t[i] < cnt[i]) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        ans = w;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 时间 O(\Sigma ／words[i]／)，空间 O(26)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/748.%20Shortest%20Completing%20Word
     */
    public static class Method2 {
        public static class Solution {
          public String shortestCompletingWord(String licensePlate, String[] words) {
            String ans = "****************";
            int[] count = new int[26];

            for (char c : licensePlate.toCharArray())
              if (Character.isLetter(c))
                ++count[Character.toLowerCase(c) - 'a'];

            for (final String word : words)
              if (word.length() < ans.length() && isComplete(count, getCount(word)))
                ans = word;

            return ans;
          }

          // Returns true if c1 is a subset of c2.
          private boolean isComplete(int[] c1, int[] c2) {
            for (int i = 0; i < 26; ++i)
              if (c1[i] > c2[i])
                return false;
            return true;
          }

          private int[] getCount(final String word) {
            int[] count = new int[26];
            for (final char c : word.toCharArray())
              // count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[c - 'a'];
            return count;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(748, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":748,\"name\":\"shortestCompletingWord\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1s3 PSt\",[\"step\",\"steps\",\"stripe\",\"stepple\"]],\"expected\":\"steps\"},{\"inputs\":[\"1s3 456\",[\"looks\",\"pest\",\"stew\",\"show\"]],\"expected\":\"pest\"}]}";
}
