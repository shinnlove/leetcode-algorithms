package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 2305 · 公平分发饼干 / Fair Distribution of Cookies · Medium
 * 配套笔记  ../LT_2305_动态规划_公平分发饼干.md
 * 手算样例 1（参数列表 → 参考结果）  [[8,15,10,20,8],2] → 31
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1629
 * https://leetcode.cn/problems/fair-distribution-of-cookies/
 * 回溯 + 剪枝、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2305.Fair%20Distribution%20of%20Cookies/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/297/c/c.md
 */
public class LT2305FairDistributionOfCookies {
    public int distributeCookies(int[] cookies, int k) {
        return new Method1.Solution().distributeCookies(cookies, k);
    }

    public int distributeCookiesV2(int[] cookies, int k) {
        return new Method2.Solution().distributeCookies(cookies, k);
    }

    /**
     * 解法 1 · 回溯 + 剪枝
     * 要把 $n ≤ 8$ 包饼干分给 $k ≤ 8$ 个孩子并最小化最大份量。若无约束地枚举分配，状态数为 $k^n$，在上限附近过于庞大。 同一分配的不公平度与包的先后无关，但大包先放更容易触发剪枝。将包降序排列后回溯：若某孩子加上当前包已不小于已知答案则跳过；相邻孩子份量相同则视为对称，只尝试一种。全部包分完后用当前最大值更新答案。
     * n 袋、k 个孩子。分配回溯最多 kⁿ 个叶子，保守 O(k^(n+1)) 时间、O(n+k) 递归空间；子集 DP 枚举子掩码 O(k·3ⁿ)，表 O(k·2ⁿ)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2305.Fair%20Distribution%20of%20Cookies/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] cookies;
            private int[] cnt;
            private int k;
            private int n;
            private int ans = 1 << 30;

            public int distributeCookies(int[] cookies, int k) {
                n = cookies.length;
                cnt = new int[k];
                // 1. 直接重排 cookies 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(cookies);
                this.cookies = cookies;
                this.k = k;
                dfs(n - 1);
                return ans;
            }

            private void dfs(int i) {
                if (i < 0) {
                    // ans = Arrays.stream(cnt).max().getAsInt();
                    ans = 0;
                    for (int v : cnt) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, v);
                    }
                    return;
                }
                for (int j = 0; j < k; ++j) {
                    if (cnt[j] + cookies[i] >= ans || (j > 0 && cnt[j] == cnt[j - 1])) {
                        continue;
                    }
                    cnt[j] += cookies[i];
                    dfs(i - 1);
                    cnt[j] -= cookies[i];
                }
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * --- 阅读提示：请注意「前 $i$ 个」和「第 $i$ 个」的区别，前者用来表示状态，后者用于参与状态转移。 定义 $f[i][j]$ 表示前 $i$ 个孩子分配的饼干集合为 $j$ 时，前 $i$ 个孩子的不公平程度的最小值。 下文中 $j \setminus s$ 表示从集合 $j$ 中去掉集合 $s$ 的元素后，剩余元素组成的集合。 考虑给第 $i$ 个孩子分配的饼干集合为 $s$，设集合 $s$ 的元素和为 $sum[s]$，分类讨论： - 如果 $sum[s] > f[i-1][j \setminus s]$，说明给第 $i$ 个孩子分配的饼干比前面的孩子多，不公平程度变为 $sum[s]$； - 如果 $sum[s] ≤ f[i-1][j \setminus s]$，说明给第 $i$ 个孩子分配的饼干没有比前面的孩子多，不公平程度不变，仍为 $f[i-1][j \setminus s]$。
     * n 袋、k 个孩子。分配回溯最多 kⁿ 个叶子，保守 O(k^(n+1)) 时间、O(n+k) 递归空间；子集 DP 枚举子掩码 O(k·3ⁿ)，表 O(k·2ⁿ)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/297/c/c.md
     */
    public static class Method2 {
        public static class Solution {
            public int distributeCookies(int[] cookies, int k) {
                int n = cookies.length;
                int[] sum = new int[1 << n];
                for (int i = 0; i < n; i++) {
                    // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    for (int j = 0, bit = 1 << i; j < bit; j++) {
                        sum[bit | j] = sum[j] + cookies[i];
                    }
                }

                int[] f = sum.clone();
                for (int i = 1; i < k; i++) {
                    for (int j = (1 << n) - 1; j > 0; j--) {
                        for (int s = j; s > 0; s = (s - 1) & j) {
                            // 2. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[j] = Math.min(f[j], Math.max(f[j ^ s], sum[s]));
                        }
                    }
                }
                // 3. 需要交出的状态是 f[(1 << n) - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[(1 << n) - 1];
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 时间 O(k^n)，空间 O(k + n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2305.%20Fair%20Distribution%20of%20Cookies
     */
    public static class Method3 {
        public static class Solution {
          public int distributeCookies(int[] cookies, int k) {
            dfs(cookies, 0, k, new int[k]);
            return ans;
          }

          // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
          private int ans = Integer.MAX_VALUE;

          private void dfs(int[] cookies, int s, int k, int[] children) {
            if (s == cookies.length) {
              // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  61 → 53 → 41 → 33。
              ans = Math.min(ans, Arrays.stream(children).max().getAsInt());
              return;
            }

            for (int i = 0; i < k; ++i) {
              children[i] += cookies[s];
              dfs(cookies, s + 1, k, children);
              children[i] -= cookies[s];
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2305, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2305,\"name\":\"distributeCookies\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,15,10,20,8],2],\"expected\":31},{\"inputs\":[[6,1,3,2,2,4,1,2],3],\"expected\":7}]}";
}
