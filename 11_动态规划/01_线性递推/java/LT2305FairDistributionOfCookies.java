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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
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
                    for (int j = 0, bit = 1 << i; j < bit; j++) {
                        sum[bit | j] = sum[j] + cookies[i];
                    }
                }

                int[] f = sum.clone();
                for (int i = 1; i < k; i++) {
                    for (int j = (1 << n) - 1; j > 0; j--) {
                        for (int s = j; s > 0; s = (s - 1) & j) {
                            f[j] = Math.min(f[j], Math.max(f[j ^ s], sum[s]));
                        }
                    }
                }
                return f[(1 << n) - 1];
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
     * 时间 O(k^n)，空间 O(k + n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2305.%20Fair%20Distribution%20of%20Cookies
     */
    public static class Method3 {
        public static class Solution {
          public int distributeCookies(int[] cookies, int k) {
            dfs(cookies, 0, k, new int[k]);
            return ans;
          }

          private int ans = Integer.MAX_VALUE;

          private void dfs(int[] cookies, int s, int k, int[] children) {
            if (s == cookies.length) {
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
