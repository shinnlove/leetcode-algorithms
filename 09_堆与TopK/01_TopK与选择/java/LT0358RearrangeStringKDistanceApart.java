package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 358 · K 距离间隔重排字符串 / Rearrange String k Distance Apart · Hard
 * 配套笔记  ../LT_0358_堆与TopK_K_距离间隔重排字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["aabbcc",3] → "abcabc"
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1356
 * https://leetcode.cn/problems/rearrange-string-k-distance-apart/
 * 贪心 + 哈希表 + 优先队列（大根堆）、贪心、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0358.Rearrange%20String%20k%20Distance%20Apart/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-string-k-distance-apart.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/358.%20Rearrange%20String%20k%20Distance%20Apart
 */
public class LT0358RearrangeStringKDistanceApart {
    public String rearrangeString(String s, int k) {
        return new Method1.Solution().rearrangeString(s, k);
    }

    public String rearrangeStringV2(String s, int k) {
        return new Method2.Solution().rearrangeString(s, k);
    }

    public String rearrangeStringV3(String s, int k) {
        return new Method3.Solution().rearrangeString(s, k);
    }

    /**
     * 解法 1 · 贪心 + 哈希表 + 优先队列（大根堆）
     * 重排使相同字母间距至少为 $k$。若间隔不够则无解。应优先消耗频次高的字母，并用冷却队列保证间距。 大根堆按剩余次数取字母，写入后再放入长度为 $k$ 的冷却队列；队满则把仍有剩余的字母压回堆。若堆空而字符串未写完，说明冷却无法排开，返回空串。
     * 时间复杂度 O(n log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0358.Rearrange%20String%20k%20Distance%20Apart/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String rearrangeString(String s, int k) {
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[c - 'a'];
                }
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
                for (int i = 0; i < cnt.length; ++i) {
                    if (cnt[i] > 0) {
                        pq.offer(new int[] {cnt[i], i});
                    }
                }
                Deque<int[]> q = new ArrayDeque<>();
                StringBuilder ans = new StringBuilder();
                while (!pq.isEmpty()) {
                    var p = pq.poll();
                    // 2. p 以 0 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    p[0] -= 1;
                    ans.append((char) ('a' + p[1]));
                    q.offerLast(p);
                    if (q.size() >= k) {
                        // 3. 样例 1 中，观察本行执行后 p 的变化（节选）  [1,0] → [1,2] → [1,1] → [0,0]。
                        p = q.pollFirst();
                        if (p[0] > 0) {
                            pq.offer(p);
                        }
                    }
                }
                return ans.length() < s.length() ? "" : ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 贪心
     * Instead of simulating character placement one by one, we can think of the problem in terms of segments. If the maximum frequency of any character is `maxFreq`, we need at least `maxFreq` segments. Characters with the highest frequency must appear in every segment, while those with lower frequencies can be distributed across fewer segments. The idea is to first place all high-frequency characters (those appearing `maxFreq` o…
     * 时间: O(N) 空间: O(K)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-string-k-distance-apart.md
     */
    public static class Method2 {
        public static class Solution {
            public String rearrangeString(String s, int k) {
                Map<Character, Integer> freqs = new HashMap<>();
                int maxFreq = 0;
                // Store the frequency, and find the highest frequency.
                for (char c : s.toCharArray()) {
                    // 1. 查 freqs 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    freqs.put(c, freqs.getOrDefault(c, 0) + 1);
                    maxFreq = Math.max(maxFreq, freqs.get(c));
                }

                Set<Character> mostChars = new HashSet<>();
                Set<Character> secondChars = new HashSet<>();
                // Store all the characters with the highest and second-highest frequency - 1.
                for (char c: freqs.keySet()) {
                    if (freqs.get(c) == maxFreq) {
                        // 2. 样例 1 中，观察本行执行后 mostChars 的变化（节选）  [a] → [a,b] → [a,b,c]。
                        mostChars.add(c);
                    } else if (freqs.get(c) == maxFreq - 1) {
                        secondChars.add(c);
                    }
                }

                // Create maxFreq number of different strings.
                StringBuilder[] segments = new StringBuilder[maxFreq];
                // Insert one instance of characters with frequency maxFreq & maxFreq - 1 in each segment.
                for (int i = 0; i < maxFreq; i++) {
                    segments[i] = new StringBuilder();

                    for (char c: mostChars) {
                        segments[i].append(c);
                    }

                    // Skip the last segment as the frequency is only maxFreq - 1.
                    if (i < maxFreq - 1) {
                        for (char c: secondChars) {
                            segments[i].append(c);
                        }
                    }
                }

                int segmentId = 0;
                // Iterate over the remaining characters, and for each, distribute the instances over the segments.
                for (char c: freqs.keySet()) {
                    // Skip characters with maxFreq or maxFreq - 1
                    // frequency as they have already been inserted.
                    if (mostChars.contains(c) || secondChars.contains(c)) {
                        continue;
                    }

                    // Distribute the instances of these characters over the segments in a round-robin manner.
                    for (int freq = freqs.get(c); freq > 0; freq--) {
                        segments[segmentId].append(c);
                        segmentId = (segmentId + 1) % (maxFreq - 1);
                    }
                }

                // Each segment except the last should have exactly K elements; else, return "".
                for (int i = 0; i < maxFreq - 1; i++) {
                    if (segments[i].length() < k) {
                        return "";
                    }
                }

                // Join all the segments and return them.
                return String.join("", segments);
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
     * 时间 O(26n) = O(n)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/358.%20Rearrange%20String%20k%20Distance%20Apart
     */
    public static class Method3 {
        public static class Solution {
          public String rearrangeString(String s, int k) {
            final int n = s.length();
            StringBuilder sb = new StringBuilder();
            int[] count = new int[26];
            // valid[i] := the leftmost index character i can appear
            int[] valid = new int[26];

            for (final char c : s.toCharArray())
              // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[c - 'a'];

            for (int i = 0; i < n; ++i) {
              final char c = getBestLetter(count, valid, i);
              if (c == '*')
                return "";
              sb.append(c);
              // 2. count 以 c - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
              --count[c - 'a'];
              valid[c - 'a'] = i + k;
            }

            return sb.toString();
          }

          // Returns the valid letter that has the most count.
          private char getBestLetter(int[] count, int[] valid, int index) {
            int maxCount = -1;
            char bestLetter = '*';

            for (char c = 'a'; c <= 'z'; ++c)
              if (count[c - 'a'] > 0 && count[c - 'a'] > maxCount && index >= valid[c - 'a']) {
                // 3. 样例 1 中，观察本行执行后 bestLetter 的变化（节选）  a → b → c → a。
                bestLetter = c;
                maxCount = count[c - 'a'];
              }

            return bestLetter;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(358, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":358,\"name\":\"rearrangeString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aabbcc\",3],\"expected\":\"abcabc\"},{\"inputs\":[\"aaabc\",3],\"expected\":\"\"},{\"inputs\":[\"aaadbbcc\",2],\"expected\":\"abacabcd\"}]}";
}
