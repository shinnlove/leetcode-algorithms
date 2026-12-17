package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 582 · 杀掉进程 / Kill Process · Medium
 * 配套笔记  ../LT_0582_二叉树与多叉树_杀掉进程.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,10,5],[3,0,5,3],5] → [5,10]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1926
 * https://leetcode.cn/problems/kill-process/
 * DFS、显式栈、Tree 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0582.Kill%20Process/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kill-process.md
 */
public class LT0582KillProcess {
    public List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
        return new Method1.Solution().killProcess(pid, ppid, kill);
    }

    public List<Integer> killProcessV2(List<Integer> pid, List<Integer> ppid, int kill) {
        return new Method2.Solution().killProcess(pid, ppid, kill);
    }

    public List < Integer > killProcessV3(List < Integer > pid, List < Integer > ppid, int kill) {
        return new Method3.Solution().killProcess(pid, ppid, kill);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(kill) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 杀掉一个进程会杀掉它的整棵子进程树。父子关系由两个平行数组给出，宜先建成邻接表。 $g[p]$ 存 $p$ 的孩子。从 $kill$ 出发 DFS/BFS，沿子边收集全部节点。每个进程至多进入一次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是进程的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0582.Kill%20Process/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Integer, List<Integer>> g = new HashMap<>();
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
                int n = pid.size();
                for (int i = 0; i < n; ++i) {
                    g.computeIfAbsent(ppid.get(i), k -> new ArrayList<>()).add(pid.get(i));
                }
                dfs(kill);
                return ans;
            }

            private void dfs(int i) {
                // 样例 1 中，观察本行执行后 ans 的变化（节选）  [5] → [5,10]。
                ans.add(i);
                for (int j : g.getOrDefault(i, Collections.emptyList())) {
                    dfs(j);
                }
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * 杀掉一个进程会把它的全部后代一起杀掉。父子关系由两个平行数组给出， $n$ 最大为 $5 × 10^4$，先建成每个进程的子进程列表更方便遍历。沿一条父子链递归收集时，调用深度等于进程数，链长达到 $1000$ 就会超出 Python 的递归上限。因此用栈保存待访问的进程：弹出时记入答案，再把子进程按相反顺序压入，收集顺序就与沿子列表的先序遍历相同。树没有环，每个进程只入栈一次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是进程的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0582.Kill%20Process/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
                Map<Integer, List<Integer>> g = new HashMap<>();
                int n = pid.size();
                for (int i = 0; i < n; ++i) {
                    g.computeIfAbsent(ppid.get(i), k -> new ArrayList<>()).add(pid.get(i));
                }
                List<Integer> ans = new ArrayList<>();
                Deque<Integer> stk = new ArrayDeque<>();
                stk.push(kill);
                while (!stk.isEmpty()) {
                    int i = stk.pop();
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [5] → [5,10]。
                    ans.add(i);
                    List<Integer> children = g.getOrDefault(i, List.of());
                    for (int k = children.size() - 1; k >= 0; --k) {
                        stk.push(children.get(k));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Tree 模拟
     * Instead of repeatedly scanning arrays, we can build an actual tree structure upfront. By creating node objects with parent-child relationships, we transform the implicit tree (represented by parallel arrays) into an explicit one. Once built, collecting all descendants becomes a simple tree traversal.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kill-process.md
     */
    public static class Method3 {
        public static class Solution {

            class Node {
                int val;
                List < Node > children = new ArrayList < > ();
            }

            public List < Integer > killProcess(List < Integer > pid, List < Integer > ppid, int kill) {
                HashMap < Integer, Node > map = new HashMap < > ();
                for (int id: pid) {
                    Node node = new Node();
                    node.val = id;
                    map.put(id, node);
                }
                for (int i = 0; i < ppid.size(); i++) {
                    if (ppid.get(i) > 0) {
                        Node par = map.get(ppid.get(i));
                        par.children.add(map.get(pid.get(i)));
                    }
                }
                List < Integer > l = new ArrayList < > ();
                l.add(kill);
                getAllChildren(map.get(kill), l);
                return l;
            }

            public void getAllChildren(Node pn, List < Integer > l) {
                for (Node n: pn.children) {
                    l.add(n.val);
                    getAllChildren(n, l);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(582, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":582,\"name\":\"killProcess\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,10,5],[3,0,5,3],5],\"expected\":[5,10]},{\"inputs\":[[1],[0],1],\"expected\":[1]}]}";
}
