package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ArrayDeque;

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
 * LeetCode 3629 · 通过质数传送到达终点的最少跳跃次数 / Minimum Jumps to Reach End via Prime Teleportation · Medium
 * 配套笔记  ../LT_3629_图与网格搜索_通过质数传送到达终点的最少跳跃次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,4,6]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #947
 * https://leetcode.cn/problems/minimum-jumps-to-reach-end-via-prime-teleportation/
 * 预处理 + BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3629.Minimum%20Jumps%20to%20Reach%20End%20via%20Prime%20Teleportation/README.md
 */
public class LT3629MinimumJumpsToReachEndViaPrimeTeleportation {
    public int minJumps(int[] nums) {
        return new Method1.Solution().minJumps(nums);
    }

    /**
     * 解法 1 · 预处理 + BFS
     * 从 $i$ 可走到相邻下标，或传送到所有满足 $p\mid nums[j]$ 的 $j$（ $p$ 为 $nums[i]$ 的质因子且 $p$ 为质数）。最短步数是无权图 BFS。 若每次按值扫描全数组， $n$ 与值域都会使边数爆炸。预处理每个数的质因子，按质数 $p$ 收集可被传送到的下标列表 $g[p]$。 BFS 扩展 $i\pm 1$ 以及 $g[nums[i]]$，并在首次使用后清空该列表，同一质数只扩展一次。到达 $n-1$ 的层数即为答案。 我们首先预处理出 $10^6$ 内的每个数的质因数列表，记录在 $factors$ 中。 然后我们构建一个图 $g$，对于每个下标 $i$ 和 $p \in factors[nums[i]]$，我们将 $i$ 加入 $g[p]$ 中。这样我们就得到了每个质数 $p$ 可以传送到的下标列表。 接下来我们使用广度优先搜索来求解最少跳跃次数。
     * 时间复杂度 O(n log M)，空间复杂度 O(n log M)。其中 n 是数组的长度，而 M 是数组中元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3629.Minimum%20Jumps%20to%20Reach%20End%20via%20Prime%20Teleportation/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int mx = 1000001;
            private static final List<Integer>[] factors = new List[mx];

            static {
                for (int i = 0; i < mx; i++) {
                    factors[i] = new ArrayList<>();
                }
                for (int i = 2; i < mx; i++) {
                    if (factors[i].isEmpty()) {
                        for (int j = i; j < mx; j += i) {
                            factors[j].add(i);
                        }
                    }
                }
            }

            public int minJumps(int[] nums) {
                // 从 i 可走到相邻下标，或传送到所有满足 p\mid nums[j] 的 j（ p 为 nums[i] 的质因子且 p 为质数）。最短步数是无权图 BFS。 若每次按值扫描全数组， n 与值域都会使边数爆炸。预处理每个数的质因子，按质数 p 收集可被传送到的下标列表 g[p]。 BFS 扩展 i\pm 1 以及 g[nums[i]]，并在首次使用后清空该列表，同一质数只扩展一次。到达 n-1 的层数即为答案。
                int n = nums.length;
                Map<Integer, List<Integer>> g = new HashMap<>();
                for (int i = 0; i < n; i++) {
                    int x = nums[i];
                    for (int p : factors[x]) {
                        // 1. 只有第一次遇到键 p 才创建并写入 g，后续操作都复用同一份值。
                        g.computeIfAbsent(p, k -> new ArrayList<>()).add(i);
                    }
                }
                int ans = 0;
                boolean[] vis = new boolean[n];
                // 2. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
                vis[0] = true;
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(0);
                while (true) {
                    Deque<Integer> nq = new ArrayDeque<>();
                    for (int i : q) {
                        if (i == n - 1) {
                            return ans;
                        }
                        List<Integer> idx = g.getOrDefault(nums[i], new ArrayList<>());
                        // 3. 样例 1 中，观察本行执行后 idx 的变化（节选）  [1] → [1,2,3,2] → [3]。
                        idx.add(i + 1);
                        if (i > 0) {
                            idx.add(i - 1);
                        }
                        for (int j : idx) {
                            if (!vis[j]) {
                                // 4. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[j] = true;
                                nq.offer(j);
                            }
                        }
                        idx.clear();
                    }
                    q = nq;
                    ans++;
                }
            }
        }
    }


    /**
     * 解法 2 · 队列
     * 与首解相比，省去散列表。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3629_minimum_jumps_to_reach_end_via_prime_teleportation/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minJumps(int[] nums) {
                int n = nums.length;
                if (n == 1) {
                    return 0;
                }
                int maxVal = 0;
                for (int v : nums) {
                    // 1. maxVal 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                    maxVal = Math.max(maxVal, v);
                }
                boolean[] isPrime = sieve(maxVal);
                @SuppressWarnings("unchecked")
                ArrayList<Integer>[] posOfValue = new ArrayList[maxVal + 1];
                for (int i = 0; i < n; i++) {
                    int v = nums[i];
                    if (posOfValue[v] == null) {
                        posOfValue[v] = new ArrayList<>();
                    }
                    posOfValue[v].add(i);
                }
                boolean[] primeProcessed = new boolean[maxVal + 1];
                int[] dist = new int[n];
                Arrays.fill(dist, -1);
                ArrayDeque<Integer> q = new ArrayDeque<>();
                q.add(0);
                dist[0] = 0;
                while (!q.isEmpty()) {
                    int i = q.poll();
                    // 2. 样例 1 中，观察本行执行后 d 的变化（节选）  0 → 1 → 2 → 2。
                    int d = dist[i];
                    if (i == n - 1) {
                        return d;
                    }
                    if (i + 1 < n && dist[i + 1] == -1) {
                        dist[i + 1] = d + 1;
                        q.add(i + 1);
                    }
                    if (i - 1 >= 0 && dist[i - 1] == -1) {
                        dist[i - 1] = d + 1;
                        q.add(i - 1);
                    }
                    int v = nums[i];
                    if (v <= maxVal && isPrime[v] && !primeProcessed[v]) {
                        for (int mult = v; mult <= maxVal; mult += v) {
                            ArrayList<Integer> list = posOfValue[mult];
                            if (list != null) {
                                for (int idx : list) {
                                    if (dist[idx] == -1) {
                                        dist[idx] = d + 1;
                                        q.add(idx);
                                    }
                                }
                            }
                        }
                        primeProcessed[v] = true;
                    }
                }
                return -1;
            }

            private boolean[] sieve(int n) {
                boolean[] prime = new boolean[n + 1];
                if (n >= 2) {
                    Arrays.fill(prime, true);
                }
                if (n >= 0) {
                    prime[0] = false;
                }
                if (n >= 1) {
                    prime[1] = false;
                }
                for (int i = 2; (long) i * i <= n; i++) {
                    if (prime[i]) {
                        for (int j = i * i; j <= n; j += i) {
                            prime[j] = false;
                        }
                    }
                }
                return prime;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3629, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3629,\"name\":\"minJumps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,4,6]],\"expected\":2},{\"inputs\":[[2,3,4,7,9]],\"expected\":2},{\"inputs\":[[4,6,5,8]],\"expected\":3}]}";
}
