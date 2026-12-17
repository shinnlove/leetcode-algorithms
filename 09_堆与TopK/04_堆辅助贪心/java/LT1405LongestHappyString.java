package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;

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
 * LeetCode 1405 · 最长快乐字符串 / Longest Happy String · Medium
 * 配套笔记  ../LT_1405_堆与TopK_最长快乐字符串.md
 * 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。
 * 手算样例 1（参数列表 → 参考结果）  [1,1,7] → "ccaccbcc"
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #1039
 * https://leetcode.cn/problems/longest-happy-string/
 * 贪心 + 优先队列、贪心 (递归)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1405.Longest%20Happy%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-happy-string.md
 */
public class LT1405LongestHappyString {
    public String longestDiverseString(int a, int b, int c) {
        return new Method1.Solution().longestDiverseString(a, b, c);
    }

    public String longestDiverseStringV2(int a, int b, int c) {
        return new Method2.Solution().longestDiverseString(a, b, c);
    }

    /**
     * 解法 1 · 贪心 + 优先队列
     * 每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。 贪心，优先选择剩余最多的字符，通过优先队列或排序，确保每次选到的字符都是剩余最多的（为了避免出现连续 3 个一样的字符，一些情况需要选择剩余第二多的字符）。
     * 总字符数N=a+b+c，堆最多3项，时间O(N)，辅助空间O(1)，输出O(N)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1405.Longest%20Happy%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String longestDiverseString(int a, int b, int c) {
                // 每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。
                Queue<int[]> pq = new PriorityQueue<>((x, y) -> y[1] - x[1]);
                if (a > 0) {
                    pq.offer(new int[] {'a', a});
                }
                if (b > 0) {
                    pq.offer(new int[] {'b', b});
                }
                if (c > 0) {
                    pq.offer(new int[] {'c', c});
                }

                StringBuilder sb = new StringBuilder();
                while (pq.size() > 0) {
                    int[] cur = pq.poll();
                    int n = sb.length();
                    if (n >= 2 && sb.codePointAt(n - 1) == cur[0] && sb.codePointAt(n - 2) == cur[0]) {
                        if (pq.size() == 0) {
                            break;
                        }
                        int[] next = pq.poll();
                        sb.append((char) next[0]);
                        if (next[1] > 1) {
                            // 1. next 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                            next[1]--;
                            pq.offer(next);
                        }
                        // 2. 样例 1 中，观察本行执行后 pq 的变化（节选）  [[99,5],[98,1]] → [[99,3]]。
                        pq.offer(cur);
                    } else {
                        sb.append((char) cur[0]);
                        if (cur[1] > 1) {
                            // 3. cur 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                            cur[1]--;
                            pq.offer(cur);
                        }
                    }
                }

                return sb.toString();
            }
        }
    }

    /**
     * 解法 2 · 贪心 (递归)
     * We can express the greedy logic recursively. At each step, we sort the characters by count (keeping the largest first) and decide how many of the most frequent character to use. If the most frequent character still dominates after using two of it, we insert one of the second character to break it up. Then we recurse on the reduced counts.
     * 时间: O(n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-happy-string.md
     */
    public static class Method2 {
        public static class Solution {
            public String longestDiverseString(int a, int b, int c) {
                return String.join("", rec(a, b, c, 'a', 'b', 'c'));
            }

            private List<String> rec(int max1, int max2, int max3, char char1, char char2, char char3) {
                // 1. 边界自测  令 max1 恰好等于 max2，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (max1 < max2) {
                    return rec(max2, max1, max3, char2, char1, char3);
                }
                if (max2 < max3) {
                    return rec(max1, max3, max2, char1, char3, char2);
                }
                if (max2 == 0) {
                    List<String> result = new ArrayList<>();
                    for (int i = 0; i < Math.min(2, max1); i++) {
                        result.add(String.valueOf(char1));
                    }
                    return result;
                }

                int use1 = Math.min(2, max1);
                int use2 = (max1 - use1 >= max2) ? 1 : 0;

                List<String> res = new ArrayList<>();
                for (int i = 0; i < use1; i++) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  ["c"] → ["c","c"] → ["c"] → ["c","c"]。
                    res.add(String.valueOf(char1));
                }
                for (int i = 0; i < use2; i++) {
                    res.add(String.valueOf(char2));
                }

                res.addAll(rec(max1 - use1, max2 - use2, max3, char1, char2, char3));
                return res;
            }
        }
    }


    /**
     * 解法 3 · 贪心
     * A "happy" string has no three consecutive identical characters. To maximize length, we should greedily use the most abundant character whenever possible. However, if we just used the same character twice in a row, we must switch to a different one to avoid three in a row. By always picking the character with the highest remaining count (that we're allowed to use), we maximize our chances of using all characters.
     * 时间: O(n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-happy-string.md
     */
    public static class Method3 {
        public static class Solution {
            public String longestDiverseString(int a, int b, int c) {
                int[] count = {a, b, c};
                StringBuilder res = new StringBuilder();

                int repeated = -1;
                while (true) {
                    int maxChar = getMax(count, repeated);
                    if (maxChar == -1) {
                        break;
                    }
                    res.append((char) (maxChar + 'a'));
                    // 1. count 以 maxChar 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    count[maxChar]--;

                    if (res.length() > 1 && res.charAt(res.length() - 1) == res.charAt(res.length() - 2)) {
                        repeated = maxChar;
                    } else {
                        repeated = -1;
                    }
                }

                return res.toString();
            }

            private int getMax(int[] count, int repeated) {
                int idx = -1, maxCnt = 0;
                for (int i = 0; i < 3; i++) {
                    if (i == repeated || count[i] == 0) {
                        continue;
                    }
                    if (maxCnt < count[i]) {
                        // 2. 样例 1 中，观察本行执行后 maxCnt 的变化（节选）  1 → 7 → 1 → 6。
                        maxCnt = count[i];
                        idx = i;
                    }
                }
                return idx;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1405, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1405,\"name\":\"longestDiverseString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,1,7],\"expected\":\"ccaccbcc\"},{\"inputs\":[7,1,0],\"expected\":\"aabaa\"}]}";
}
