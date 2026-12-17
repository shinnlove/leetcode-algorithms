// LeetCode 583 · 两个字符串的删除操作 / Delete Operation for Two Strings · Medium
// 配套笔记  ../LT_0583_动态规划_两个字符串的删除操作.md
// 手算样例 1（参数列表 → 参考结果）  ["sea","eat"] → 2
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #757
// https://leetcode.cn/problems/delete-operation-for-two-strings/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0583.Delete%20Operation%20for%20Two%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 只能删字符，使两串相等的最少步数，等于两串长度之和减去两倍最长公共子序列。直接求 LCS 或按删除转移均可。 $f[i][j]$ 为让前缀 $word1[:i]$ 与 $word2[:j]$ 相同的最少删除。字符相等则继承 $f[i-1][j-1]$，否则删一侧并加一。边界是删光另一串的长度。 $f[m][n]$ 即答案。 我们定义 $f[i][j]$ 表示使得字符串 $word1$ 的前 $i$ 个字符和字符串 $word2$ 的前 $j$ 个字符相同的最小删除步数。那么答案为 $f[m][n]$，其中 $m$ 和 $n$ 分别是字符串 $word1$ 和 $word2$ 的长度。 初始时，如果 $j = 0$，那么 $f[i][0] = i$；如果 $i = 0$，那么 $f[0][j] = j$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 word1 和 word2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0583.Delete%20Operation%20for%20Two%20Strings/README.md
namespace method1 {
class Solution {
public:
    int minDistance(string word1, string word2) {
        int m = word1.length(), n = word2.length();
        vector<vector<int>> f(m + 1, vector<int>(n + 1));
        for (int i = 0; i <= m; ++i) {
            f[i][0] = i;
        }
        for (int j = 0; j <= n; ++j) {
            f[0][j] = j;
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                char a = word1[i - 1];
                char b = word2[j - 1];
                if (a == b) {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i - 1][j], f[i][j - 1]) + 1;
                }
            }
        }
        // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m][n];
    }
};
}

// 解法 2 · 动态规划与位运算
// 一直觉得这一个题非常的难，所以就没做。昨天复习了一下机试指南之后，发现这个题不就是求最长公共子序列(LCS)吗？顿时豁然开朗。LCS和LIS一样是经典的动态规划问题应该背会的。这个题在机试指南的162页。 但是，别忘了一点，求出LCS后还要用两者的长度之和减去LCS的长度，才是我们应该删除的字符长度。 !这里写图片描述 如果还不是很明白，可以看这个题的官方解答：[https://leetcode.com/articles/delete-operation-for-two-strings/][1]，有dp的二维数组，能把变化看的非常清楚。 代码：
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/583.%20Delete%20Operation%20for%20Two%20Strings%20%E4%B8%A4%E4%B8%AA%E5%AD%97%E7%AC%A6%E4%B8%B2%E7%9A%84%E5%88%A0%E9%99%A4%E6%93%8D%E4%BD%9C.md
namespace method2 {
class Solution {
public:
    int minDistance(string word1, string word2) {
        const int M = word1.size(), N = word2.size();
        vector<vector<int>> dp(M + 1, vector<int>(N + 1, 0));
        for (int i = 1; i < M + 1; i ++)
            dp[i][0] = dp[i - 1][0] + 1;
        for (int j = 1; j < N + 1; j ++)
            dp[0][j] = dp[0][j - 1] + 1;
        for (int i = 1; i < M + 1; i ++) {
            for (int j = 1; j < N + 1; j ++) {
                if (word1[i - 1] == word2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 1. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i][j] = min(dp[i - 1][j], dp[i][j - 1]) + 1;
                }
            }
        }
        // 2. 需要交出的状态是 dp[M][N]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[M][N];
    }
};
}

using Solution = method1::Solution;
