package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1935 · 可以输入的最大单词数 / Maximum Number of Words You Can Type · Easy
 * 配套笔记  ../LT_1935_数组与哈希_可以输入的最大单词数.md
 * 手算样例 1（参数列表 → 参考结果）  ["hello world","ad"] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1522
 * https://leetcode.cn/problems/maximum-number-of-words-you-can-type/
 * 数组或哈希表、优化前
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1935.Maximum%20Number%20of%20Words%20You%20Can%20Type/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/250/a/1935.md
 */
public class LT1935MaximumNumberOfWordsYouCanType {
    public int canBeTypedWords(String text, String brokenLetters) {
        return new Method1.Solution().canBeTypedWords(text, brokenLetters);
    }

    public int canBeTypedWordsV2(String text, String brokenLetters) {
        return new Method2.Solution().canBeTypedWords(text, brokenLetters);
    }

    /**
     * 解法 1 · 数组或哈希表
     * 一个单词能打出，当且仅当它不含任何损坏字母。先把损坏字母放入集合，再对 $text$ 按空格分词。 对每个词检查全部字符均不在集合中，计数即可。字母表大小为常数，总时间与文本长度线性。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 text 的长度，而 ／\Sigma／ 是字母表的大小，本题中 ／\Sigma／=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1935.Maximum%20Number%20of%20Words%20You%20Can%20Type/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int canBeTypedWords(String text, String brokenLetters) {
                boolean[] s = new boolean[26];
                for (char c : brokenLetters.toCharArray()) {
                    s[c - 'a'] = true;
                }
                int ans = 0;
                for (String w : text.split(" ")) {
                    for (char c : w.toCharArray()) {
                        if (s[c - 'a']) {
                            --ans;
                            break;
                        }
                    }
                    ++ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 优化前
     * 把 $text$ 按照空格分割成单词。对于每个单词，如果单词中的所有字母都不在 $brokenLetters$ 中，那么把答案加一。
     * 时间复杂度：O(nm)，其中 n 是 text 的长度，m 是 brokenLetters 的长度。 空间复杂度：O(n) 或 O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/250/a/1935.md
     */
    public static class Method2 {
        public static class Solution {
            public int canBeTypedWords(String text, String brokenLetters) {
                int ans = 0;
                for (String word : text.split(" ")) {
                    if (!containsAny(word, brokenLetters)) {
                        ans++;
                    }
                }
                return ans;
            }

            private boolean containsAny(String word, String brokenLetters) {
                for (char c : word.toCharArray()) {
                    if (brokenLetters.indexOf(c) != -1) {
                        return true;
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 3 · 位集合实现
     * - 时间复杂度：$O(nm)$，其中 $n$ 是 $text$ 的长度，$m$ 是 $brokenLetters$ 的长度。 - 空间复杂度：$O(n)$ 或 $O(1)$。 把 $brokenLetters$ 视作一个字母集合，我们需要判断单词中的字母是否在这个集合中。 根据 从集合论到位运算，常见位运算技巧分类总结，集合可以用二进制数表示，集合的运算可以用位运算快速计算。
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/250/a/1935.md
     */
    public static class Method3 {
        public static class Solution {
            public int canBeTypedWords(String text, String brokenLetters) {
                int brokenMask = 0;
                for (char c : brokenLetters.toCharArray()) {
                    brokenMask |= 1 << (c - 'a'); // 把 c 加到集合中
                }

                int ans = 0;
                int ok = 1;
                for (char c : text.toCharArray()) {
                    if (c == ' ') { // 上一个单词遍历完毕
                        // 本轮对 ans 的贡献是 ok。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += ok;
                        ok = 1;
                    } else if ((brokenMask >> (c - 'a') & 1) > 0) { // c 在 brokenLetters 中
                        ok = 0;
                    }
                }
                ans += ok; // 最后一个单词
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1935, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1935,\"name\":\"canBeTypedWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"hello world\",\"ad\"],\"expected\":1},{\"inputs\":[\"leet code\",\"lt\"],\"expected\":1},{\"inputs\":[\"leet code\",\"e\"],\"expected\":0}]}";
}
