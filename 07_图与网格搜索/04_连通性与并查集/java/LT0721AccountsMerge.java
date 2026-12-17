package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 721 · 账户合并 / Accounts Merge · Medium
 * 配套笔记  ../LT_0721_图与网格搜索_账户合并.md
 * 同邮箱触发账户合并，注意名字相同不代表同一人。
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #237
 * https://leetcode.cn/problems/accounts-merge/
 * 并查集 + 哈希表、深度优先搜索、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0721.Accounts%20Merge/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/accounts-merge.md
 */
public class LT0721AccountsMerge {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        return new Method1.Solution().accountsMerge(accounts);
    }

    public List<List<String>> accountsMergeV2(List<List<String>> accounts) {
        return new Method2.Solution().accountsMerge(accounts);
    }

    public List<List<String>> accountsMergeV3(List<List<String>> accounts) {
        return new Method3.Solution().accountsMerge(accounts);
    }

    /**
     * 解法 1 · 并查集 + 哈希表
     * 同一人的多个账户会通过共享邮箱连通，需要按人合并邮箱并排序。账户数约 $1000$，若两两比较邮箱集合，既慢也难维护姓名。 连通关系发生在「账户」这一层：两个账户只要出现同一个邮箱就应合并。并查集按账户下标连边，邮箱到首次出现账户的映射用来发现这条边。 合并后再按根下标把邮箱收入集合，姓名取该根账户的名字，最后对邮箱排序输出。查找带路径压缩，总代价接近线性对数。 根据题目描述，我们可以使用并查集，将具有相同邮箱地址的账户合并在一起。 我们首先遍历所有的账户，对于第 $i$ 个账户，我们遍历其所有的邮箱地址，如果该邮箱地址在哈希表 $d$ 中出现过，则使用并查集，将该账户的编号 $i$ 与之前出现过的邮箱地址所属的账户编号进行合并；否则，将该邮箱地址与账户的编号 $i$ 进行映射。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为账户的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0721.Accounts%20Merge/README.md
     */
    public static class Method1 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                // 同一人的多个账户会通过共享邮箱连通，需要按人合并邮箱并排序。账户数约 1000，若两两比较邮箱集合，既慢也难维护姓名。 连通关系发生在「账户」这一层：两个账户只要出现同一个邮箱就应合并。并查集按账户下标连边，邮箱到首次出现账户的映射用来发现这条边。 合并后再按根下标把邮箱收入集合，姓名取该根账户的名字，最后对邮箱排序输出。查找带路径压缩，总代价接近线性对数。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public List<List<String>> accountsMerge(List<List<String>> accounts) {
                int n = accounts.size();
                UnionFind uf = new UnionFind(n);
                Map<String, Integer> d = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    for (int j = 1; j < accounts.get(i).size(); ++j) {
                        String email = accounts.get(i).get(j);
                        if (d.containsKey(email)) {
                            uf.union(i, d.get(email));
                        } else {
                            d.put(email, i);
                        }
                    }
                }
                Map<Integer, Set<String>> g = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    int root = uf.find(i);
                    // 2. 只有第一次遇到键 root 才创建并写入 g，后续操作都复用同一份值。
                    g.computeIfAbsent(root, k -> new HashSet<>())
                        .addAll(accounts.get(i).subList(1, accounts.get(i).size()));
                }
                List<List<String>> ans = new ArrayList<>();
                for (Map.Entry<Integer, Set<String>> e : g.entrySet()) {
                    List<String> emails = new ArrayList<>(e.getValue());
                    Collections.sort(emails);
                    ans.add(new ArrayList<>());
                    ans.get(ans.size() - 1).add(accounts.get(e.getKey()).get(0));
                    ans.get(ans.size() - 1).addAll(emails);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * This is a graph connectivity problem in disguise. If two accounts share an email, they belong to the same person and should be merged. We can model this as a graph where emails are nodes, and emails within the same account are connected by edges. Finding all emails belonging to one person becomes finding all nodes in a connected component. `dfs` naturally explores an entire component, collecting all connected emails.
     * 时间: O((n * m)log (n * m)) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/accounts-merge.md
     */
    public static class Method2 {
        public static class Solution {
            private Map<String, Integer> emailIdx = new HashMap<>(); // email -> id
            private List<String> emails = new ArrayList<>(); // set of emails of all accounts
            private Map<Integer, Integer> emailToAcc = new HashMap<>(); // email_index -> account_Id
            private List<List<Integer>> adj;
            private Map<Integer, List<String>> emailGroup = new HashMap<>(); // index of acc -> list of emails
            private boolean[] visited;

            public List<List<String>> accountsMerge(List<List<String>> accounts) {
                int n = accounts.size();
                int m = 0;

                // Build email index and mappings
                for (int accId = 0; accId < n; accId++) {
                    List<String> account = accounts.get(accId);
                    for (int i = 1; i < account.size(); i++) {
                        String email = account.get(i);
                        if (!emailIdx.containsKey(email)) {
                            emails.add(email);
                            emailIdx.put(email, m);
                            // 1. 样例 1 中，观察本行执行后 emailToAcc 的变化（节选）  {0:0} → {0:0,1:0} → {0:0,1:0,2:1} → {0:0,1:0,2:1,3:2}。
                            emailToAcc.put(m, accId);
                            m++;
                        }
                    }
                }

                // Build adjacency list
                adj = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    adj.add(new ArrayList<>());
                }
                for (List<String> account : accounts) {
                    for (int i = 2; i < account.size(); i++) {
                        int id1 = emailIdx.get(account.get(i));
                        int id2 = emailIdx.get(account.get(i - 1));
                        adj.get(id1).add(id2);
                        adj.get(id2).add(id1);
                    }
                }

                // Initialize visited array
                visited = new boolean[m];

                // DFS traversal
                for (int i = 0; i < m; i++) {
                    if (!visited[i]) {
                        int accId = emailToAcc.get(i);
                        emailGroup.putIfAbsent(accId, new ArrayList<>());
                        dfs(i, accId);
                    }
                }

                // Build result
                List<List<String>> res = new ArrayList<>();
                for (int accId : emailGroup.keySet()) {
                    List<String> group = emailGroup.get(accId);
                    Collections.sort(group);
                    List<String> merged = new ArrayList<>();
                    merged.add(accounts.get(accId).get(0));
                    merged.addAll(group);
                    res.add(merged);
                }

                return res;
            }

            private void dfs(int node, int accId) {
                // 2. 记录已访问的位置 node。若其他路径也能到达这里，需要判断标记的有效期。
                visited[node] = true;
                emailGroup.get(accId).add(emails.get(node));
                for (int neighbor : adj.get(node)) {
                    if (!visited[neighbor]) {
                        dfs(neighbor, accId);
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * `bfs` provides an alternative way to explore connected components. Starting from any unvisited email, we use a queue to visit all reachable emails level by level. Each email we dequeue gets added to the current component, and its unvisited neighbors are enqueued. The result is the same as `dfs`, but `bfs` uses iteration with a queue instead of recursion.
     * 时间: O((n * m)log (n * m)) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/accounts-merge.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<String, Integer> emailIdx = new HashMap<>(); // email -> id
            private List<String> emails = new ArrayList<>(); // set of emails of all accounts
            private Map<Integer, Integer> emailToAcc = new HashMap<>(); // email_index -> account_Id
            private List<List<Integer>> adj;
            private Map<Integer, List<String>> emailGroup = new HashMap<>(); // index of acc -> list of emails
            private boolean[] visited;

            public List<List<String>> accountsMerge(List<List<String>> accounts) {
                int n = accounts.size();
                int m = 0;

                // Build email index and mappings
                for (int accId = 0; accId < n; accId++) {
                    List<String> account = accounts.get(accId);
                    for (int i = 1; i < account.size(); i++) {
                        String email = account.get(i);
                        if (!emailIdx.containsKey(email)) {
                            emails.add(email);
                            emailIdx.put(email, m);
                            // 1. 样例 1 中，观察本行执行后 emailToAcc 的变化（节选）  {0:0} → {0:0,1:0} → {0:0,1:0,2:1} → {0:0,1:0,2:1,3:2}。
                            emailToAcc.put(m, accId);
                            m++;
                        }
                    }
                }

                // Build adjacency list
                adj = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    adj.add(new ArrayList<>());
                }
                for (List<String> account : accounts) {
                    for (int i = 2; i < account.size(); i++) {
                        int id1 = emailIdx.get(account.get(i));
                        int id2 = emailIdx.get(account.get(i - 1));
                        adj.get(id1).add(id2);
                        adj.get(id2).add(id1);
                    }
                }

                // Initialize visited array
                visited = new boolean[m];

                // BFS traversal
                for (int i = 0; i < m; i++) {
                    if (!visited[i]) {
                        int accId = emailToAcc.get(i);
                        emailGroup.putIfAbsent(accId, new ArrayList<>());
                        bfs(i, accId);
                    }
                }

                // Build result
                List<List<String>> res = new ArrayList<>();
                for (int accId : emailGroup.keySet()) {
                    List<String> group = emailGroup.get(accId);
                    Collections.sort(group);
                    List<String> merged = new ArrayList<>();
                    merged.add(accounts.get(accId).get(0));
                    merged.addAll(group);
                    res.add(merged);
                }

                return res;
            }

            private void bfs(int start, int accId) {
                Queue<Integer> queue = new LinkedList<>();
                queue.offer(start);
                // 2. 记录已访问的位置 start。若其他路径也能到达这里，需要判断标记的有效期。
                visited[start] = true;

                while (!queue.isEmpty()) {
                    int node = queue.poll();
                    emailGroup.get(accId).add(emails.get(node));
                    for (int neighbor : adj.get(node)) {
                        if (!visited[neighbor]) {
                            // 3. 记录已访问的位置 neighbor。若其他路径也能到达这里，需要判断标记的有效期。
                            visited[neighbor] = true;
                            queue.offer(neighbor);
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(721, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":721,\"name\":\"accountsMerge\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"John\",\"johnsmith@mail.com\",\"john_newyork@mail.com\"],[\"John\",\"johnsmith@mail.com\",\"john00@mail.com\"],[\"Mary\",\"mary@mail.com\"],[\"John\",\"johnnybravo@mail.com\"]]],\"expected\":[[\"John\",\"john00@mail.com\",\"john_newyork@mail.com\",\"johnsmith@mail.com\"],[\"Mary\",\"mary@mail.com\"],[\"John\",\"johnnybravo@mail.com\"]]},{\"inputs\":[[[\"Gabe\",\"Gabe0@m.co\",\"Gabe3@m.co\",\"Gabe1@m.co\"],[\"Kevin\",\"Kevin3@m.co\",\"Kevin5@m.co\",\"Kevin0@m.co\"],[\"Ethan\",\"Ethan5@m.co\",\"Ethan4@m.co\",\"Ethan0@m.co\"],[\"Hanzo\",\"Hanzo3@m.co\",\"Hanzo1@m.co\",\"Hanzo0@m.co\"],[\"Fern\",\"Fern5@m.co\",\"Fern1@m.co\",\"Fern0@m.co\"]]],\"expected\":[[\"Ethan\",\"Ethan0@m.co\",\"Ethan4@m.co\",\"Ethan5@m.co\"],[\"Gabe\",\"Gabe0@m.co\",\"Gabe1@m.co\",\"Gabe3@m.co\"],[\"Hanzo\",\"Hanzo0@m.co\",\"Hanzo1@m.co\",\"Hanzo3@m.co\"],[\"Kevin\",\"Kevin0@m.co\",\"Kevin3@m.co\",\"Kevin5@m.co\"],[\"Fern\",\"Fern0@m.co\",\"Fern1@m.co\",\"Fern5@m.co\"]]}]}";
}
