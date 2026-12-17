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
 * LeetCode 841 · 钥匙和房间 / Keys and Rooms · Medium
 * 配套笔记  ../LT_0841_图与网格搜索_钥匙和房间.md
 * 从房间零遍历检查是否全部可达。
 * 手算样例 1（参数列表 → 参考结果）  [[[1],[2],[3],[]]] → true
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #200
 * https://leetcode.cn/problems/keys-and-rooms/
 * DFS、BFS、显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0841.Keys%20and%20Rooms/README.md
 */
public class LT0841KeysAndRooms {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        return new Method1.Solution().canVisitAllRooms(rooms);
    }

    public boolean canVisitAllRoomsV2(List<List<Integer>> rooms) {
        return new Method2.Solution().canVisitAllRooms(rooms);
    }

    public boolean canVisitAllRoomsV3(List<List<Integer>> rooms) {
        return new Method3.Solution().canVisitAllRooms(rooms);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 房间构成有向图，钥匙即出边，问从 $0$ 出发能否到达全部房间。 $n≤ 1000$，一次图遍历即可。 DFS 从 $0$ 沿钥匙深入，访问集合大小等于房间数则成功。 我们可以使用深度优先搜索的方法遍历整张图，统计可以到达的节点个数，并利用数组 `vis` 标记当前节点是否访问过，以防止重复访问。 最后统计访问过的节点个数，若与节点总数相同则说明可以访问所有节点，否则说明存在无法到达的节点。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为节点个数，而 m 为边的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0841.Keys%20and%20Rooms/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int cnt;
            private boolean[] vis;
            private List<List<Integer>> g;

            public boolean canVisitAllRooms(List<List<Integer>> rooms) {
                // 房间构成有向图，钥匙即出边，问从 0 出发能否到达全部房间。 n\le 1000，一次图遍历即可。 DFS 从 0 沿钥匙深入，访问集合大小等于房间数则成功。
                g = rooms;
                vis = new boolean[g.size()];
                dfs(0);
                return cnt == g.size();
            }

            private void dfs(int i) {
                if (vis[i]) {
                    return;
                }
                // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                vis[i] = true;
                ++cnt;
                for (int j : g.get(i)) {
                    dfs(j);
                }
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一沿钥匙递归扩展。房间连成一条链时，调用深度等于房间数。同一可达性也可以用队列：从 $0$ 开始，取出一把钥匙后把尚未访问的房间入队。访问标记同样去掉重复钥匙，最后比较访问数与 $n$。 我们也可以使用广度优先搜索的方法遍历整张图，用一个哈希表或者数组 `vis` 标记当前节点是否访问过，以防止重复访问。 具体地，我们定义一个队列 $q$，初始时将节点 $0$ 放入队列中，然后不断遍历队列。每次取出队首节点 $i$，如果 $i$ 被访问过则直接跳过，否则我们将其标记为已访问，然后将 $i$ 可以到达的节点加入队列中。 最后统计访问过的节点个数，若与节点总数相同则说明可以访问所有节点，否则说明存在无法到达的节点。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为节点个数，而 m 为边的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0841.Keys%20and%20Rooms/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canVisitAllRooms(List<List<Integer>> rooms) {
                // 方法一沿钥匙递归扩展。房间连成一条链时，调用深度等于房间数。同一可达性也可以用队列：从 0 开始，取出一把钥匙后把尚未访问的房间入队。访问标记同样去掉重复钥匙，最后比较访问数与 n。
                int n = rooms.size();
                boolean[] vis = new boolean[n];
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(0);
                int cnt = 0;
                while (!q.isEmpty()) {
                    int i = q.poll();
                    if (vis[i]) {
                        continue;
                    }
                    // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i] = true;
                    ++cnt;
                    for (int j : rooms.get(i)) {
                        // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [2] → [3]。
                        q.offer(j);
                    }
                }
                return cnt == n;
            }
        }
    }

    /**
     * 解法 3 · 显式栈
     * 房间构成有向图，每把钥匙是一条出边，问从 $0$ 出发能否到达全部房间。 $n ≤ 1000$，一次遍历就够。沿一条钥匙链递归时，调用深度等于房间数，链长达到 $1000$ 就会超出 Python 的递归上限。因此用栈保存待开的房间：弹出后若尚未访问就标记，再把该房间里的钥匙压入。同一房间可能被多把钥匙重复压入，标记保证只展开一次。访问过的房间数等于 $n$ 时就能打开全部门。 从房间 $0$ 开始，用显式栈遍历能到达的房间。栈里初始只有 $0$。弹出房间 $i$ 时，如果它已经访问过就跳过；否则标记为已访问，并把 $i$ 中的每把钥匙对应的房间压入栈。重复的钥匙只会让同一房间再次入栈，弹出时会被跳过。 最后检查是否每个房间都被访问过。全部访问过就返回 true，否则存在无法到达的房间。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为节点个数，而 m 为边的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0841.Keys%20and%20Rooms/README.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canVisitAllRooms(List<List<Integer>> rooms) {
                // 房间构成有向图，每把钥匙是一条出边，问从 0 出发能否到达全部房间。 n \le 1000，一次遍历就够。沿一条钥匙链递归时，调用深度等于房间数，链长达到 1000 就会超出 Python 的递归上限。因此用栈保存待开的房间：弹出后若尚未访问就标记，再把该房间里的钥匙压入。同一房间可能被多把钥匙重复压入，标记保证只展开一次。访问过的房间数等于 n 时就能打开全部门。
                int n = rooms.size();
                boolean[] vis = new boolean[n];
                Deque<Integer> stk = new ArrayDeque<>();
                stk.push(0);
                while (!stk.isEmpty()) {
                    int i = stk.pop();
                    if (vis[i]) {
                        continue;
                    }
                    // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i] = true;
                    for (int j : rooms.get(i)) {
                        // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [1] → [2] → [3]。
                        stk.push(j);
                    }
                }
                for (boolean v : vis) {
                    if (!v) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(841, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":841,\"name\":\"canVisitAllRooms\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1],[2],[3],[]]],\"expected\":true},{\"inputs\":[[[1,3],[3,0,1],[2],[0]]],\"expected\":false}]}";
}
