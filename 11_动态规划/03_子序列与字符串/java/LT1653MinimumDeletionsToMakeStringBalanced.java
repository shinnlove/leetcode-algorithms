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
 * LeetCode 1653 · 使字符串平衡的最少删除次数 / Minimum Deletions to Make String Balanced · Medium
 * 配套笔记  ../LT_1653_动态规划_使字符串平衡的最少删除次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["aababbab"] → 2
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #851
 * https://leetcode.cn/problems/minimum-deletions-to-make-string-balanced/
 * 动态规划、枚举 + 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1653.Minimum%20Deletions%20to%20Make%20String%20Balanced/README.md
 */
public class LT1653MinimumDeletionsToMakeStringBalanced {
    public int minimumDeletions(String s) {
        return new Method1.Solution().minimumDeletions(s);
    }

    public int minimumDeletionsV2(String s) {
        return new Method2.Solution().minimumDeletions(s);
    }

    /**
     * 解法 1 · 动态规划
     * 平衡串是若干 `a` 后接若干 `b`。 $n$ 达 $10^5$，不能枚举所有删除方案。从前到后决策时，已出现的 `b` 个数决定「删当前 `a`」还是「删掉这些 `b`」。 $f[i]$ 为前 $i$ 个字符变平衡的最少删除：遇 `b` 则 $f[i]=f[i-1]$ 并累加 $b$；遇 `a` 则 $f[i]=min(f[i-1]+1,b)$。 我们定义 $f[i]$ 表示前 $i$ 个字符中，删除最少的字符数，使得字符串平衡。初始时 $f[0]=0$。答案为 $f[n]$。 我们遍历字符串 $s$，维护变量 $b$，表示当前遍历到的位置之前的字符中，字符 $b$ 的个数。 - 如果当前字符为 `'b'`，此时不影响前 $i$ 个字符的平衡性，因此 $f[i]=f[i-1]$，然后我们更新 $b ≤ftarrow b+1$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1653.Minimum%20Deletions%20to%20Make%20String%20Balanced/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumDeletions(String s) {
                // 平衡串是若干 a 后接若干 b。 n 达 10^5，不能枚举所有删除方案。从前到后决策时，已出现的 b 个数决定「删当前 a」还是「删掉这些 b」。 f[i] 为前 i 个字符变平衡的最少删除：遇 b 则 f[i]=f[i-1] 并累加 b；遇 a 则 f[i]=\min(f[i-1]+1,b)。
                int n = s.length();
                int[] f = new int[n + 1];
                int b = 0;
                for (int i = 1; i <= n; ++i) {
                    if (s.charAt(i - 1) == 'b') {
                        f[i] = f[i - 1];
                        ++b;
                    } else {
                        // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i] = Math.min(f[i - 1] + 1, b);
                    }
                }
                // 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 2 · 枚举 + 前缀和
     * 方法一按前缀递推。也可枚举分界：左边只留 `a`（删光 `b`），右边只留 `b`（删光 `a`），两边计数之和即删除数。 维护左侧 `b` 个数与右侧 `a` 个数，扫一遍取最小和，空间同样 $O(1)$。 我们可以枚举字符串 $s$ 中的每一个位置 $i$，将字符串 $s$ 分成两部分，分别为 $s[0,..,i-1]$ 和 $s[i+1,..n-1]$，要使得字符串平衡，我们在当前位置 $i$ 需要删除的字符数为 $s[0,..,i-1]$ 中字符 $b$ 的个数加上 $s[i+1,..n-1]$ 中字符 $a$ 的个数。 因此，我们维护两个变量 $lb$ 和 $ra$ 分别表示 $s[0,..,i-1]$ 中字符 $b$ 的个数以及 $s[i+1,..n-1]$ 中字符 $a$ 的个数，那么我们需要删除的字符数为 $lb+ra$。枚举过程中，更新变量 $lb$ 和 $ra$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1653.Minimum%20Deletions%20to%20Make%20String%20Balanced/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumDeletions(String s) {
                // 方法一按前缀递推。也可枚举分界：左边只留 a（删光 b），右边只留 b（删光 a），两边计数之和即删除数。 维护左侧 b 个数与右侧 a 个数，扫一遍取最小和，空间同样 O(1)。
                int lb = 0, ra = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == 'a') {
                        ++ra;
                    }
                }
                int ans = n;
                for (int i = 0; i < n; ++i) {
                    ra -= (s.charAt(i) == 'a' ? 1 : 0);
                    // ans 是滚动维护的历史最小值。新候选 lb + ra 不能改进时保留原值。
                    ans = Math.min(ans, lb + ra);
                    lb += (s.charAt(i) == 'b' ? 1 : 0);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 动态规划（一次遍历）
     * 这份代码也可以像方法一那样去掉分支： - 如果第 $i$ 个字母是 $\text{`b'}$，则 $cntB$ 增加 $1$，$f[i] = min(f[i-1],cntB)$，这里也考虑全部删除 $\text{`b'}$； - 如果第 $i$ 个字母是 $\text{`a'}$，则 $cntB$ 增加 $0$，$f[i] = min(f[i-1]+1,cntB)$。 这两种情况可以合并成： 设当前字母为 $c$，$x=c-\text{`a'}$，则 $cntB$ 增加 $x$，$f[i] = min(f[i-1]+(x\oplus 1),cntB)$。其中 $\oplus$ 表示异或。
     * 时间复杂度：O(n)，其中 n 是 s 的长度。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/39/b/1653.md
     */
    public static class Method3 {
        public static class Solution {
            public int minimumDeletions(String s) {
                int f = 0;
                int cntB = 0;
                for (char c : s.toCharArray()) {
                    int x = c - 'a';
                    // 样例 1 中，观察本行执行后 cntB 的变化（节选）  0 → 0 → 1 → 1。
                    cntB += x;
                    f = Math.min(f + (x ^ 1), cntB);
                }
                return f;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1653, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1653,\"name\":\"minimumDeletions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aababbab\"],\"expected\":2},{\"inputs\":[\"bbaaaaabb\"],\"expected\":2}]}";
}
