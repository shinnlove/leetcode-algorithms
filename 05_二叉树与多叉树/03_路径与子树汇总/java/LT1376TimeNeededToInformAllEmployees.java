package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 1376 · 通知所有员工所需的时间 / Time Needed to Inform All Employees · Medium
 * 配套笔记  ../LT_1376_二叉树与多叉树_通知所有员工所需的时间.md
 * DFS：树形汇报关系下，从负责人把消息传到全员的时间，边权为该员工的通知耗时。 n \le 10^5，不能对每个叶子单独累加路径。
 * 手算样例 1（参数列表 → 参考结果）  [1,0,[-1],[0]] → 0
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1057
 * https://leetcode.cn/problems/time-needed-to-inform-all-employees/
 * DFS、显式栈、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1376.Time%20Needed%20to%20Inform%20All%20Employees/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-inform-all-employees.md
 */
public class LT1376TimeNeededToInformAllEmployees {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        return new Method1.Solution().numOfMinutes(n, headID, manager, informTime);
    }

    public int numOfMinutesV2(int n, int headID, int[] manager, int[] informTime) {
        return new Method2.Solution().numOfMinutes(n, headID, manager, informTime);
    }

    public int numOfMinutesV3(int n, int headID, int[] manager, int[] informTime) {
        return new Method3.Solution().numOfMinutes(n, headID, manager, informTime);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(headID) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 树形汇报关系下，从负责人把消息传到全员的时间，边权为该员工的通知耗时。 $n ≤ 10^5$，不能对每个叶子单独累加路径。建出下属邻接表后， $dfs(i)$ 为 $i$ 通知完其整棵下属树的时间，等于 $informTime[i]$ 加上各直接下属 $dfs(j)$ 的最大者。答案为 $dfs(headID)$。 我们先根据 $manager$ 数组构建邻接表 $g$，其中 $g[i]$ 表示员工 $i$ 的所有直接下属。 接下来，我们设计一个函数 $dfs(i)$，表示从员工 $i$ 开始，将消息通知给他的所有下属（包括直接下属、间接下属）所需要的时间，那么答案就是 $dfs(headID)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为员工数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1376.Time%20Needed%20to%20Inform%20All%20Employees/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int[] informTime;

            public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
                // 树形汇报关系下，从负责人把消息传到全员的时间，边权为该员工的通知耗时。 n \le 10^5，不能对每个叶子单独累加路径。建出下属邻接表后， dfs(i) 为 i 通知完其整棵下属树的时间，等于 informTime[i] 加上各直接下属 dfs(j) 的最大者。答案为 dfs(headID)。
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                this.informTime = informTime;
                for (int i = 0; i < n; ++i) {
                    if (manager[i] >= 0) {
                        g[manager[i]].add(i);
                    }
                }
                return dfs(headID);
            }

            private int dfs(int i) {
                int ans = 0;
                for (int j : g[i]) {
                    // ans 是滚动维护的历史最大值。新候选 dfs(j) + informTime[i] 不能改进时保留原值。
                    ans = Math.max(ans, dfs(j) + informTime[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * 公司的汇报关系是一棵以负责人为根的树，一条边的耗时是该员工的通知时间。 $n ≤ 10^5$，从负责人递归统计每棵下属树的耗时，链上的调用深度就是 $n$，会超出递归栈。 员工 $i$ 通知完整棵下属树的时间，等于他自己的通知耗时加上直接下属中最慢的那一棵。叶子没有下属，时间是 $0$。这个值只依赖子节点已经算完的结果。 显式栈从 $headID$ 出发，按 $(\text{员工}, \text{状态})$ 做后序。进入时先压出栈标记再压下属，离开时取 $informTime[i] + time[j]$ 的最大值。负责人的时间就是答案。 我们先根据 $manager$ 数组构建邻接表 $g$，其中 $g[i]$ 表示员工 $i$ 的所有直接下属。 员工 $i$ 通知完整棵下属树所需的时间，等于 $informTime[i]$ 加上各直接下属对应时间的最大值；没有下属时这个时间是 $0$。用显式栈从 $headID$ 做后序，离开节点时写入该时间。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为员工数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1376.Time%20Needed%20to%20Inform%20All%20Employees/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
                // 公司的汇报关系是一棵以负责人为根的树，一条边的耗时是该员工的通知时间。 n \le 10^5，从负责人递归统计每棵下属树的耗时，链上的调用深度就是 n，会超出递归栈。 员工 i 通知完整棵下属树的时间，等于他自己的通知耗时加上直接下属中最慢的那一棵。叶子没有下属，时间是 0。这个值只依赖子节点已经算完的结果。 显式栈从 headID 出发，按 (员工, 状态) 做后序。进入时先压出栈标记再压下属，离开时取 informTime[i] + time[j] 的最大值。负责人的时间就是答案。
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    if (manager[i] >= 0) {
                        g[manager[i]].add(i);
                    }
                }
                int[] time = new int[n];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {headID, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], state = cur[1];
                    if (state == 0) {
                        stk.push(new int[] {i, 1});
                        for (int j : g[i]) {
                            stk.push(new int[] {j, 0});
                        }
                    } else {
                        int ans = 0;
                        for (int j : g[i]) {
                            // ans 是滚动维护的历史最大值。新候选 time[j] + informTime[i] 不能改进时保留原值。
                            ans = Math.max(ans, time[j] + informTime[i]);
                        }
                        time[i] = ans;
                    }
                }
                return time[headID];
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * Instead of using recursion, we can traverse the tree level by level using `bfs`. We process nodes in waves, tracking the time at which each employee receives the news. The maximum time across all employees gives us the answer. Each node in the queue stores both the employee ID and the time at which they were informed. When we process a node, we inform all their direct reports, adding the manager's inform time to compute whe…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-inform-all-employees.md
     */
    public static class Method3 {
        public static class Solution {
            public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
                Map<Integer, List<Integer>> adj = new HashMap<>();
                for (int i = 0; i < n; i++) {
                    adj.computeIfAbsent(manager[i], k -> new ArrayList<>()).add(i);
                }

                Queue<int[]> queue = new LinkedList<>();
                queue.add(new int[]{headID, 0});
                int res = 0;

                while (!queue.isEmpty()) {
                    int[] curr = queue.poll();
                    int id = curr[0], time = curr[1];
                    // res 是滚动维护的历史最大值。新候选 time 不能改进时保留原值。
                    res = Math.max(res, time);
                    for (int emp : adj.getOrDefault(id, new ArrayList<>())) {
                        queue.add(new int[]{emp, time + informTime[id]});
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1376, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1376,\"name\":\"numOfMinutes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,0,[-1],[0]],\"expected\":0},{\"inputs\":[6,2,[2,2,-1,2,2,2],[0,0,1,0,0,0]],\"expected\":1}]}";
}
