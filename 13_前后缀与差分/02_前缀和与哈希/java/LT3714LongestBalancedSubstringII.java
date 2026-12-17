package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 3714 · 最长的平衡子串 II / Longest Balanced Substring II · Medium
 * 配套笔记  ../LT_3714_前后缀与差分_最长的平衡子串_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["abbac"] → 4
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #898
 * https://leetcode.cn/problems/longest-balanced-substring-ii/
 * 枚举 + 前缀和 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3714.Longest%20Balanced%20Substring%20II/README.md
 */
public class LT3714LongestBalancedSubstringII {
    public int longestBalanced(String s) {
        return new Method1.Solution().longestBalanced(s);
    }

    /**
     * 解法 1 · 枚举 + 前缀和 + 哈希表
     * 字符集只有 $\{a,b,c\}$ 且 $n≤ 10^5$，上一题的平方枚举不再适用。平衡子串按出现种类分成一段、两段与三段：单种即最长连续段；两种在去掉第三种后化为差分为 $0$ 的最长区间；三种则用二维差分 $(c_a-c_b,c_b-c_c)$ 首次出现的位置。 答案分为以下三种情况： 1. 平衡子串中只有一种字符，例如 `"aaa"`。 2. 平衡子串中有两种字符，例如 `"aabb"`。 3. 平衡子串中有三种字符，例如 `"abc"`。 我们分别定义三个函数 $calc1(s)$, $calc2(s, a, b)$ 和 $calc3(s)$ 来计算上述三种情况的最长平衡子串长度，最后返回三者的最大值。 对于 $calc1(s)$，我们只需要遍历字符串 $s$，统计每个连续字符的长度，取最大值即可。 对于 $calc2(s, a, b)$，我们可以使用前缀和和哈希表来计算最长的平衡子串长度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3714.Longest%20Balanced%20Substring%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestBalanced(String s) {
                // 字符集只有 \{a,b,c\} 且 n\le 10^5，上一题的平方枚举不再适用。平衡子串按出现种类分成一段、两段与三段：单种即最长连续段；两种在去掉第三种后化为差分为 0 的最长区间；三种则用二维差分 (c_a-c_b,c_b-c_c) 首次出现的位置。
                char[] cs = s.toCharArray();
                int x = calc1(cs);
                int y = Math.max(calc2(cs, 'a', 'b'), Math.max(calc2(cs, 'b', 'c'), calc2(cs, 'a', 'c')));
                int z = calc3(cs);
                return Math.max(x, Math.max(y, z));
            }

            private int calc1(char[] s) {
                int res = 0;
                int i = 0, n = s.length;
                while (i < n) {
                    int j = i + 1;
                    while (j < n && s[j] == s[i]) {
                        j++;
                    }
                    // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, j - i);
                    i = j;
                }
                return res;
            }

            private int calc2(char[] s, char a, char b) {
                int res = 0;
                int i = 0, n = s.length;
                while (i < n) {
                    while (i < n && s[i] != a && s[i] != b) {
                        i++;
                    }
                    Map<Integer, Integer> pos = new HashMap<>();
                    // 2. 样例 1 中，观察本行执行后 pos 的变化（节选）  {0:-1} → {0:4} → {0:0} → {0:3}。
                    pos.put(0, i - 1);
                    int d = 0;
                    while (i < n && (s[i] == a || s[i] == b)) {
                        d += (s[i] == a) ? 1 : -1;
                        Integer prev = pos.get(d);
                        if (prev != null) {
                            res = Math.max(res, i - prev);
                        } else {
                            pos.put(d, i);
                        }
                        i++;
                    }
                }
                return res;
            }

            private int calc3(char[] s) {
                Map<Long, Integer> pos = new HashMap<>();
                pos.put(f(0, 0), -1);

                int[] cnt = new int[3];
                int res = 0;

                for (int i = 0; i < s.length; i++) {
                    char c = s[i];
                    // 3. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[c - 'a'];
                    int x = cnt[0] - cnt[1];
                    int y = cnt[1] - cnt[2];
                    long k = f(x, y);

                    Integer prev = pos.get(k);
                    if (prev != null) {
                        res = Math.max(res, i - prev);
                    } else {
                        pos.put(k, i);
                    }
                }
                return res;
            }

            private long f(int x, int y) {
                return ((long) (x + 100000) << 20) | (y + 100000);
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 与首解相比，省去字符排序键、字符编码表。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3714_longest_balanced_substring_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static final char[] CHARS = {'a', 'b', 'c'};
            private static final long OFFSET = 100001L;
            private static final long MULTIPLIER = 200003L;

            public int longestBalanced(String s) {
                if (s == null || s.isEmpty()) {
                    return 0;
                }
                int maxSameChar = findLongestSameCharSequence(s);
                int maxTwoChars = findLongestTwoCharBalanced(s);
                int maxThreeChars = findLongestThreeCharBalanced(s);
                return Math.max(maxSameChar, Math.max(maxTwoChars, maxThreeChars));
            }

            private int findLongestSameCharSequence(String s) {
                int maxLength = 1;
                int currentLength = 1;
                for (int i = 1; i < s.length(); i++) {
                    if (s.charAt(i) == s.charAt(i - 1)) {
                        currentLength++;
                    } else {
                        // 1. maxLength 是滚动维护的历史最大值。新候选 currentLength 不能改进时保留原值。
                        maxLength = Math.max(maxLength, currentLength);
                        currentLength = 1;
                    }
                }
                return Math.max(maxLength, currentLength);
            }

            private int findLongestTwoCharBalanced(String s) {
                int maxLength = 0;
                for (int p = 0; p < CHARS.length; p++) {
                    // 2. 样例 1 中，观察本行执行后 firstChar 的变化（节选）  a → b → c。
                    char firstChar = CHARS[p];
                    char secondChar = CHARS[(p + 1) % CHARS.length];
                    char excludedChar = CHARS[(p + 2) % CHARS.length];
                    maxLength =
                            Math.max(
                                    maxLength,
                                    findBalancedInSegments(s, firstChar, secondChar, excludedChar));
                }
                return maxLength;
            }

            private int findBalancedInSegments(
                    String s, char firstChar, char secondChar, char excludedChar) {
                int maxLength = 0;
                int index = 0;
                while (index < s.length()) {
                    if (s.charAt(index) == excludedChar) {
                        index++;
                        continue;
                    }
                    int segmentStart = index;
                    while (index < s.length() && s.charAt(index) != excludedChar) {
                        index++;
                    }
                    int segmentEnd = index;
                    if (segmentEnd - segmentStart >= 2) {
                        maxLength =
                                Math.max(
                                        maxLength,
                                        findBalancedInRange(
                                                s, segmentStart, segmentEnd, firstChar, secondChar));
                    }
                }
                return maxLength;
            }

            private int findBalancedInRange(String s, int start, int end, char firstChar, char secondChar) {
                Map<Integer, Integer> differenceMap = new HashMap<>();
                differenceMap.put(0, 0);

                int difference = 0;
                int maxLength = 0;

                for (int i = start; i < end; i++) {
                    char currentChar = s.charAt(i);

                    if (currentChar == firstChar) {
                        difference++;
                    } else if (currentChar == secondChar) {
                        difference--;
                    }

                    int position = i - start + 1;

                    if (differenceMap.containsKey(difference)) {
                        maxLength = Math.max(maxLength, position - differenceMap.get(difference));
                    } else {
                        differenceMap.put(difference, position);
                    }
                }
                return maxLength;
            }

            private int findLongestThreeCharBalanced(String s) {
                Map<Long, Integer> stateMap = new HashMap<>();
                int diff1 = 0;
                int diff2 = 0;
                stateMap.put(encodeState(diff1, diff2), 0);
                int maxLength = 0;
                for (int i = 0; i < s.length(); i++) {
                    char currentChar = s.charAt(i);

                    switch (currentChar) {
                        case 'a':
                            diff1++;
                            diff2++;
                            break;
                        case 'b':
                            diff1--;
                            break;
                        case 'c':
                            diff2--;
                            break;
                        default:
                            break;
                    }

                    long stateKey = encodeState(diff1, diff2);

                    if (stateMap.containsKey(stateKey)) {
                        // 3. maxLength 是滚动维护的历史最大值。新候选 (i + 1) - stateMap.get(stateKey) 不能改进时保留原值。
                        maxLength = Math.max(maxLength, (i + 1) - stateMap.get(stateKey));
                    } else {
                        stateMap.put(stateKey, i + 1);
                    }
                }

                return maxLength;
            }

            /** Encodes two differences into a single long key for HashMap. */
            private long encodeState(int diff1, int diff2) {
                return (diff1 + OFFSET) * MULTIPLIER + (diff2 + OFFSET);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3714, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3714,\"name\":\"longestBalanced\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abbac\"],\"expected\":4},{\"inputs\":[\"aabcc\"],\"expected\":3},{\"inputs\":[\"aba\"],\"expected\":2}]}";
}
