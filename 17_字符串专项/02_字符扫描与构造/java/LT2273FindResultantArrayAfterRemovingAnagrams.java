package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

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
 * LeetCode 2273 · 移除字母异位词后的结果数组 / Find Resultant Array After Removing Anagrams · Easy
 * 配套笔记  ../LT_2273_字符串专项_移除字母异位词后的结果数组.md
 * 手算样例 1（参数列表 → 参考结果）  [["abba","baba","bbaa","cd","cd"]] → ["abba","cd"]
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1363
 * https://leetcode.cn/problems/find-resultant-array-after-removing-anagrams/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2273.Find%20Resultant%20Array%20After%20Removing%20Anagrams/README.md
 */
public class LT2273FindResultantArrayAfterRemovingAnagrams {
    public List<String> removeAnagrams(String[] words) {
        return new Method1.Solution().removeAnagrams(words);
    }

    /**
     * 解法 1 · 模拟
     * 反复删除与前一个词互为字母异位词的词，直到相邻都不是。词数与词长都很小，一次从左到右保留「与答案末尾不是异位词」的词即可，因为删除不影响更早已经合法的相邻对。 先放入 $words[0]$，其后仅当 $check(s,t)$ 判定不是异位词时追加。 $check$ 用计数数组比较，长度不同则一定保留。
     * 时间复杂度 O(L)，空间复杂度 O(／\Sigma／)。其中 L 是数组 words 的长度，而 \Sigma 是字符集，这里是小写英文字母，所以 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2273.Find%20Resultant%20Array%20After%20Removing%20Anagrams/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> removeAnagrams(String[] words) {
                List<String> ans = new ArrayList<>();
                ans.add(words[0]);
                for (int i = 1; i < words.length; ++i) {
                    if (check(words[i - 1], words[i])) {
                        ans.add(words[i]);
                    }
                }
                return ans;
            }

            private boolean check(String s, String t) {
                if (s.length() != t.length()) {
                    return true;
                }
                int[] cnt = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    // cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i) - 'a'];
                }
                for (int i = 0; i < t.length(); ++i) {
                    if (--cnt[t.charAt(i) - 'a'] < 0) {
                        return true;
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 时间复杂度：O(nL) 或者 O(nLlog L)，其中 n 是 words 的长度，L≤ 10 是 words[i] 的最大长度。 空间复杂度：O(L)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/293/a/2273.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> removeAnagrams(String[] words) {
                char[] base = words[0].toCharArray();
                // 1. 直接重排 base 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(base);
                int k = 1;
                for (int i = 1; i < words.length; i++) {
                    char[] s = words[i].toCharArray();
                    // 2. 直接重排 s 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(s);
                    if (!Arrays.equals(s, base)) {
                        base = s;
                        words[k++] = words[i]; // 保留 words[i]
                    }
                }
                return Arrays.asList(Arrays.copyOf(words, k));
            }
        }
    }


    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2273.java
     */
    public static class Method3 {
        public static class Solution {
        public List<String> removeAnagrams(String[] words) {
            List<String> result = new ArrayList<>();
            result.add(words[0]);
            for (int i = 1; i < words.length; i++) {
                // 1. 样例 1 中，观察本行执行后 sorted0 的变化（节选）  "aabb" → "aabb" → "aabb" → "cd"。
                String sorted0 = sortWord(words[i - 1]);
                String sorted1 = sortWord(words[i]);
                if (!sorted0.equals(sorted1)) {
                    result.add(words[i]);
                }
            }
            return result;
        }

        private static String sortWord(String words) {
            char[] chars = words.toCharArray();
            // 2. 直接重排 chars 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(chars);
            return new String(chars);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2273, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2273,\"name\":\"removeAnagrams\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"abba\",\"baba\",\"bbaa\",\"cd\",\"cd\"]],\"expected\":[\"abba\",\"cd\"]},{\"inputs\":[[\"a\",\"b\",\"c\",\"d\",\"e\"]],\"expected\":[\"a\",\"b\",\"c\",\"d\",\"e\"]}]}";
}
