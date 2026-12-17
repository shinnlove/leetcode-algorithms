package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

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
 * LeetCode 2182 · 构造限制重复的字符串 / Construct String With Repeat Limit · Medium
 * 配套笔记  ../LT_2182_贪心_构造限制重复的字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["cczazcc",3] → "zzcccac"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1896
 * https://leetcode.cn/problems/construct-string-with-repeat-limit/
 * 贪心、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2182.Construct%20String%20With%20Repeat%20Limit/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2182.%20Construct%20String%20With%20Repeat%20Limit
 */
public class LT2182ConstructStringWithRepeatLimit {
    public String repeatLimitedString(String s, int repeatLimit) {
        return new Method1.Solution().repeatLimitedString(s, repeatLimit);
    }

    public String repeatLimitedStringV2(String s, int repeatLimit) {
        return new Method2.Solution().repeatLimitedString(s, repeatLimit);
    }

    /**
     * 解法 1 · 贪心
     * 要用完尽可能多、字典序尽可能大的字符，且同一字符不能连续超过 $repeatLimit$ 次。应优先放当前剩余最多的最大字母，放满限额后再插入一个次大字母隔开。 计数 $26$ 个字母，从 `z` 向 `a` 扫描；指针 $j$ 指向严格更小且仍有剩余的字母。每次先放 $i$ 至多 $repeatLimit$ 个，若 $i$ 仍剩则夹一个 $j$。 $j$ 单调左移，总代价与串长及字母表成线性。
     * 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符集，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2182.Construct%20String%20With%20Repeat%20Limit/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String repeatLimitedString(String s, int repeatLimit) {
                int[] cnt = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    // 1. cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i) - 'a'];
                }
                StringBuilder ans = new StringBuilder();
                for (int i = 25, j = 24; i >= 0; --i) {
                    // 2. j 是滚动维护的历史最小值。新候选 i - 1 不能改进时保留原值。
                    j = Math.min(j, i - 1);
                    while (true) {
                        for (int k = Math.min(cnt[i], repeatLimit); k > 0; --k) {
                            ans.append((char) ('a' + i));
                            // 3. cnt 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                            --cnt[i];
                        }
                        if (cnt[i] == 0) {
                            break;
                        }
                        while (j >= 0 && cnt[j] == 0) {
                            --j;
                        }
                        if (j < 0) {
                            break;
                        }
                        ans.append((char) ('a' + j));
                        --cnt[j];
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(／s／)，空间 O(／s／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2182.%20Construct%20String%20With%20Repeat%20Limit
     */
    public static class Method2 {
        public static class Solution {
          public String repeatLimitedString(String s, int repeatLimit) {
            StringBuilder sb = new StringBuilder();
            int[] count = new int[26];

            for (final char c : s.toCharArray())
              // count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[c - 'a'];

            while (true) {
              final boolean addOne = !sb.isEmpty() && shouldAddOne(sb, count);
              final int i = getLargestChar(sb, count);
              if (i == -1)
                break;
              final int repeats = addOne ? 1 : Math.min(count[i], repeatLimit);
              sb.append(String.valueOf((char) ('a' + i)).repeat(repeats));
              count[i] -= repeats;
            }

            return sb.toString();
          }

          private boolean shouldAddOne(StringBuilder sb, int[] count) {
            for (int i = 25; i >= 0; --i)
              if (count[i] > 0)
                return sb.charAt(sb.length() - 1) == 'a' + i;
            return false;
          }

          private int getLargestChar(StringBuilder sb, int[] count) {
            for (int i = 25; i >= 0; --i)
              if (count[i] > 0 && (sb.isEmpty() || sb.charAt(sb.length() - 1) != 'a' + i))
                return i;
            return -1;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、哈希表、队列
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2182.java
     */
    public static class Method3 {
        public static class Solution {
        public String repeatLimitedString(String s, int repeatLimit) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                // 1. 查 map 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            PriorityQueue<Count> heap = new PriorityQueue<Count>((a, b) -> b.c - a.c);
            for (char c : map.keySet()) {
                heap.offer(new Count(c, map.get(c)));
            }
            StringBuilder sb = new StringBuilder();
            while (!heap.isEmpty()) {
                Count curr = heap.poll();
                // 2. 样例 1 中，观察本行执行后 num 的变化（节选）  2 → 3 → 1。
                int num = Math.min(curr.num, repeatLimit);
                while (num > 0) {
                    sb.append(curr.c);
                    num--;
                }
                if (curr.num > repeatLimit) {
                    Count newCount = new Count(curr.c, curr.num - repeatLimit);
                    if (!heap.isEmpty()) {
                        Count next = heap.poll();
                        sb.append(next.c);
                        if (next.num > 1) {
                            heap.offer(new Count(next.c, next.num - 1));
                        }
                    } else {
                        break;
                    }
                    heap.offer(newCount);
                }
            }
            return sb.toString();
        }

        public static class Count {
            char c;
            int num;

            public Count(char c, Integer integer) {
                this.c = c;
                this.num = integer;
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2182, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2182,\"name\":\"repeatLimitedString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"cczazcc\",3],\"expected\":\"zzcccac\"},{\"inputs\":[\"aababab\",2],\"expected\":\"bbabaa\"}]}";
}
