package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;
import java.util.ArrayList;
import java.util.Map;
import java.util.Collections;
import java.util.TreeMap;
import java.util.List;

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
 * LeetCode 2981 · 找出出现至少三次的最长特殊子字符串 I / Find Longest Special Substring That Occurs Thrice I · Medium
 * 配套笔记  ../LT_2981_滑动窗口_找出出现至少三次的最长特殊子字符串_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["aaaa"] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1099
 * https://leetcode.cn/problems/find-longest-special-substring-that-occurs-thrice-i/
 * 二分查找 + 滑动窗口计数、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2981.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2981.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I
 */
public class LT2981FindLongestSpecialSubstringThatOccursThriceI {
    public int maximumLength(String s) {
        return new Method1.Solution().maximumLength(s);
    }

    public int maximumLengthV2(String s) {
        return new Method2.Solution().maximumLength(s);
    }

    /**
     * 解法 1 · 二分查找 + 滑动窗口计数
     * 特殊子串由同一字符组成。长度 $x$ 可行则 $x-1$ 也可行，故二分 $x$。一段连续相同字符长度为 $L$ 时，其中长为 $x$ 的子串有 $max(0, L-x+1)$ 个，按字符累加后看是否达到 $3$。 $n ≤ 50$，二分再线性计数即可。
     * 时间复杂度 O((n + ／\Sigma／) log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 表示字符集的大小，本题中字符集为小写英文字母，因此 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2981.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String s;
            private int n;

            public int maximumLength(String s) {
                this.s = s;
                n = s.length();
                int l = 0, r = n;
                // 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                while (l < r) {
                    int mid = (l + r + 1) >> 1;
                    if (check(mid)) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l == 0 ? -1 : l;
            }

            private boolean check(int x) {
                int[] cnt = new int[26];
                for (int i = 0; i < n;) {
                    int j = i + 1;
                    while (j < n && s.charAt(j) == s.charAt(i)) {
                        j++;
                    }
                    int k = s.charAt(i) - 'a';
                    cnt[k] += Math.max(0, j - i - x + 1);
                    if (cnt[k] >= 3) {
                        return true;
                    }
                    i = j;
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(26n) = O(n)，空间 O(26n) = O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2981.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I
     */
    public static class Method2 {
        public static class Solution {
          public int maximumLength(String s) {
            final int n = s.length();
            int ans = -1;
            int runningLen = 0;
            char prevLetter = '@';
            // counts[i][j] := the frequency of ('a' + i) repeating j times
            int[][] counts = new int[26][n + 1];

            for (final char c : s.toCharArray())
              if (c == prevLetter) {
                // 1. counts 以 c - 'a'][++runningLen 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++counts[c - 'a'][++runningLen];
              } else {
                runningLen = 1;
                // 2. counts 以 c - 'a'][runningLen 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++counts[c - 'a'][runningLen];
                prevLetter = c;
              }

            for (int[] count : counts) {
              // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, getMaxFreq(count, n));
            }

            return ans;
          }

          // Returns the maximum frequency that occurs more than three times.
          private int getMaxFreq(int[] count, int maxFreq) {
            int times = 0;
            for (int freq = maxFreq; freq >= 1; --freq) {
              // 4. 样例 1 中，观察本行执行后 times 的变化（节选）  1 → 2 → 3 → 0。
              times += count[freq];
              if (times >= 3)
                return freq;
            }
            return -1;
          }
        }
    }


    /**
     * 解法 3 · 哈希表、排序、计数排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2981_find_longest_special_substring_that_occurs_thrice_i/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maximumLength(String s) {
                List<List<Integer>> buckets = new ArrayList<>();
                for (int i = 0; i < 26; i++) {
                    // 1. 样例 1 中，观察本行执行后 buckets 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    buckets.add(new ArrayList<>());
                }
                int cur = 1;
                for (int i = 1; i < s.length(); i++) {
                    if (s.charAt(i) != s.charAt(i - 1)) {
                        int index = s.charAt(i - 1) - 'a';
                        buckets.get(index).add(cur);
                        cur = 1;
                    } else {
                        cur++;
                    }
                }
                int endIndex = s.charAt(s.length() - 1) - 'a';
                buckets.get(endIndex).add(cur);
                int result = -1;
                for (List<Integer> bucket : buckets) {
                    // 2. result 是滚动维护的历史最大值。新候选 generate(bucket) 不能改进时保留原值。
                    result = Math.max(result, generate(bucket));
                }
                return result;
            }

            private int generate(List<Integer> list) {
                Collections.sort(list, Collections.reverseOrder());
                TreeMap<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());
                for (int i = 0; i < list.size() && i < 3; i++) {
                    int cur = list.get(i);
                    // 3. 查 map 时，键 cur 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    int num = map.getOrDefault(cur, 0);
                    map.put(cur, num + 1);
                    if (cur >= 2) {
                        // 4. 查 map 时，键 cur - 1 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        num = map.getOrDefault(cur - 1, 0);
                        map.put(cur - 1, num + 2);
                    }
                    if (cur >= 3) {
                        num = map.getOrDefault(cur - 2, 0);
                        map.put(cur - 2, num + 3);
                    }
                }
                for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                    if (entry.getValue() >= 3) {
                        return entry.getKey();
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2981, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2981,\"name\":\"maximumLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaaa\"],\"expected\":2},{\"inputs\":[\"abcdef\"],\"expected\":-1},{\"inputs\":[\"abcaba\"],\"expected\":1}]}";
}
