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
 * LeetCode 753 · 破解保险箱 / Cracking the Safe · Hard
 * 配套笔记  ../LT_0753_图与网格搜索_破解保险箱.md
 * 手算样例 1（参数列表 → 参考结果）  [1,2] → "10"
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1867
 * https://leetcode.cn/problems/cracking-the-safe/
 * 欧拉回路
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0753.Cracking%20the%20Safe/README.md
 */
public class LT0753CrackingTheSafe {
    public String crackSafe(int n, int k) {
        return new Method1.Solution().crackSafe(n, k);
    }

    /**
     * 解法 1 · 欧拉回路
     * 以 dfs(0, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 要构造最短字符串，使每个长度为 $n$ 的 $k$ 进制串都作为子串出现。总长下界为 $k^n+n-1$，对应德布鲁因序列。 把长 $n-1$ 的串看作点，再接一个字符就是一条边，边即一个密码。每个点出入度均为 $k$，存在欧拉回路，回路上的边序便是最短覆盖。 Hierholzer：从 $0$ 出发，边用整数 $u· 10+x$ 去重，递归走完再把字符追加（后序），最后补上起点的 $n-1$ 个零。
     * 时间复杂度 O(k^n)，空间复杂度 O(k^n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0753.Cracking%20the%20Safe/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Set<Integer> vis = new HashSet<>();
            private StringBuilder ans = new StringBuilder();
            private int mod;

            public String crackSafe(int n, int k) {
                mod = (int) Math.pow(10, n - 1);
                dfs(0, k);
                ans.append("0".repeat(n - 1));
                return ans.toString();
            }

            private void dfs(int u, int k) {
                for (int x = 0; x < k; ++x) {
                    // 样例 1 中，观察本行执行后 e 的变化（节选）  0 → 0 → 1 → 0。
                    int e = u * 10 + x;
                    if (vis.add(e)) {
                        int v = e % mod;
                        dfs(v, k);
                        ans.append(x);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(753, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":753,\"name\":\"crackSafe\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,2],\"expected\":\"10\"},{\"inputs\":[2,2],\"expected\":\"01100\"}]}";
}
