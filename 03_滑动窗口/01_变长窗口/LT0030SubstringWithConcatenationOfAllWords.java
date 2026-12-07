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
 * LeetCode 30 · 串联所有单词的子串 / Substring with Concatenation of All Words · Hard
 * 03_滑动窗口 / 01_变长窗口 · 全局 #174
 * https://leetcode.cn/problems/substring-with-concatenation-of-all-words/
 * 哈希表 + 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0030.Substring%20with%20Concatenation%20of%20All%20Words/README.md
 */
public class LT0030SubstringWithConcatenationOfAllWords {
    public List<Integer> findSubstring(String s, String[] words) {
        return new Method1.Solution().findSubstring(s, words);
    }

    /**
     * 解法 1 · 哈希表 + 滑动窗口
     * 串联子串的长度固定为 $n· k$。若枚举 $s$ 的每个起点再判断该窗口是否为 $words$ 的某个排列，每个窗口还需切成 $n$ 段，时间约为 $O(mnk)$。在 $m ≤ 10^4$、 $n ≤ 5000$、 $k ≤ 30$ 的范围下无法通过。 单词等长，合法窗口的起点必然落在模 $k$ 的同一剩余类中，且相邻窗口只相差一个单词。因此词频可以用哈希表沿窗口差分维护，而不必每个起点重新统计。对齐方式只有 $k$ 种。 为此对每个余数 $i \in [0, k)$ 维护一个滑动窗口：右端每次纳入一个长为 $k$ 的词；词不在 $cnt$ 中则整窗作废；某词次数过多则收缩左端；窗口恰好含 $n$ 个词时记下左端。每个字符进出窗口常数次，总时间 $O(mk)$。 我们用哈希表 $cnt$ 统计 $words$ 中每个单词出现的次数，用哈希表 $cnt1$ 统计当前滑动窗口中每个单词出现的次数。
     * 时间复杂度 O(mk)，空间复杂度 O(nk)。其中 m 和 n 分别是字符串 s 和字符串数组 words 的长度，而 k 是字符串数组 words 中单词的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0030.Substring%20with%20Concatenation%20of%20All%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findSubstring(String s, String[] words) {
                // 串联子串的长度固定为 n\cdot k。若枚举 s 的每个起点再判断该窗口是否为 words 的某个排列，每个窗口还需切成 n 段，时间约为 O(mnk)。在 m \le 10^4、 n \le 5000、 k \le 30 的范围下无法通过。 单词等长，合法窗口的起点必然落在模 k 的同一剩余类中，且相邻窗口只相差一个单词。因此词频可以用哈希表沿窗口差分维护，而不必每个起点重新统计。对齐方式只有 k 种。 为此对每个余数 i \in [0, k) 维护一个滑动窗口：右端每次纳入一个长为 k 的词；词不在 cnt 中则整窗作废；某词次数过多则收缩左端；窗口恰好含 n 个词时记下左端。每个字符进出窗口常数次，总时间 O(mk)。
                Map<String, Integer> cnt = new HashMap<>();
                for (String w : words) {
                    cnt.merge(w, 1, Integer::sum);
                }
                List<Integer> ans = new ArrayList<>();
                int m = s.length(), n = words.length, k = words[0].length();
                for (int i = 0; i < k; ++i) {
                    int l = i, r = i;
                    Map<String, Integer> cnt1 = new HashMap<>();
                    while (r + k <= m) {
                        String t = s.substring(r, r + k);
                        r += k;
                        if (!cnt.containsKey(t)) {
                            cnt1.clear();
                            l = r;
                            continue;
                        }
                        cnt1.merge(t, 1, Integer::sum);
                        while (cnt1.get(t) > cnt.get(t)) {
                            String w = s.substring(l, l + k);
                            if (cnt1.merge(w, -1, Integer::sum) == 0) {
                                cnt1.remove(w);
                            }
                            l += k;
                        }
                        if (r - l == n * k) {
                            ans.add(l);
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(30, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":30,\"name\":\"findSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"barfoothefoobarman\",[\"foo\",\"bar\"]],\"expected\":[0,9]},{\"inputs\":[\"wordgoodgoodgoodbestword\",[\"word\",\"good\",\"best\",\"word\"]],\"expected\":[]},{\"inputs\":[\"barfoofoobarthefoobarman\",[\"bar\",\"foo\",\"the\"]],\"expected\":[6,9,12]},{\"inputs\":[\"wordgoodgoodgoodbestword\",[\"word\",\"good\",\"best\",\"good\"]],\"expected\":[8]}]}";
}
