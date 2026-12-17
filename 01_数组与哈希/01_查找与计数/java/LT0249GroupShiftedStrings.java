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
 * LeetCode 249 · 移位字符串分组 / Group Shifted Strings · Medium
 * 配套笔记  ../LT_0249_数组与哈希_移位字符串分组.md
 * 哈希表：同一移位组的字符串，相邻字母差值序列相同。把每个串平移到以 a 开头，即可作为分组键。   哈希表按该规范串归类，最后输出各组。
 * 手算样例 2（参数列表 → 参考结果）  [["a"]] → [["a"]]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #739
 * https://leetcode.cn/problems/group-shifted-strings/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0249.Group%20Shifted%20Strings/README.md
 */
public class LT0249GroupShiftedStrings {
    public List<List<String>> groupStrings(String[] strings) {
        return new Method1.Solution().groupStrings(strings);
    }

    /**
     * 解法 1 · 哈希表
     * 同一移位组的字符串，相邻字母差值序列相同。把每个串平移到以 $a$ 开头，即可作为分组键。 哈希表按该规范串归类，最后输出各组。 我们用一个哈希表 $g$ 来存储每个字符串移位后且首位为 '`a`' 的字符串。即 $g[t]$ 表示所有字符串移位后字符串为 $t$ 的字符串集合。 我们遍历每个字符串，对于每个字符串，我们计算其移位后的字符串 $t$，然后将其加入到 $g[t]$ 中。 最后，我们将 $g$ 中的所有值取出来，即为答案。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有字符串的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0249.Group%20Shifted%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<String>> groupStrings(String[] strings) {
                // 同一移位组的字符串，相邻字母差值序列相同。把每个串平移到以 a 开头，即可作为分组键。 哈希表按该规范串归类，最后输出各组。
                Map<String, List<String>> g = new HashMap<>();
                for (String s : strings) {
                    char[] t = s.toCharArray();
                    // 样例 1 中，观察本行执行后 diff 的变化（节选）  0 → 1 → 0 → 23。
                    int diff = t[0] - 'a';
                    for (int i = 0; i < t.length; ++i) {
                        t[i] = (char) (t[i] - diff);
                        if (t[i] < 'a') {
                            t[i] += 26;
                        }
                    }
                    g.computeIfAbsent(new String(t), k -> new ArrayList<>()).add(s);
                }
                return new ArrayList<>(g.values());
            }
        }
    }


    /**
     * 解法 2 · Hashing
     * Two strings belong to the same shifting sequence if the relative differences between consecutive characters are identical. For example, "abc" and "xyz" both have differences of `+1` between each pair of adjacent letters. By computing these differences for each string and using them as a hash key, we can group all strings that share the same shifting pattern together. The key insight is that we normalize differences using mo…
     * 时间: O(N · K) 空间: O(N · K)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/group-shifted-strings.md
     */
    public static class Method2 {
        public static class Solution {
            String getHash(String s) {
                char[] chars = s.toCharArray();
                StringBuilder hashKey = new StringBuilder();

                for (int i = 1; i < chars.length; i++) {
                    hashKey.append((char) ((chars[i] - chars[i - 1] + 26) % 26 + 'a'));
                }

                return hashKey.toString();
            }

            public List<List<String>> groupStrings(String[] strings) {
                Map<String, List<String>> mapHashToList = new HashMap<>();

                // Create a hash_value (hashKey) for each string and append the string
                // to the list of hash values i.e. mapHashToList["cd"] = ["acf", "gil", "xzc"]
                for (String str : strings ) {
                    // 样例 1 中，观察本行执行后 hashKey 的变化（节选）  "bb" → "bb" → "ccb" → "bb"。
                    String hashKey = getHash(str);
                    if (mapHashToList.get(hashKey) == null) {
                        mapHashToList.put(hashKey, new ArrayList<>());
                    }
                    mapHashToList.get(hashKey).add(str);
                }

                // Iterate over the map, and add the values to groups
                List<List<String>> groups = new ArrayList<>();
                for (List<String> group : mapHashToList.values()) {
                    groups.add(group);
                }

                // Return a list of all of the grouped strings
                return groups;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(249, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":249,\"name\":\"groupStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"abc\",\"bcd\",\"acef\",\"xyz\",\"az\",\"ba\",\"a\",\"z\"]],\"expected\":[[\"acef\"],[\"a\",\"z\"],[\"abc\",\"bcd\",\"xyz\"],[\"az\",\"ba\"]]},{\"inputs\":[[\"a\"]],\"expected\":[[\"a\"]]}]}";
}
