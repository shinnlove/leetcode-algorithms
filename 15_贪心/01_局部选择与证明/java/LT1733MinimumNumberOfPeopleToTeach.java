package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1733 · 需要教语言的最少人数 / Minimum Number of People to Teach · Medium
 * 配套笔记  ../LT_1733_贪心_需要教语言的最少人数.md
 * 手算样例 1（参数列表 → 参考结果）  [2,[[1],[2],[1,2]],[[1,2],[1,3],[2,3]]] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1311
 * https://leetcode.cn/problems/minimum-number-of-people-to-teach/
 * 模拟 + 统计、暴力枚举、计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1733.Minimum%20Number%20of%20People%20to%20Teach/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
 */
public class LT1733MinimumNumberOfPeopleToTeach {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        return new Method1.Solution().minimumTeachings(n, languages, friendships);
    }

    public int minimumTeachingsV2(int n, int[][] languages, int[][] friendships) {
        return new Method2.Solution().minimumTeachings(n, languages, friendships);
    }

    public int minimumTeachingsV3(int n, int[][] languages, int[][] friendships) {
        return new Method3.Solution().minimumTeachings(n, languages, friendships);
    }

    /**
     * 解法 1 · 模拟 + 统计
     * 只能教一种语言，且只需让当前不能沟通的好友对变得能沟通。好友关系无跨对传递，不必考虑间接连通。 先收集所有「语言集合不相交」的好友两端，这些人构成必须被考虑的集合 $s$。 在 $s$ 中统计各语言的掌握人数，教掌握最多的那种，需教人数为 $|s|$ 减去该最大值。
     * 时间复杂度 O(m^2k)。其中 m 为语言的数量，而 k 为好友关系的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1733.Minimum%20Number%20of%20People%20to%20Teach/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
                Set<Integer> s = new HashSet<>();
                for (var e : friendships) {
                    int u = e[0], v = e[1];
                    if (!check(u, v, languages)) {
                        s.add(u);
                        s.add(v);
                    }
                }
                if (s.isEmpty()) {
                    return 0;
                }
                int[] cnt = new int[n + 1];
                for (int u : s) {
                    for (int l : languages[u - 1]) {
                        // 1. cnt 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt[l];
                    }
                }
                int mx = 0;
                for (int v : cnt) {
                    // 2. mx 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                    mx = Math.max(mx, v);
                }
                return s.size() - mx;
            }

            private boolean check(int u, int v, int[][] languages) {
                for (int x : languages[u - 1]) {
                    for (int y : languages[v - 1]) {
                        if (x == y) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 暴力枚举
     * 时间复杂度：O(nm+nf)，其中 n 是语言种数，m 是 languages 的长度，f 是 friendships 的长度。 空间复杂度：O(nm + f)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
                int m = languages.length;
                boolean[][] learned = new boolean[m][n + 1];
                for (int i = 0; i < m; i++) {
                    for (int x : languages[i]) {
                        learned[i][x] = true;
                    }
                }

                List<int[]> todoList = new ArrayList<>();
                next:
                for (int[] f : friendships) {
                    int u = f[0] - 1, v = f[1] - 1; // 减一，下标从 0 开始
                    for (int x : languages[u]) {
                        if (learned[v][x]) { // 两人可以相互沟通，无需学习语言
                            continue next;
                        }
                    }
                    todoList.add(f);
                }

                int ans = m;
                for (int k = 1; k <= n; k++) { // 枚举需要教的语言 k
                    Set<Integer> set = new HashSet<>();
                    for (int[] f : todoList) {
                        int u = f[0] - 1, v = f[1] - 1;
                        if (!learned[u][k]) { // u 需要学习语言 k
                            set.add(u);
                        }
                        if (!learned[v][k]) { // v 需要学习语言 k
                            set.add(v);
                        }
                    }
                    ans = Math.min(ans, set.size()); // set.size() 是需要学习语言 k 的人数
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 计数
     * 时间复杂度：O(nm + nf)，其中 n 是语言种数，m 是 languages 的长度，f 是 friendships 的长度。 空间复杂度：O(nm)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
     */
    public static class Method3 {
        public static class Solution {
            public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
                int m = languages.length;
                boolean[][] learned = new boolean[m][n + 1]; // 记录每个人学的语言
                for (int i = 0; i < m; i++) {
                    for (int x : languages[i]) {
                        learned[i][x] = true;
                    }
                }

                boolean[] vis = new boolean[m];
                int[] cnt = new int[n + 1];

                next:
                for (int[] f : friendships) {
                    int u = f[0] - 1, v = f[1] - 1; // 下标从 0 开始
                    for (int x : languages[u]) {
                        if (learned[v][x]) { // 两人可以相互沟通，无需学习语言
                            continue next;
                        }
                    }
                    add(u, languages, vis, cnt);
                    add(v, languages, vis, cnt);
                }

                int maxCnt = 0;
                for (int c : cnt) {
                    // 1. maxCnt 是滚动维护的历史最大值。新候选 c 不能改进时保留原值。
                    maxCnt = Math.max(maxCnt, c);
                }

                return total - maxCnt;
            }

            private int total = 0;

            private int add(int u, int[][] languages, boolean[] vis, int[] cnt) {
                if (vis[u]) {
                    return total;
                }
                vis[u] = true; // 避免重复统计
                total++;
                for (int x : languages[u]) {
                    // 2. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[x]++;
                }
                return total;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1733, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1733,\"name\":\"minimumTeachings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[[1],[2],[1,2]],[[1,2],[1,3],[2,3]]],\"expected\":1},{\"inputs\":[3,[[2],[1,3],[1,2],[3]],[[1,4],[1,2],[3,4],[2,3]]],\"expected\":2}]}";
}
