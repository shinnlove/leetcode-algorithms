package com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor;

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
 * LeetCode 3715 · 完全平方数的祖先个数总和 / Sum of Perfect Square Ancestors · Hard
 * 配套笔记  ../LT_3715_二叉树与多叉树_完全平方数的祖先个数总和.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2]],[2,8,2]] → 3
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1834
 * https://leetcode.cn/problems/sum-of-perfect-square-ancestors/
 * 平方自由核与路径计数、DFS、哈希计数
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-perfect-square-ancestors.cpp
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/471/d/README.md
 */
public class LT3715SumOfPerfectSquareAncestors {
    public long sumOfAncestors(int n,int[][] edges,int[] nums) {
        return new Method1.Solution().sumOfAncestors(n, edges, nums);
    }

    public long sumOfAncestorsV2(int n, int[][] edges, int[] nums) {
        return new Method2.Solution().sumOfAncestors(n, edges, nums);
    }

    /**
     * 解法 1 · 平方自由核与路径计数
     * 两个数乘积为完全平方数，当且仅当只保留奇数次幂后的核相同。进入节点时查询当前祖先路径，退出时撤销该核。
     * 设 M=max(nums)，筛与分解 O(M log log M + n log M)，遍历 O(n)，辅助 O(M+n)。
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-perfect-square-ancestors.cpp
     */
    public static class Method1 {
        public static class Solution {
            public long sumOfAncestors(int n,int[][] edges,int[] nums){
                int limit=Arrays.stream(nums).max().getAsInt();int[] spf=new int[limit+1];
                for(int p=2;p<=limit;p++)if(spf[p]==0)for(int j=p;j<=limit;j+=p)if(spf[j]==0)spf[j]=p;
                List<Integer>[] adj=new List[n];for(int i=0;i<n;i++) adj[i]=new ArrayList<>();
                for(int[] e:edges){adj[e[0]].add(e[1]);adj[e[1]].add(e[0]);}
                int[] freq=new int[limit+1];Deque<int[]> stack=new ArrayDeque<>();stack.push(new int[]{0,-1,0});long ans=0;
                while(!stack.isEmpty()){int[] st=stack.pop();int u=st[0];if(st[2]>0){freq[st[2]]--;continue;}
                    int x=nums[u],key=1;while(x>1){int p=spf[x],odd=0;do{x/=p;odd^=1;}while(x>1 && spf[x]==p);if(odd==1)key*=p;}
                    ans+=freq[key]++;stack.push(new int[]{u,st[1],key});
                    for(int v:adj[u])if(v!=st[1])stack.push(new int[]{v,u,0});
                }return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS、哈希计数
     * 以 dfs(0, -1, g, nums, cnt) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 定义 $e_p(n)$ 为 $n$ 的质因子分解中质数 $p$ 的指数。 对于 $x· y = k^2$，我们有 $$ e_p(x) + e_p(y) = e_p(k^2) = 2· e_p(k) $$ 所以 $e_p(x) + e_p(y)$ 是偶数，由于只有奇+奇=偶或者偶+偶=偶，所以 $e_p(x)$ 和 $e_p(y)$ 的奇偶性相同，即 $$ e_p(x)\bmod 2 = e_p(y)\bmod 2 $$ 根据这一等式，定义无平方因子核 $\text{core}(n)$ 为 $n$ 除去完全平方因子后的剩余结果。 例如 $\text{core}(8)=8/4=2,\ \text{core}(12)=12/4=3, \text{core}(25)=25/25=1, \text{core}(5)=5/1=5$。
     * 时间复杂度：O(n)。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/471/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MX = 100_001;
            private static final int[] core = new int[MX];

            static {
                // 预处理 core
                for (int i = 1; i < MX; i++) {
                    if (core[i] == 0) {
                        for (int j = 1; i * j * j < MX; j++) {
                            core[i * j * j] = i;
                        }
                    }
                }
            }

            public long sumOfAncestors(int n, int[][] edges, int[] nums) {
                List<Integer>[] g = new ArrayList[n];
                Arrays.setAll(g, unusedKey -> new ArrayList<>());
                for (int[] e : edges) {
                    int x = e[0], y = e[1];
                    g[x].add(y);
                    g[y].add(x);
                }

                Map<Integer, Integer> cnt = new HashMap<>(); // 更快的写法见【Java 数组】
                return dfs(0, -1, g, nums, cnt);
            }

            private long dfs(int x, int fa, List<Integer>[] g, int[] nums, Map<Integer, Integer> cnt) {
                int cr = core[nums[x]];
                // 本题 x 的祖先不包括 x 自己
                int c = cnt.getOrDefault(cr, 0);
                // 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 2。
                long res = c;
                cnt.put(cr, c + 1);
                for (int y : g[x]) {
                    if (y != fa) {
                        res += dfs(y, x, g, nums, cnt);
                    }
                }
                cnt.put(cr, c); // 恢复现场
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3715, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3715,\"name\":\"sumOfAncestors\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[0,1],[1,2]],[2,8,2]],\"expected\":3},{\"inputs\":[3,[[0,1],[0,2]],[1,2,4]],\"expected\":1},{\"inputs\":[4,[[0,1],[0,2],[1,3]],[1,2,9,4]],\"expected\":2}]}";
}
