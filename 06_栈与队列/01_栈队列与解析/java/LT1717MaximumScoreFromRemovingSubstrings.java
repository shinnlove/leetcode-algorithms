package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 1717 · 删除子字符串的最大得分 / Maximum Score From Removing Substrings · Medium
 * 配套笔记  ../LT_1717_栈与队列_删除子字符串的最大得分.md
 * 手算样例 1（参数列表 → 参考结果）  ["cdbcbbaaabab",4,5] → 19
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #910
 * https://leetcode.cn/problems/maximum-score-from-removing-substrings/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1717.Maximum%20Score%20From%20Removing%20Substrings/README.md
 */
public class LT1717MaximumScoreFromRemovingSubstrings {
    public int maximumGain(String s, int x, int y) {
        return new Method1.Solution().maximumGain(s, x, y);
    }

    /**
     * 解法 1 · 贪心
     * 每次删除 $ab$ 得 $x$、删除 $ba$ 得 $y$，删除会改变邻接。搜索所有删除顺序在长串上不可行。 一段仅含 $a,b$ 的子串无论怎么删，最终只剩一种字符，操作次数由两种字母的个数决定。应先删分值更高的模式。 若 $x<y$ 则交换字母与分值。扫描时优先用计数匹配高分对；遇到其它字符或结束时，再用 $min(cnt_a,cnt_b)$ 结算低分对。 我们不妨假设子字符串 "ab" 的得分总是不低于子字符串 "ba" 的得分，如果不是，我们可以交换 "a" 和 "b"，同时交换 $x$ 和 $y$。 接下来，我们只需要考虑字符串中只包含 "a" 和 "b" 的情况。如果字符串中包含其他字符，我们可以将其视为一个分割点，将字符串分割成若干个只包含 "a" 和 "b" 的子字符串，然后分别计算每个子字符串的得分。 我们观察发现，对于一个只包含 "a" 和 "b" 的子字符串，无论采取什么样的操作，最后一定只剩下一种字符，或者空串。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1717.Maximum%20Score%20From%20Removing%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumGain(String s, int x, int y) {
                // 每次删除 ab 得 x、删除 ba 得 y，删除会改变邻接。搜索所有删除顺序在长串上不可行。 一段仅含 a,b 的子串无论怎么删，最终只剩一种字符，操作次数由两种字母的个数决定。应先删分值更高的模式。 若 x<y 则交换字母与分值。扫描时优先用计数匹配高分对；遇到其它字符或结束时，再用 \min(cnt_a,cnt_b) 结算低分对。
                char a = 'a', b = 'b';
                // 1. 边界自测  令 x 恰好等于 y，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (x < y) {
                    int t = x;
                    x = y;
                    y = t;
                    char c = a;
                    a = b;
                    b = c;
                }
                int ans = 0, cnt1 = 0, cnt2 = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    char c = s.charAt(i);
                    if (c == a) {
                        // 2. 样例 1 中，观察本行执行后 cnt1 的变化（节选）  1 → 1 → 2 → 1。
                        cnt1++;
                    } else if (c == b) {
                        if (cnt1 > 0) {
                            ans += x;
                            cnt1--;
                        } else {
                            cnt2++;
                        }
                    } else {
                        ans += Math.min(cnt1, cnt2) * y;
                        cnt1 = 0;
                        cnt2 = 0;
                    }
                }
                ans += Math.min(cnt1, cnt2) * y;
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键、显式栈、递归调用实现
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1717.%20Maximum%20Score%20From%20Removing%20Substrings
     */
    public static class Method2 {
        public static class Solution {
          public int maximumGain(String s, int x, int y) {
            // The assumption that gain("ab") > gain("ba") while removing "ba" first is
            // optimal is contradicted. Only "b(ab)a" satisfies the condition of
            // preventing two "ba" removals, but after removing "ab", we can still
            // remove one "ba", resulting in a higher gain. Thus, removing "ba" first is
            // not optimal.
            return x > y ? gain(s, "ab", x, "ba", y) : gain(s, "ba", y, "ab", x);
          }

          // Returns the points gained by first removing sub1 ("ab" | "ba") from s with
          // point1, then removing sub2 ("ab" | "ba") from s with point2.
          private int gain(final String s, final String sub1, int point1, final String sub2, int point2) {
            int points = 0;
            Stack<Character> stack1 = new Stack<>();
            Stack<Character> stack2 = new Stack<>();

            // Remove "sub1" from s with point1 gain.
            for (final char c : s.toCharArray())
              if (!stack1.isEmpty() && stack1.peek() == sub1.charAt(0) && c == sub1.charAt(1)) {
                stack1.pop();
                points += point1;
              } else {
                // 样例 1 中，观察本行执行后 stack1 的变化（节选）  [c] → [c,d] → [c,d,b] → [c,d,b,c]。
                stack1.push(c);
              }

            // Remove "sub2" from s with point2 gain.
            for (final char c : stack1)
              if (!stack2.isEmpty() && stack2.peek() == sub2.charAt(0) && c == sub2.charAt(1)) {
                stack2.pop();
                points += point2;
              } else {
                stack2.push(c);
              }

            return points;
          }
        }
    }


    /**
     * 解法 3 · 字符排序键、递归调用实现
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1717_maximum_score_from_removing_substrings/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S135")
        public static class Solution {
            public int maximumGain(String s, int x, int y) {
                char[] v = s.toCharArray();
                // 1. 边界自测  令 x 恰好等于 y，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (x > y) {
                    return helper(v, 'a', 'b', x) + helper(v, 'b', 'a', y);
                } else {
                    return helper(v, 'b', 'a', y) + helper(v, 'a', 'b', x);
                }
            }

            private int helper(char[] v, char c1, char c2, int score) {
                int left = -1;
                int right = 0;
                int res = 0;
                while (right < v.length) {
                    if (v[right] != c2) {
                        // 2. 样例 1 中，观察本行执行后 left 的变化（节选）  0 → 1 → 2 → 3。
                        left = right;
                    } else {
                        while (left >= 0) {
                            char cl = v[left];
                            if (cl == '#') {
                                left--;
                            } else if (cl == c1) {
                                res += score;
                                v[left] = '#';
                                v[right] = '#';
                                left--;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                    right++;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1717, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1717,\"name\":\"maximumGain\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"cdbcbbaaabab\",4,5],\"expected\":19},{\"inputs\":[\"aabbaaxybbaabb\",5,4],\"expected\":20}]}";
}
