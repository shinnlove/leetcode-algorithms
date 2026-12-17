package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 49 · 字母异位词分组 / Group Anagrams · Medium
 * 配套笔记  ../LT_0049_数组与哈希_字母异位词分组.md
 * 手算样例 1（参数列表 → 参考结果）  [["eat","tea","tan","ate","nat","bat"]] → [["bat"],["nat","tan"],["ate","eat","tea"]]
 * 自测  eat 与 tea 有相同字符及重数。仅比较字符集合会把 abb 与 aab 误分到同组。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #17
 * https://leetcode.cn/problems/group-anagrams/
 * 哈希表、计数、全局排序后按相邻键分组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0049.Group%20Anagrams/README.md
 * 本版依据题面条件独立编写
 */
public class LT0049GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        return new Method1.Solution().groupAnagrams(strs);
    }

    public List<List<String>> groupAnagramsV2(String[] strs) {
        return new Method2.Solution().groupAnagrams(strs);
    }

    public List<List<String>> groupAnagramsV3(String[] words) {
        return new Method3.Solution().groupAnagrams(words);
    }

    /**
     * 解法 1 · 哈希表
     * 若两两判断是否字母异位，即使对每个串先排序再比较，时间仍为 $O(n^2k log k)$。 $n ≤ 10^4$、 $k ≤ 100$，平方比较容易超时。 一组异位词排序后得到同一个串，该串可以作为分组的键，不必再成对比较。 因此以排序后的字符串为键、原串列表为值，扫一遍放入哈希表。同一键自然聚到一起。 1. 遍历字符串，对每个字符串按照字符字典序排序，得到一个新的字符串。 2. 以新字符串为 `key`，`[str]` 为 `value`，存入哈希表当中（`HashMap<String, List<String>>`）。 3. 后续遍历得到相同 `key` 时，将其加入到对应的 `value` 当中即可。
     * 时间复杂度 O(nk log k)。其中 n 和 k 分别是字符串数组的长度和字符串的最大长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0049.Group%20Anagrams/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<String>> groupAnagrams(String[] strs) {
                // 若两两判断是否字母异位，即使对每个串先排序再比较，时间仍为 O(n^2k \log k)。 n \le 10^4、 k \le 100，平方比较容易超时。 一组异位词排序后得到同一个串，该串可以作为分组的键，不必再成对比较。 因此以排序后的字符串为键、原串列表为值，扫一遍放入哈希表。同一键自然聚到一起。
                Map<String, List<String>> d = new HashMap<>();
                for (String s : strs) {
                    char[] t = s.toCharArray();
                    // 将异位词映射到同一份排序后的字符序列，组中仍保留原单词。
                    Arrays.sort(t);
                    String k = String.valueOf(t);
                    d.computeIfAbsent(k, key -> new ArrayList<>()).add(s);
                }
                return new ArrayList<>(d.values());
            }
        }
    }

    /**
     * 解法 2 · 计数
     * 方法一对每个串排序，单串 $O(k log k)$。字母只有 $26$ 个小写， $k ≤ 100$，排序中的对数因子可以省去。 缺的是更便宜的键。统计每个字母出现次数，以长度为 $26$ 的计数元组作为键，哈希分组方式不变，单串处理变为线性。 我们也可以将方法一中的排序部分改为计数，也就是说，将每个字符串 $s$ 中的字符以及出现的次数作为 `key`，将字符串 $s$ 作为 `value` 存入哈希表当中。
     * 时间复杂度 O(n(k + C))。其中 n 和 k 分别是字符串数组的长度和字符串的最大长度，而 C 是字符集的大小，本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0049.Group%20Anagrams/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<String>> groupAnagrams(String[] strs) {
                // 方法一对每个串排序，单串 O(k \log k)。字母只有 26 个小写， k \le 100，排序中的对数因子可以省去。 缺的是更便宜的键。统计每个字母出现次数，以长度为 26 的计数元组作为键，哈希分组方式不变，单串处理变为线性。
                Map<String, List<String>> d = new HashMap<>();
                for (String s : strs) {
                    int[] cnt = new int[26];
                    for (int i = 0; i < s.length(); ++i) {
                        // 1. cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt[s.charAt(i) - 'a'];
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 26; ++i) {
                        if (cnt[i] > 0) {
                            sb.append((char) ('a' + i)).append(cnt[i]);
                        }
                    }
                    String k = sb.toString();
                    // 2. 只有第一次遇到键 k 才创建并写入 d，后续操作都复用同一份值。
                    d.computeIfAbsent(k, key -> new ArrayList<>()).add(s);
                }
                return new ArrayList<>(d.values());
            }
        }
    }

    /**
     * 解法 3 · 全局排序后按相邻键分组
     * 每个单词生成排序字符键。将所有记录按键全局排序，相同键必然相邻；一遍扫描按键的变化开启下一组。
     * n 个长度至多 k 的字符串，生成键 O(nk log k)，比较排序最坏 O(nk log n)，空间 O(nk)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            public List<List<String>> groupAnagrams(String[] words){
                String[][] records=new String[words.length][2];
                for(int i=0;i<words.length;i++){char[] a=words[i].toCharArray();Arrays.sort(a);records[i]=new String[]{new String(a),words[i]};}
                Arrays.sort(records,Comparator.comparing(a->a[0]));
                List<List<String>> out=new ArrayList<>();String previous=null;
                for(String[] r:records){if(!r[0].equals(previous)){out.add(new ArrayList<>());previous=r[0];}out.get(out.size()-1).add(r[1]);}
                return out;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(49, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":49,\"name\":\"groupAnagrams\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"eat\",\"tea\",\"tan\",\"ate\",\"nat\",\"bat\"]],\"expected\":[[\"bat\"],[\"nat\",\"tan\"],[\"ate\",\"eat\",\"tea\"]]},{\"inputs\":[[\"\"]],\"expected\":[[\"\"]]},{\"inputs\":[[\"a\"]],\"expected\":[[\"a\"]]}]}";
}
