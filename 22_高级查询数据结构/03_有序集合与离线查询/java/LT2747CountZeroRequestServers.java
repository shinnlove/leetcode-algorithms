package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;
import java.util.TreeSet;
import java.util.Arrays;
import java.util.Iterator;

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
 * LeetCode 2747 · 统计没有收到请求的服务器数目 / Count Zero Request Servers · Medium
 * 配套笔记  ../LT_2747_高级查询数据结构_统计没有收到请求的服务器数目.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[1,3],[2,6],[1,5]],5,[10,11]] → [1,2]
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1550
 * https://leetcode.cn/problems/count-zero-request-servers/
 * 离线查询 + 排序 + 双指针、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2747.Count%20Zero%20Request%20Servers/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2747.%20Count%20Zero%20Request%20Servers
 */
public class LT2747CountZeroRequestServers {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        return new Method1.Solution().countServers(n, logs, x, queries);
    }

    public int[] countServersV2(int n, int[][] logs, int x, int[] queries) {
        return new Method2.Solution().countServers(n, logs, x, queries);
    }

    /**
     * 解法 1 · 离线查询 + 排序 + 双指针
     * 对每个时刻 $q$，统计在 $[q-x,q]$ 内没有日志的服务器数。在线对每个询问扫日志是 $O(qm)$。 询问离线按右端点排序，日志按时间排序。双指针把落入窗口的日志加入计数器、把过期的删去，窗口内出现过的服务器种类数用哈希表维护，答案为 $n$ 减该种类数。
     * 时间复杂度 O(l log l + m log m + n)，空间复杂度 O(l + m)。其中 l 和 n 分别是数组 logs 的长度和服务器的数量，而 m 是数组 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2747.Count%20Zero%20Request%20Servers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] countServers(int n, int[][] logs, int x, int[] queries) {
                Arrays.sort(logs, (a, b) -> a[1] - b[1]);
                int m = queries.length;
                int[][] qs = new int[m][0];
                for (int i = 0; i < m; ++i) {
                    qs[i] = new int[] {queries[i], i};
                }
                Arrays.sort(qs, (a, b) -> a[0] - b[0]);
                Map<Integer, Integer> cnt = new HashMap<>();
                int[] ans = new int[m];
                int j = 0, k = 0;
                for (var q : qs) {
                    // 1. 样例 1 中，观察本行执行后 r 的变化（节选）  10 → 11。
                    int r = q[0], i = q[1];
                    int l = r - x;
                    while (k < logs.length && logs[k][1] <= r) {
                        // 2. cnt 用 logs[k++][0] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(logs[k++][0], 1, Integer::sum);
                    }
                    while (j < logs.length && logs[j][1] < l) {
                        if (cnt.merge(logs[j][0], -1, Integer::sum) == 0) {
                            cnt.remove(logs[j][0]);
                        }
                        j++;
                    }
                    ans[i] = n - cnt.size();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(sort(n) + sort(q) + qlog n)，空间 O(n + q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2747.%20Count%20Zero%20Request%20Servers
     */
    public static class Method2 {
        public static class Solution {
          public int[] countServers(int n, int[][] logs, int x, int[] queries) {
            int[] ans = new int[queries.length];
            int[] count = new int[n + 1];

            Arrays.sort(logs, Comparator.comparingInt(log -> log[1]));

            int i = 0;
            int j = 0;
            int servers = 0;

            // For each query, we care about logs[i..j].
            for (IndexedQuery indexedQuery : getIndexedQueries(queries)) {
              final int queryIndex = indexedQuery.queryIndex;
              final int query = indexedQuery.query;
              for (; j < logs.length && logs[j][1] <= query; ++j)
                if (++count[logs[j][0]] == 1)
                  ++servers;
              for (; i < logs.length && logs[i][1] < query - x; ++i)
                if (--count[logs[i][0]] == 0)
                  --servers;
              ans[queryIndex] = n - servers;
            }

            return ans;
          }

          private record IndexedQuery(int queryIndex, int query){};

          private IndexedQuery[] getIndexedQueries(int[] queries) {
            IndexedQuery[] indexedQueries = new IndexedQuery[queries.length];
            for (int i = 0; i < queries.length; ++i)
              indexedQueries[i] = new IndexedQuery(i, queries[i]);
            // 直接重排 indexedQueries 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(indexedQueries, Comparator.comparingInt(IndexedQuery::query));
            return indexedQueries;
          }
        }
    }


    /**
     * 解法 3 · 有序集合
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2747.java
     */
    public static class Method3 {
        public static class Solution {
        /**
         * This is my completely original solution, but got TLE at
         * 2122 / 3129 testcases passed
         */
        public int[] countServers(int n, int[][] logs, int x, int[] queries) {
            TreeSet<Integer>[] treeSets = new TreeSet[n + 1];
            for (int[] log : logs) {
                // 样例 1 中，观察本行执行后 serverId 的变化（节选）  1 → 2 → 1。
                int serverId = log[0];
                int time = log[1];
                if (treeSets[serverId] == null) {
                    treeSets[serverId] = new TreeSet<>();
                }
                treeSets[serverId].add(time);
            }

            int[] ans = new int[queries.length];
            for (int i = 0; i < queries.length; i++) {
                int begin = queries[i] - x;
                int end = queries[i];
                int inDurationCount = 0;
                for (int j = 1; j <= n; j++) {
                    if (hasReceivedRequest(treeSets[j], begin, end)) {
                        inDurationCount++;
                    }
                }
                ans[i] = n - inDurationCount;
            }
            return ans;
        }

        private boolean hasReceivedRequest(TreeSet<Integer> treeSet, int begin, int end) {
            if (treeSet == null) {
                return false;
            }
            TreeSet<Integer> copy = new TreeSet<>(treeSet);
            Iterator<Integer> iter = copy.iterator();
            while (iter.hasNext()) {
                int time = iter.next();
                iter.remove();
                if (time >= begin && time <= end) {
                    return true;
                }
            }
            return false;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2747, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2747,\"name\":\"countServers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[1,3],[2,6],[1,5]],5,[10,11]],\"expected\":[1,2]},{\"inputs\":[3,[[2,4],[2,1],[1,2],[3,1]],2,[3,4]],\"expected\":[0,1]}]}";
}
