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
 * LeetCode 997 · 找到小镇的法官 / Find the Town Judge · Easy
 * 配套笔记  ../LT_0997_图与网格搜索_找到小镇的法官.md
 * 手算样例 1（参数列表 → 参考结果）  [2,[[1,2]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #655
 * https://leetcode.cn/problems/find-the-town-judge/
 * 计数、Indegree & Outdegree、Indegree & Outdegree (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0997.Find%20the%20Town%20Judge/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-town-judge.md
 */
public class LT0997FindTheTownJudge {
    public int findJudge(int n, int[][] trust) {
        return new Method1.Solution().findJudge(n, trust);
    }

    public int findJudgeV2(int n, int[][] trust) {
        return new Method2.Solution().findJudge(n, trust);
    }

    public int findJudgeV3(int n, int[][] trust) {
        return new Method3.Solution().findJudge(n, trust);
    }

    /**
     * 解法 1 · 计数
     * 法官不信任任何人且被其余 $n-1$ 人信任。建图找入度 $n-1$、出度 $0$ 的点即可。两次数组分别统计信任与被信任次数，一次扫描 $trust$ 后检查每个编号。 我们创建两个长度为 $n + 1$ 的数组 $cnt1$ 和 $cnt2$，分别表示每个人信任的人数和被信任的人数。 接下来，我们遍历数组 $trust$，对于每一项 $[a_i, b_i]$，我们将 $cnt1[a_i]$ 和 $cnt2[b_i]$ 分别加 $1$。 最后，我们在 $[1,..n]$ 范围内枚举每个人 $i$，如果 $cnt1[i] = 0$ 且 $cnt2[i] = n - 1$，则说明 $i$ 是小镇法官，返回 $i$ 即可。否则遍历结束后，返回 $-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 trust 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0997.Find%20the%20Town%20Judge/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findJudge(int n, int[][] trust) {
                int[] cnt1 = new int[n + 1];
                int[] cnt2 = new int[n + 1];
                for (int[] t : trust) {
                    int a = t[0], b = t[1];
                    ++cnt1[a];
                    ++cnt2[b];
                }
                for (int i = 1; i <= n; ++i) {
                    if (cnt1[i] == 0 && cnt2[i] == n - 1) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · Indegree & Outdegree
     * The town judge is trusted by everyone else but trusts nobody. In graph terms, if we model trust relationships as directed edges, the judge has an indegree of `n - 1` (everyone trusts them) and an outdegree of 0 (they trust nobody). We simply count incoming and outgoing edges for each person and find the one matching these criteria.
     * 时间: O(V + E) 空间: O(V)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-town-judge.md
     */
    public static class Method2 {
        public static class Solution {
            public int findJudge(int n, int[][] trust) {
                int[] incoming = new int[n + 1];
                int[] outgoing = new int[n + 1];

                for (int[] t : trust) {
                    outgoing[t[0]]++;
                    incoming[t[1]]++;
                }

                for (int i = 1; i <= n; i++) {
                    if (outgoing[i] == 0 && incoming[i] == n - 1) {
                        return i;
                    }
                }

                return -1;
            }
        }
    }

    /**
     * 解法 3 · Indegree & Outdegree (优化)
     * We can combine the two arrays into one by using the difference: `delta[i] = incoming[i] - outgoing[i]`. The judge has `n - 1` people trusting them and trusts 0 people, so their delta equals `(n - 1) - 0 = n - 1`. Anyone who trusts at least one person will have a delta less than `n - 1`.
     * 时间: O(V + E) 空间: O(V)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-town-judge.md
     */
    public static class Method3 {
        public static class Solution {
            public int findJudge(int n, int[][] trust) {
                int[] delta = new int[n + 1];

                for (int[] t : trust) {
                    delta[t[0]] -= 1;
                    delta[t[1]] += 1;
                }

                for (int i = 1; i <= n; i++) {
                    if (delta[i] == n - 1) {
                        return i;
                    }
                }

                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(997, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":997,\"name\":\"findJudge\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[[1,2]]],\"expected\":2},{\"inputs\":[3,[[1,3],[2,3]]],\"expected\":3},{\"inputs\":[3,[[1,3],[2,3],[3,1]]],\"expected\":-1}]}";
}
