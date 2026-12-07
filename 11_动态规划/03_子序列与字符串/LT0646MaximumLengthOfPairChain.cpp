// LeetCode 646 · 最长数对链 / Maximum Length of Pair Chain · Medium
// 11_动态规划 / 03_子序列与字符串 · 全局 #991
// https://leetcode.cn/problems/maximum-length-of-pair-chain/
// 排序 + 贪心、动态规划 (自顶向下)、动态规划 (自底向上)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0646.Maximum%20Length%20of%20Pair%20Chain/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 数对链要求严格递增，类似最长递增子序列，DP 为 $O(n^2)$，对数可达 $10^3$ 以上时希望更快。 按右端点排序后，能接就接：右端越小越容易再接后面的对。一次扫描即得多条链的最大长度。 我们将所有数对按照第二个数的升序排序，用一个变量 $pre$ 维护已经选择的数对的第二个数的最大值。 遍历排序后的数对，如果当前数对的第一个数大于 $pre$，那么我们可以贪心地选择当前数对，答案加一，并将 $pre$ 更新为当前数对的第二个数。 遍历结束后，返回答案即可。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数对的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0646.Maximum%20Length%20of%20Pair%20Chain/README.md
namespace method1 {
class Solution {
public:
    int findLongestChain(vector<vector<int>>& pairs) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(pairs, {}, [](const auto& p) { return p[1]; });
        int ans = 0, pre = INT_MIN;
        for (const auto& p : pairs) {
            if (pre < p[0]) {
                pre = p[1];
                ++ans;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// The recursive solution has overlapping subproblems since we may reach the same state `(i, j)` through different paths. By caching results in a 2D array, we avoid redundant computation. Each state represents the maximum chain length achievable starting from index `i` when the last included pair was at index `j`.
// 时间: O(n ^ 2) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> dp;

    int findLongestChain(vector<vector<int>>& pairs) {
        int n = pairs.size();
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(pairs.begin(), pairs.end(), [](const auto& a, const auto& b) {
            return a[1] < b[1];
        });

        dp = vector<vector<int>>(n, vector<int>(n + 1, -1));
        return dfs(pairs, 0, -1, n);
    }

private:
    int dfs(vector<vector<int>>& pairs, int i, int j, int n) {
        if (i == n) {
            return 0;
        }
        if (dp[i][j + 1] != -1) {
            return dp[i][j + 1];
        }

        int res = dfs(pairs, i + 1, j, n);
        if (j == -1 || pairs[j][1] < pairs[i][0]) {
            res = max(res, 1 + dfs(pairs, i + 1, i, n));
        }

        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[i][j + 1] = res;
        return res;
    }
};
}

// 解法 3 · 动态规划 (自底向上)
// We can build the solution iteratively. For each pair, we look at all previous pairs and find the longest chain that can be extended by the current pair. After sorting by end values, `dp[i]` represents the longest chain ending at pair `i`.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
namespace method3 {
class Solution {
public:
    int findLongestChain(vector<vector<int>>& pairs) {
        int n = pairs.size();
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(pairs.begin(), pairs.end(), [](const auto& a, const auto& b) {
            return a[1] < b[1];
        });

        vector<int> dp(n, 1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (pairs[j][1] < pairs[i][0]) {
                    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    dp[i] = max(dp[i], dp[j] + 1);
                }
            }
        }

        return *max_element(dp.begin(), dp.end());
    }
};
}

using Solution = method1::Solution;
