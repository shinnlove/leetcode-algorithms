package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 332 · 重新安排行程 / Reconstruct Itinerary · Hard
 * 配套笔记  ../LT_0332_图与网格搜索_重新安排行程.md
 * 要求用完每张机票一次，是欧拉路径而非普通 DFS 到达。
 * 手算样例 1（参数列表 → 参考结果）  [[["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]] → ["JFK","MUC","LHR","SFO","SJC"]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #403
 * https://leetcode.cn/problems/reconstruct-itinerary/
 * 欧拉路径、Hierholzer's Algorithm (Iteration)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0332.Reconstruct%20Itinerary/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
 */
public class LT0332ReconstructItinerary {
    public List<String> findItinerary(List<List<String>> tickets) {
        return new Method1.Solution().findItinerary(tickets);
    }

    public List<String> findItineraryV2(List<List<String>> tickets) {
        return new Method2.Solution().findItinerary(tickets);
    }

    /**
     * 解法 1 · 欧拉路径
     * 以 dfs("JFK") 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每张机票用且仅用一次，行程字典序最小。这是有向图的欧拉路径，Hierholzer 从 `JFK` 出发即可。 先按终点逆序存边，弹出时即得字典序最小的下一条。后序把结点写入答案再反转，保证死胡同先记下、主干后走。题目保证有解。 题目实际上是给定 $n$ 个点和 $m$ 条边，要求从指定的起点出发，经过所有的边恰好一次，使得路径字典序最小。这是一个典型的欧拉路径问题。 由于本题保证了至少存在一种合理的行程，因此，我们直接利用 Hierholzer 算法，输出从起点出发的欧拉路径即可。
     * 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 是边的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0332.Reconstruct%20Itinerary/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<String, List<String>> g = new HashMap<>();
            private List<String> ans = new ArrayList<>();

            public List<String> findItinerary(List<List<String>> tickets) {
                // 每张机票用且仅用一次，行程字典序最小。这是有向图的欧拉路径，Hierholzer 从 JFK 出发即可。 先按终点逆序存边，弹出时即得字典序最小的下一条。后序把结点写入答案再反转，保证死胡同先记下、主干后走。题目保证有解。
                Collections.sort(tickets, (a, b) -> b.get(1).compareTo(a.get(1)));
                for (List<String> ticket : tickets) {
                    g.computeIfAbsent(ticket.get(0), k -> new ArrayList<>()).add(ticket.get(1));
                }
                dfs("JFK");
                Collections.reverse(ans);
                return ans;
            }

            private void dfs(String f) {
                while (g.containsKey(f) && !g.get(f).isEmpty()) {
                    String t = g.get(f).remove(g.get(f).size() - 1);
                    dfs(t);
                }
                // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["SJC"] → ["SJC","SFO"] → ["SJC","SFO","LHR"] → ["SJC","SFO","LHR","MUC"]。
                ans.add(f);
            }
        }
    }

    /**
     * 解法 2 · Hierholzer's Algorithm (迭代推进)
     * This is the iterative version of Hierholzer’s Algorithm for finding an Eulerian Path. We must: - use every ticket exactly once, - start from `"JFK"`, - and return the lexicographically smallest valid itinerary. Instead of recursion, we simulate the DFS using a stack: - Keep moving forward while tickets exist. - When stuck (no outgoing flights), backtrack and record the airport. Key idea: > Airports are added to the answer o…
     * 时间: O(Elog E) 空间: O(E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> findItinerary(List<List<String>> tickets) {
                Map<String, PriorityQueue<String>> adj = new HashMap<>();
                for (List<String> ticket : tickets) {
                    adj.computeIfAbsent(ticket.get(0),
                    k -> new PriorityQueue<>()).add(ticket.get(1));
                }

                LinkedList<String> res = new LinkedList<>();
                Stack<String> stack = new Stack<>();
                stack.push("JFK");

                while (!stack.isEmpty()) {
                    // 样例 1 中，观察本行执行后 curr 的变化（节选）  "JFK" → "MUC" → "LHR" → "SFO"。
                    String curr = stack.peek();
                    if (!adj.containsKey(curr) || adj.get(curr).isEmpty()) {
                        res.addFirst(stack.pop());
                    } else {
                        stack.push(adj.get(curr).poll());
                    }
                }

                return res;
            }
        }
    }


    /**
     * 解法 3 · Hierholzer's Algorithm (递归)
     * This problem is an Eulerian Path problem: we must use every ticket exactly once and form a valid path starting from `"JFK"`. Hierholzer's Algorithm builds such a path by: - always taking an available edge, - going as deep as possible, - and adding airports to the answer only when no outgoing edges remain. To ensure the lexicographically smallest itinerary: - we sort tickets, - and always pick the smallest destination first.…
     * 时间: O(Elog E) 空间: O(E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
     */
    public static class Method3 {
        public static class Solution {
            public List<String> findItinerary(List<List<String>> tickets) {
                Map<String, PriorityQueue<String>> adj = new HashMap<>();
                for (List<String> ticket : tickets) {
                    // 1. 样例 1 中，观察本行执行后 src 的变化（节选）  "MUC" → "JFK" → "SFO" → "LHR"。
                    String src = ticket.get(0);
                    String dst = ticket.get(1);
                    // 2. 只有第一次遇到键 src 才创建并写入 adj，后续操作都复用同一份值。
                    adj.computeIfAbsent(src, k -> new PriorityQueue<>()).offer(dst);
                }

                List<String> res = new ArrayList<>();
                dfs(adj, "JFK", res);

                Collections.reverse(res);
                return res;
            }

            private void dfs(Map<String, PriorityQueue<String>> adj,
                             String src, List<String> res) {
                PriorityQueue<String> queue = adj.get(src);
                while (queue != null && !queue.isEmpty()) {
                    String dst = queue.poll();
                    dfs(adj, dst, res);
                }
                res.add(src);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(332, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":332,\"name\":\"findItinerary\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"MUC\",\"LHR\"],[\"JFK\",\"MUC\"],[\"SFO\",\"SJC\"],[\"LHR\",\"SFO\"]]],\"expected\":[\"JFK\",\"MUC\",\"LHR\",\"SFO\",\"SJC\"]},{\"inputs\":[[[\"JFK\",\"SFO\"],[\"JFK\",\"ATL\"],[\"SFO\",\"ATL\"],[\"ATL\",\"JFK\"],[\"ATL\",\"SFO\"]]],\"expected\":[\"JFK\",\"ATL\",\"JFK\",\"SFO\",\"ATL\",\"SFO\"]}]}";
}
