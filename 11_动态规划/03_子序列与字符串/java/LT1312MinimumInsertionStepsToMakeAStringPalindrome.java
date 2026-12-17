package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 1312 · 让字符串成为回文串的最少插入次数 / Minimum Insertion Steps to Make a String Palindrome · Hard
 * 配套笔记  ../LT_1312_动态规划_让字符串成为回文串的最少插入次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["zzazz"] → 0
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1508
 * https://leetcode.cn/problems/minimum-insertion-steps-to-make-a-string-palindrome/
 * 记忆化搜索、动态规划（区间 DP）、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
 */
public class LT1312MinimumInsertionStepsToMakeAStringPalindrome {
    public int minInsertions(String s) {
        return new Method1.Solution().minInsertions(s);
    }

    public int minInsertionsV2(String s) {
        return new Method2.Solution().minInsertions(s);
    }

    public int minInsertionsV3(String s) {
        return new Method3.Solution().minInsertions(s);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 把 $s$ 变成回文的最少插入次数。枚举所有插入方案， $n ≤ 500$，状态空间过大。子问题由左右端点决定：若 $s[i]=s[j]$，只需处理开区间；否则在左侧或右侧插入一个与对端相同的字符，取两者较小者再加一。 区间互相重叠，同一 $(i,j)$ 会被反复问到。记忆化 $dfs(i,j)$ 后每个区间只算一次，复杂度 $O(n^2)$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[][] f;
            private String s;

            public int minInsertions(String s) {
                this.s = s;
                int n = s.length();
                f = new Integer[n][n];
                return dfs(0, n - 1);
            }

            private int dfs(int i, int j) {
                if (i >= j) {
                    return 0;
                }
                if (f[i][j] != null) {
                    // 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                int ans = 1 << 30;
                if (s.charAt(i) == s.charAt(j)) {
                    ans = dfs(i + 1, j - 1);
                } else {
                    ans = Math.min(dfs(i + 1, j), dfs(i, j - 1)) + 1;
                }
                return f[i][j] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划（区间 DP）
     * 记忆化依赖递归栈与缓存。同一转移写成区间 DP 表 $f[i][j]$ 后，按 $i$ 从大到小、 $j$ 从小到大填表，即可保证 $f[i+1][j-1]$、 $f[i+1][j]$、 $f[i][j-1]$ 均已就绪，去掉递归。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minInsertions(String s) {
                int n = s.length();
                int[][] f = new int[n][n];
                for (int i = n - 2; i >= 0; --i) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (s.charAt(i) == s.charAt(j)) {
                            f[i][j] = f[i + 1][j - 1];
                        } else {
                            // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i + 1][j], f[i][j - 1]) + 1;
                        }
                    }
                }
                // 3. 需要交出的状态是 f[0][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][n - 1];
            }
        }
    }

    /**
     * 解法 3 · 状态递推
     * 按端点下标填表只是一种合法顺序。改为枚举区间长度 $k$，再枚举左端 $i$（右端 $j=i+k-1$），较短区间先于较长区间计算，转移完全相同，实现上只需一层长度循环。
     * 二维状态表各格只处理常数个转移。状态空间 n×m 时，时间与辅助空间 O(nm)，正方形状态表取 m=n。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minInsertions(String s) {
                int n = s.length();
                int[][] f = new int[n][n];
                for (int k = 2; k <= n; ++k) {
                    for (int i = 0; i + k - 1 < n; ++i) {
                        int j = i + k - 1;
                        if (s.charAt(i) == s.charAt(j)) {
                            f[i][j] = f[i + 1][j - 1];
                        } else {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i + 1][j], f[i][j - 1]) + 1;
                        }
                    }
                }
                // 2. 需要交出的状态是 f[0][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][n - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1312, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1312,\"name\":\"minInsertions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"zzazz\"],\"expected\":0},{\"inputs\":[\"mbadm\"],\"expected\":2},{\"inputs\":[\"leetcode\"],\"expected\":5}]}";
}
