package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Deque;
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
 * LeetCode 1520 · 最多的不重叠子字符串 / Maximum Number of Non-Overlapping Substrings · Hard
 * 配套笔记  ../LT_1520_贪心_最多的不重叠子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["adefaddaccc"] → ["e","f","ccc"]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1197
 * https://leetcode.cn/problems/maximum-number-of-non-overlapping-substrings/
 * 贪心、DFS、二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1520.Maximum%20Number%20of%20Non-Overlapping%20Substrings/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/198/c/1520.md
 */
public class LT1520MaximumNumberOfNonOverlappingSubstrings {
    public List<String> maxNumOfSubstrings(String s) {
        return new Method1.Solution().maxNumOfSubstrings(s);
    }

    public List<String> maxNumOfSubstringsV2(String s) {
        return new Method2.Solution().maxNumOfSubstrings(s);
    }

    /**
     * 解法 1 · 贪心
     * 要选出尽量多段互不重叠的子串，且每段必须覆盖其中每个字符在整个字符串里的全部出现。 $n≤ 10^5$，不能枚举全部子串再验证。 每个字符有确定的首次与末次出现。从某一左端出发，不断把区间扩大到内部字符的最右出现，得到一条不可再缩的合法段。所有这样的极小段构成区间图，按右端点贪心选取互不重叠者，即可同时达到数量最多且总长度最短。
     * 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 是字符集的大小。本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1520.Maximum%20Number%20of%20Non-Overlapping%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> maxNumOfSubstrings(String s) {
                int n = s.length();
                int[] first = new int[26];
                int[] last = new int[26];
                Arrays.fill(first, -1);
                for (int i = 0; i < n; ++i) {
                    int x = s.charAt(i) - 'a';
                    if (first[x] == -1) {
                        first[x] = i;
                    }
                    last[x] = i;
                }
                List<int[]> segs = new ArrayList<>();
                for (int x = 0; x < 26; ++x) {
                    if (first[x] == -1) {
                        continue;
                    }
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 8 → 1 → 2。
                    int l = first[x], r = last[x];
                    int i = l;
                    for (; i <= r; ++i) {
                        int y = s.charAt(i) - 'a';
                        if (first[y] < l) {
                            break;
                        }
                        // 2. r 是滚动维护的历史最大值。新候选 last[y] 不能改进时保留原值。
                        r = Math.max(r, last[y]);
                    }
                    if (i > r) {
                        segs.add(new int[] {l, r});
                    }
                }
                segs.sort((a, b) -> a[1] - b[1]);
                List<String> ans = new ArrayList<>();
                int end = -1;
                for (int[] e : segs) {
                    int l = e[0], r = e[1];
                    if (l > end) {
                        ans.add(s.substring(l, r + 1));
                        end = r;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS、二分查找、排序
     * 根据题目的第二个要求，如果子串包含字母 $a$，那么最左边的 $a$ 和最右边的 $a$ 一定要在子串中。把子串的下标区间记作 $A$。 如果子串中还有字母 $b$，那么同理，最左边的 $b$ 和最右边的 $b$ 也一定要在子串中。如果这些 $b$ 的下标在 $A$ 外面，我们就需要扩大 $A$ 的范围。 如果扩大后，又需要包含其他字母呢？ 为了方便分析，把上述问题用有向图建模： - 设最左边的 $a$ 和最右边的 $a$ 对应的下标区间为 $A$。 - 如果区间 $A$ 包含字母 $b$，那么连一条从 $a$ 到 $b$ 的有向边。预处理字母的下标列表，在列表中二分查找，可以判断区间是否包含某个字母。 - 为什么不是无向边？例如 $s=aba$，那么 $b$ 对应的区间并没有包含字母 $a$。 - 图中每个节点（字母）额外保存该字母在 $s$ 中的最左边的下标和最右边的下标。
     * 时间复杂度：O(n+／\Sigma／^2log n)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(n + ／\Sigma／^2)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/198/c/1520.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> maxNumOfSubstrings(String s) {
                int n = s.length();
                // 记录每种字母的出现位置
                List<Integer>[] pos = new ArrayList[26];
                Arrays.setAll(pos, i -> new ArrayList<>());
                for (int i = 0; i < n; i++) {
                    pos[s.charAt(i) - 'a'].add(i);
                }

                // 构建有向图
                List<Integer>[] g = new ArrayList[26];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int i = 0; i < 26; i++) {
                    if (pos[i].isEmpty()) {
                        continue;
                    }
                    List<Integer> p = pos[i];
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 8 → 1 → 2。
                    int l = p.get(0);
                    int r = p.get(p.size() - 1);
                    for (int j = 0; j < 26; j++) {
                        if (j == i) {
                            continue;
                        }
                        List<Integer> q = pos[j];
                        int k = lowerBound(q, l);
                        // [l, r] 包含第 j 个小写字母
                        if (k < q.size() && q.get(k) <= r) {
                            g[i].add(j);
                        }
                    }
                }

                // 遍历有向图
                List<int[]> intervals = new ArrayList<>();
                boolean[] vis = new boolean[26];
                for (int i = 0; i < 26; i++) {
                    if (pos[i].isEmpty()) {
                        continue;
                    }
                    // 如果要包含第 i 个小写字母，最终得到的区间是什么？
                    Arrays.fill(vis, false);
                    l = n;
                    r = 0;
                    dfs(i, pos, g, vis);
                    intervals.add(new int[]{l, r});
                }

                // 435. 无重叠区间
                // 直接计算所选子串
                List<String> ans = new ArrayList<>();
                intervals.sort((a, b) -> a[1] - b[1]);
                int preR = -1;
                for (int[] p : intervals) {
                    int l = p[0];
                    int r = p[1];
                    if (l > preR) {
                        ans.add(s.substring(l, r + 1));
                        preR = r;
                    }
                }
                return ans;
            }

            private int l, r;

            private void dfs(int x, List<Integer>[] pos, List<Integer>[] g, boolean[] vis) {
                vis[x] = true;
                List<Integer> p = pos[x];
                l = Math.min(l, p.get(0)); // 合并区间
                // 2. r 是滚动维护的历史最大值。新候选 p.get(p.size() - 1) 不能改进时保留原值。
                r = Math.max(r, p.get(p.size() - 1));
                for (int y : g[x]) {
                    if (!vis[y]) {
                        dfs(y, pos, g, vis);
                    }
                }
            }

            // 开区间写法
            // 请看 https://www.bilibili.com/video/BV1AP41137w7/
            private int lowerBound(List<Integer> a, int target) {
                // 开区间 (left, right)
                int left = -1;
                int right = a.size();
                while (left + 1 < right) { // 区间不为空
                    // 循环不变量：
                    // a[left] < target
                    // a[right] >= target
                    int mid = (left + right) >>> 1;
                    if (a.get(mid) >= target) {
                        right = mid; // 范围缩小到 (left, mid)
                    } else {
                        left = mid; // 范围缩小到 (mid, right)
                    }
                }
                return right; // right 是最小的满足 a[right] >= target 的下标
            }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1520_maximum_number_of_non_overlapping_substrings/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public List<String> maxNumOfSubstrings(String s) {
                int[] lefts = new int[26];
                int[] rights = new int[26];
                Arrays.fill(lefts, -1);
                for (int i = 0; i < s.length(); i++) {
                    // 1. 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → 3 → 4 → 5。
                    int idx = s.charAt(i) - 'a';
                    if (lefts[idx] == -1) {
                        lefts[idx] = i;
                    }
                    rights[idx] = i;
                }
                List<String> result = new ArrayList<>();
                Deque<int[]> stack = new ArrayDeque<>();
                int[] top = null;
                for (int i = 0; i < s.length(); i++) {
                    int idx = s.charAt(i) - 'a';
                    if (i == lefts[idx]) {
                        if (top == null || rights[idx] < top[1]) {
                            top = new int[] {i, rights[idx]};
                            stack.offerFirst(top);
                        } else if (rights[idx] > top[1]) {
                            top[1] = rights[idx];
                        }
                    } else if (top != null && lefts[idx] < top[0]) {
                        int newEnd = rights[idx];
                        while (top != null && top[0] > lefts[idx]) {
                            // 2. newEnd 是滚动维护的历史最大值。新候选 top[1] 不能改进时保留原值。
                            newEnd = Math.max(newEnd, top[1]);
                            stack.pollFirst();
                            top = stack.peekFirst();
                        }
                        if (top != null) {
                            top[1] = Math.max(newEnd, top[1]);
                        }
                    }
                    if (top != null && i >= top[1]) {
                        result.add(s.substring(top[0], top[1] + 1));
                        stack.clear();
                        top = null;
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1520, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1520,\"name\":\"maxNumOfSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"adefaddaccc\"],\"expected\":[\"e\",\"f\",\"ccc\"]},{\"inputs\":[\"abbaccd\"],\"expected\":[\"d\",\"bb\",\"cc\"]}]}";
}
