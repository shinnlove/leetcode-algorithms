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
 * LeetCode 1189 · “气球” 的最大数量 / Maximum Number of Balloons · Easy
 * 配套笔记  ../LT_1189_数组与哈希_“气球”_的最大数量.md
 * 手算样例 1（参数列表 → 参考结果）  ["nlaebolko"] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #929
 * https://leetcode.cn/problems/maximum-number-of-balloons/
 * 计数、哈希表 - I、哈希表 - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1189.Maximum%20Number%20of%20Balloons/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-balloons.md
 */
public class LT1189MaximumNumberOfBalloons {
    public int maxNumberOfBalloons(String text) {
        return new Method1.Solution().maxNumberOfBalloons(text);
    }

    public int maxNumberOfBalloonsV2(String text) {
        return new Method2.Solution().maxNumberOfBalloons(text);
    }

    public int maxNumberOfBalloonsV3(String text) {
        return new Method3.Solution().maxNumberOfBalloons(text);
    }

    /**
     * 解法 1 · 计数
     * `balloon` 各字母需求为 $b,a,l× 2,o× 2,n$。统计 `text` 频次后把 $l$、 $o$ 折半，再在 $b,a,l,o,n$ 上取最小，即最多能拼出的单词数。不必反复从串中删除。 我们统计字符串 `text` 中每个字母出现的次数，然后将其中字母 `'o'` 和 `'l'` 的出现次数分别除以 2，这是因为单词 `balloon` 中字母 `'o'` 和 `'l'` 都出现了 2 次。 接着，我们遍历单词 `balon` 中的每个字母，统计每个字母在字符串 `text` 中出现的次数的最小值，这个最小值就是单词 `balloon` 在字符串 `text` 中出现的最大次数。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 text 的长度；而 C 为字符集大小，本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1189.Maximum%20Number%20of%20Balloons/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxNumberOfBalloons(String text) {
                int[] cnt = new int[26];
                for (int i = 0; i < text.length(); ++i) {
                    // 1. cnt 以 text.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[text.charAt(i) - 'a'];
                }
                cnt['l' - 'a'] >>= 1;
                cnt['o' - 'a'] >>= 1;
                int ans = 1 << 30;
                for (char c : "balon".toCharArray()) {
                    // 2. ans 是滚动维护的历史最小值。新候选 cnt[c - 'a'] 不能改进时保留原值。
                    ans = Math.min(ans, cnt[c - 'a']);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表 - I
     * To form the word "balloon", we need specific counts of each letter: one each of 'b', 'a', 'n', and two each of 'l' and 'o'. The number of times we can spell "balloon" is limited by whichever required letter runs out first. By counting all letters in the text and then dividing by the required amounts, we find how many complete words we can form.
     * 时间: O(n) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-balloons.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxNumberOfBalloons(String text) {
                Map<Character, Integer> countText = new HashMap<>();
                for (char c : text.toCharArray()) {
                    // 1. 查 countText 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    countText.put(c, countText.getOrDefault(c, 0) + 1);
                }

                Map<Character, Integer> balloon = new HashMap<>();
                for (char c : "balloon".toCharArray()) {
                    // 2. 查 balloon 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    balloon.put(c, balloon.getOrDefault(c, 0) + 1);
                }

                int res = text.length();
                for (char c : balloon.keySet()) {
                    res = Math.min(res, countText.getOrDefault(c, 0) / balloon.get(c));
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 哈希表 - II
     * We can optimize by only counting the five relevant characters ('b', 'a', 'l', 'o', 'n') instead of all 26 letters. After counting, we adjust for 'l' and 'o' by dividing their counts by 2 since each "balloon" requires two of each. The minimum count then gives our answer directly.
     * 时间: O(n) 空间: O(1) since balloon has 5 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-balloons.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxNumberOfBalloons(String text) {
                Map<Character, Integer> mp = new HashMap<>();
                for (char c : text.toCharArray()) {
                    if ("balon".indexOf(c) != -1) {
                        // 查 mp 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        mp.put(c, mp.getOrDefault(c, 0) + 1);
                    }
                }

                if (mp.size() < 5) {
                    return 0;
                }

                mp.put('l', mp.get('l') / 2);
                mp.put('o', mp.get('o') / 2);
                return Collections.min(mp.values());
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1189, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1189,\"name\":\"maxNumberOfBalloons\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"nlaebolko\"],\"expected\":1},{\"inputs\":[\"loonbalxballpoon\"],\"expected\":2},{\"inputs\":[\"leetcode\"],\"expected\":0}]}";
}
