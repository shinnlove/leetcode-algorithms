// LeetCode 978 · 最长湍流子数组 / Longest Turbulent Subarray · Medium
// 配套笔记  ../LT_0978_动态规划_最长湍流子数组.md
// 手算样例 1（参数列表 → 参考结果）  [[9,4,2,10,7,8,8,1,9]] → 5
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1423
// https://leetcode.cn/problems/longest-turbulent-subarray/
// 动态规划、动态规划 (自顶向下)、动态规划 (自底向上)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0978.Longest%20Turbulent%20Subarray/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-turbulent-subarray.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 湍流要求相邻比较符号严格交替。枚举子数组再检查为平方级。以位置 $i$ 结尾时只需区分“最后一步上升 / 下降”两种长度，与前一位置的相反状态衔接，相等则重置为 $1$。两个变量滚动即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0978.Longest%20Turbulent%20Subarray/README.md
namespace method1 {
class Solution {
public:
    int maxTurbulenceSize(vector<int>& arr) {
        int ans = 1, f = 1, g = 1;
        for (int i = 1; i < arr.size(); ++i) {
            int ff = arr[i - 1] < arr[i] ? g + 1 : 1;
            int gg = arr[i - 1] > arr[i] ? f + 1 : 1;
            f = ff;
            g = gg;
            ans = max({ans, f, g});
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// We can think of this problem recursively: from each position, we try to extend a turbulent subarray by checking if the next comparison matches the expected direction. If we expect a decrease and find one, we flip the expectation and recurse. Memoization prevents redundant calculations by caching results for each `(index, expected sign)` pair.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-turbulent-subarray.md
namespace method2 {
class Solution {
    vector<vector<int>> memo;

public:
    int maxTurbulenceSize(vector<int>& arr) {
        int n = arr.size();
        memo.assign(n, vector<int>(2, -1));

        int maxLen = 1;
        for (int i = 0; i < n; i++) {
            // 1. maxLen 是滚动维护的历史最大值。新候选 dfs(i, true, arr) 不能改进时保留原值。
            maxLen = max(maxLen, dfs(i, true, arr));
            maxLen = max(maxLen, dfs(i, false, arr));
        }

        return maxLen;
    }

    int dfs(int i, bool sign, vector<int>& arr) {
        int signIndex = sign ? 1 : 0;
        if (i == arr.size() - 1) return 1;
        if (memo[i][signIndex] != -1) {
            // 2. 需要交出的状态是 memo[i][signIndex]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return memo[i][signIndex];
        }

        int res = 1;
        if ((sign && arr[i] > arr[i + 1]) ||
            (!sign && arr[i] < arr[i + 1])) {
            res = 1 + dfs(i + 1, !sign, arr);
        }

        memo[i][signIndex] = res;
        return res;
    }
};
}

// 解法 3 · 动态规划 (自底向上)
// Instead of recursion, we build the solution iteratively. At each position, we track two values: the length of the turbulent subarray ending here with an increasing comparison, and the length ending with a decreasing comparison. When we see an increase, we extend the previous decreasing sequence (and vice versa), since turbulence requires alternation.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-turbulent-subarray.md
namespace method3 {
class Solution {
public:
    int maxTurbulenceSize(vector<int>& arr) {
        int n = arr.size();
        if (n == 1) return 1;

        vector<vector<int>> dp(n, vector<int>(2, 1));
        int maxLen = 1;

        for (int i = 1; i < n; ++i) {
            if (arr[i] > arr[i - 1]) {
                dp[i][1] = dp[i - 1][0] + 1;
            } else if (arr[i] < arr[i - 1]) {
                dp[i][0] = dp[i - 1][1] + 1;
            }
            // maxLen 是滚动维护的历史最大值。新候选 max(dp[i][0], dp[i][1]) 不能改进时保留原值。
            maxLen = max(maxLen, max(dp[i][0], dp[i][1]));
        }

        return maxLen;
    }
};
}

using Solution = method1::Solution;
