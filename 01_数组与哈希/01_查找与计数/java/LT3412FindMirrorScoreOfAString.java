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
 * LeetCode 3412 · 计算字符串的镜像分数 / Find Mirror Score of a String · Medium
 * 配套笔记  ../LT_3412_数组与哈希_计算字符串的镜像分数.md
 * 手算样例 1（参数列表 → 参考结果）  ["aczzx"] → 5
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1565
 * https://leetcode.cn/problems/find-mirror-score-of-a-string/
 * 哈希表、逐项迭代、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3412.Find%20Mirror%20Score%20of%20a%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3412.%20Find%20Mirror%20Score%20of%20a%20String
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/b/README.md
 */
public class LT3412FindMirrorScoreOfAString {
    public long calculateScore(String s) {
        return new Method1.Solution().calculateScore(s);
    }

    public long calculateScoreV2(String s) {
        return new Method2.Solution().calculateScore(s);
    }

    public long calculateScoreV3(String s) {
        return new Method3.Solution().calculateScore(s);
    }

    /**
     * 解法 1 · 哈希表
     * 每个尚未配对的字符要与其左侧最近的、未标记的镜像字符配对，得分为下标差。 $n≤ 10^5$，若每次都向左扫描，最坏平方。 镜像关系是对合： $x$ 的镜像为 $y$ 当且仅当 $y$ 的镜像为 $x$。配对总是取「最近的未使用镜像」，这正是按字符分栈时的栈顶。 用哈希表把每种字符尚未配对的下标压栈。扫到 $x$ 时若镜像 $y$ 的栈非空，则弹出最近的 $j$ 并加上 $i-j$；否则把 $i$ 压入 $x$ 的栈。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3412.Find%20Mirror%20Score%20of%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long calculateScore(String s) {
                Map<Character, List<Integer>> d = new HashMap<>(26);
                int n = s.length();
                long ans = 0;
                for (int i = 0; i < n; ++i) {
                    char x = s.charAt(i);
                    char y = (char) ('a' + 'z' - x);
                    if (d.containsKey(y)) {
                        // 1. 样例 1 中，观察本行执行后 ls 的变化（节选）  [0] → [1]。
                        var ls = d.get(y);
                        int j = ls.remove(ls.size() - 1);
                        if (ls.isEmpty()) {
                            d.remove(y);
                        }
                        // 2. 本轮对 ans 的贡献是 i - j。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += i - j;
                    } else {
                        // 3. 只有第一次遇到键 x 才创建并写入 d，后续操作都复用同一份值。
                        d.computeIfAbsent(x, k -> new ArrayList<>()).add(i);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3412.%20Find%20Mirror%20Score%20of%20a%20String
     */
    public static class Method2 {
        public static class Solution {
          public long calculateScore(String s) {
            long ans = 0;
            Deque<Integer>[] indices = new ArrayDeque[26];

            for (int i = 0; i < 26; ++i)
              indices[i] = new ArrayDeque<>();

            for (int i = 0; i < s.length(); ++i) {
              final int index = s.charAt(i) - 'a';
              final int oppositeIndex = 25 - index;
              if (!indices[oppositeIndex].isEmpty())
                ans += i - indices[oppositeIndex].poll();
              else
                indices[index].push(i);
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 栈
     * 对于每种字母，分别用一个栈维护未标记字母的下标。 遍历到 $s[i]$ 时，分类讨论： - 如果在 $s[i]$ 左边没有 $s[i]$ 的镜像字母，那么把下标 $i$ 加到第 $i$ 个栈中。 - 否则，弹出 $s[i]$ 的镜像字母对应的栈顶，即为我们要找的 $j$。把 $i-j$ 加入答案。
     * 时间复杂度：O(n+／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(n+／\Sigma／)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long calculateScore(String s) {
                Deque<Integer>[] stk = new ArrayDeque[26];
                Arrays.setAll(stk, i -> new ArrayDeque<>());
                long ans = 0;
                for (int i = 0; i < s.length(); i++) {
                    int c = s.charAt(i) - 'a';
                    if (!stk[25 - c].isEmpty()) {
                        // 本轮对 ans 的贡献是 i - stk[25 - c].pop()。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += i - stk[25 - c].pop();
                    } else {
                        stk[c].push(i);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3412, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3412,\"name\":\"calculateScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aczzx\"],\"expected\":5},{\"inputs\":[\"abcdef\"],\"expected\":0}]}";
}
