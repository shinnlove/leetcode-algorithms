package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 3501 · 操作后最大活跃区段数 II / Maximize Active Section with Trade II · Hard
 * 配套笔记  ../LT_3501_二分查找_操作后最大活跃区段数_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["01",[[0,1]]] → [1]
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1822
 * https://leetcode.cn/problems/maximize-active-section-with-trade-ii/
 * ST 表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3501.Maximize%20Active%20Section%20with%20Trade%20II/README.md
 */
public class LT3501MaximizeActiveSectionWithTradeIi {
    public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
        return new Method1.Solution().maxActiveSectionsAfterTrade(s, queries);
    }

    /**
     * 解法 1 · ST 表
     * 每次查询若扫描区间内全部 `'0'` 段再配对，总时间与 $q · n$ 同阶，而 $n$、 $q$ 均可达 $10^5$。一次合法操作的净收益恰为两段被 `'1'` 隔开的连续 `'0'` 长度之和，查询答案等于整串中 `'1'` 的个数加上该区间内的最大收益。 完全落入区间的相邻段对可用 ST 表在 $O(1)$ 内取最大和；落在端点的残段只需与相邻完整段或彼此配对。为此先记录每段 $(start,len)$，再对相邻段长之和建稀疏表，每个查询作常数次比较即可。
     * 时间复杂度 O(n log n + q)，空间复杂度 O(n log n)。其中 n 是字符串长度， q 是查询个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3501.Maximize%20Active%20Section%20with%20Trade%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
                int n = s.length();
                int active = 0;
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '1') {
                        ++active;
                    }
                }
                List<Integer> ans = new ArrayList<>();
                if (s.indexOf('0') < 0) {
                    for (int i = 0; i < queries.length; ++i) {
                        ans.add(active);
                    }
                    return ans;
                }

                int[][] zeros = new int[n][2];
                int z = 0;
                int[] idx = new int[n];
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '0') {
                        if (i > 0 && s.charAt(i - 1) == '0') {
                            ++zeros[z - 1][1];
                        } else {
                            zeros[z][0] = i;
                            zeros[z++][1] = 1;
                        }
                    }
                    idx[i] = z - 1;
                }

                int m = z - 1;
                int K = m > 0 ? 32 - Integer.numberOfLeadingZeros(m) : 0;
                int[][] st = new int[Math.max(K, 1)][Math.max(m, 0)];
                for (int i = 0; i < m; ++i) {
                    st[0][i] = zeros[i][1] + zeros[i + 1][1];
                }
                for (int k = 1; k < K; ++k) {
                    for (int i = 0; i + (1 << k) <= m; ++i) {
                        st[k][i] = Math.max(st[k - 1][i], st[k - 1][i + (1 << (k - 1))]);
                    }
                }

                for (int[] q : queries) {
                    int L = q[0], R = q[1];
                    int iL = idx[L], iR = idx[R];
                    int cntL = iL < 0 ? -1 : zeros[iL][1] - (L - zeros[iL][0]);
                    int cntR = iR < 0 ? -1 : R - zeros[iR][0] + 1;
                    int start = iL + 1;
                    int end = iR - (s.charAt(R) == '0' ? 1 : 0);
                    int best = active;
                    if (start < end) {
                        best = Math.max(best, active + query(st, m, start, end - 1));
                    }
                    if (s.charAt(L) == '0' && s.charAt(R) == '0' && iL + 1 == iR) {
                        // 1. best 是滚动维护的历史最大值。新候选 active + cntL + cntR 不能改进时保留原值。
                        best = Math.max(best, active + cntL + cntR);
                    }
                    if (s.charAt(L) == '0' && iL + 1 < iR + (s.charAt(R) == '1' ? 1 : 0)) {
                        // 2. best 是滚动维护的历史最大值。新候选 active + cntL + zeros[iL + 1][1] 不能改进时保留原值。
                        best = Math.max(best, active + cntL + zeros[iL + 1][1]);
                    }
                    if (s.charAt(R) == '0' && iL < iR - 1) {
                        // 3. best 是滚动维护的历史最大值。新候选 active + cntR + zeros[iR - 1][1] 不能改进时保留原值。
                        best = Math.max(best, active + cntR + zeros[iR - 1][1]);
                    }
                    ans.add(best);
                }
                return ans;
            }

            private int query(int[][] st, int m, int l, int r) {
                if (l > r || m <= 0) {
                    return 0;
                }
                int k = 31 - Integer.numberOfLeadingZeros(r - l + 1);
                return Math.max(st[k][l], st[k][r - (1 << k) + 1]);
            }
        }
    }


    /**
     * 解法 2 · 二分查找、位掩码、双指针
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3501_maximize_active_section_with_trade_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static final int INF = (int) 1e9;
            private static final int NEG_INF = -INF;

            public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
                int n = s.length();
                int activeCount = 0;
                for (char ch : s.toCharArray()) {
                    if (ch == '1') {
                        activeCount++;
                    }
                }
                List<int[]> segments = new ArrayList<>();
                int start = 0;
                for (int i = 0; i < n; i++) {
                    if (i == n - 1 || s.charAt(i) != s.charAt(i + 1)) {
                        segments.add(new int[] {start, i - start + 1});
                        // 1. 样例 1 中，观察本行执行后 start 的变化（节选）  1 → 2。
                        start = i + 1;
                    }
                }
                int segmentCount = segments.size();
                int maxPower = 20;
                int[][] rmq = new int[maxPower][segmentCount];
                for (int i = 0; i < maxPower; i++) {
                    Arrays.fill(rmq[i], NEG_INF);
                }
                for (int i = 0; i < segmentCount; i++) {
                    if (s.charAt(segments.get(i)[0]) == '0' && i + 2 < segmentCount) {
                        rmq[0][i] = segments.get(i)[1] + segments.get(i + 2)[1];
                    }
                }
                for (int power = 1, rangeLen = 2; power < maxPower; power++, rangeLen *= 2) {
                    for (int i = 0, j = rangeLen - 1; j < segmentCount; i++, j++) {
                        rmq[power][i] = Math.max(rmq[power - 1][i], rmq[power - 1][i + rangeLen / 2]);
                    }
                }
                List<Integer> result = new ArrayList<>();
                for (int[] query : queries) {
                    int left = query[0];
                    int right = query[1];
                    int leftIndex = binarySearch(segments, left) - 1;
                    int rightIndex = binarySearch(segments, right) - 1;
                    if (rightIndex - leftIndex + 1 <= 2) {
                        result.add(activeCount);
                        continue;
                    }
                    int bestIncrease = Math.max(getMaxInRange(rmq, leftIndex + 1, rightIndex - 3), 0);
                    bestIncrease =
                            Math.max(
                                    bestIncrease,
                                    calculateNewSections(
                                            s, segments, left, right, leftIndex, rightIndex, leftIndex));
                    bestIncrease =
                            Math.max(
                                    bestIncrease,
                                    calculateNewSections(
                                            s,
                                            segments,
                                            left,
                                            right,
                                            leftIndex,
                                            rightIndex,
                                            rightIndex - 2));
                    result.add(activeCount + bestIncrease);
                }
                return result;
            }

            private int binarySearch(List<int[]> segments, int key) {
                int lo = 0;
                int hi = segments.size();
                while (lo < hi) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = lo + (hi - lo) / 2;
                    if (segments.get(mid)[0] > key) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        hi = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        lo = mid + 1;
                    }
                }
                return lo;
            }

            private int getMaxInRange(int[][] rmq, int left, int right) {
                if (left > right) {
                    return NEG_INF;
                }
                int power = 31 - Integer.numberOfLeadingZeros(right - left + 1);
                return Math.max(rmq[power][left], rmq[power][right - (1 << power) + 1]);
            }

            private int getSegmentSize(
                    List<int[]> segments, int left, int right, int leftIndex, int rightIndex, int i) {
                if (i == leftIndex) {
                    return segments.get(leftIndex)[1] - (left - segments.get(leftIndex)[0]);
                }
                if (i == rightIndex) {
                    return right - segments.get(rightIndex)[0] + 1;
                }
                return segments.get(i)[1];
            }

            private int calculateNewSections(
                    String s,
                    List<int[]> segments,
                    int left,
                    int right,
                    int leftIndex,
                    int rightIndex,
                    int i) {
                if (i < 0 || i + 2 >= segments.size() || s.charAt(segments.get(i)[0]) == '1') {
                    return NEG_INF;
                }
                int size1 = getSegmentSize(segments, left, right, leftIndex, rightIndex, i);
                int size2 = getSegmentSize(segments, left, right, leftIndex, rightIndex, i + 2);
                return size1 + size2;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3501, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3501,\"name\":\"maxActiveSectionsAfterTrade\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"01\",[[0,1]]],\"expected\":[1]},{\"inputs\":[\"0100\",[[0,3],[0,2],[1,3],[2,3]]],\"expected\":[4,3,1,1]},{\"inputs\":[\"1000100\",[[1,5],[0,6],[0,4]]],\"expected\":[6,7,2]},{\"inputs\":[\"01010\",[[0,3],[1,4],[1,3]]],\"expected\":[4,4,2]}]}";
}
