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
                    ++cnt[s.charAt(i) - 'a'];
                }
                StringBuilder ans = new StringBuilder();
                for (int i = 25, j = 24; i >= 0; --i) {
                    j = Math.min(j, i - 1);
                    while (true) {
                        for (int k = Math.min(cnt[i], repeatLimit); k > 0; --k) {
                            ans.append((char) ('a' + i));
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
     * 完整实现位于本题的 Java 文件。返回处 `return -1` 给出了这一版最终取值的位置。
     * 时间 O(／s／)，空间 O(／s／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2182.%20Construct%20String%20With%20Repeat%20Limit
     */
    public static class Method2 {
        public static class Solution {
          public String repeatLimitedString(String s, int repeatLimit) {
            StringBuilder sb = new StringBuilder();
            int[] count = new int[26];

            for (final char c : s.toCharArray())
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
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2182.java
     */
    public static class Method3 {
        public static class Solution {
        public String repeatLimitedString(String s, int repeatLimit) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            PriorityQueue<Count> heap = new PriorityQueue<Count>((a, b) -> b.c - a.c);
            for (char c : map.keySet()) {
                heap.offer(new Count(c, map.get(c)));
            }
            StringBuilder sb = new StringBuilder();
            while (!heap.isEmpty()) {
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                Count curr = heap.poll();
                int num = Math.min(curr.num, repeatLimit);
                while (num > 0) {
                    sb.append(curr.c);
                    num--;
                }
                if (curr.num > repeatLimit) {
                    Count newCount = new Count(curr.c, curr.num - repeatLimit);
                    if (!heap.isEmpty()) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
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
