// LeetCode 1029 · 两地调度 / Two City Scheduling · Medium
// 配套笔记  ../LT_1029_贪心_两地调度.md
// 手算样例 1（参数列表 → 参考结果）  [[[10,20],[30,200],[400,50],[30,20]]] → 110
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #557
// https://leetcode.cn/problems/two-city-scheduling/
// 排序 + 贪心、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1029.Two%20City%20Scheduling/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-city-scheduling.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 从 $2n$ 人中选 $n$ 个去 $A$、其余去 $B$，子集枚举不可行。先让所有人去 $B$，再改派 $n$ 人去 $A$，总费用的变化是 $aCost-bCost$。 减少量越大（差值越小）的人越应该改去 $A$。按 $aCost-bCost$ 升序排序后，前 $n$ 人去 $A$、后 $n$ 人去 $B$，即为最优分配。 排序后对半求和即可。 我们不妨先假设所有人都去 $b$ 市，然后我们要从中选出 $n$ 个人去 $a$ 市，使得总费用最小。如果一个人去 $a$ 市的费用比去 $b$ 市的费用小，我们把这个人从 $b$ 市调到 $a$ 市，这样总费用就会减少。因此，我们可以将所有人按照去 $a$ 市的费用与去 $b$ 市的费用的差值从小到大排序，然后选出前 $n$ 个人去 $a$ 市，剩下的人去 $b$ 市，这样总费用就是最小的。 相似题目： - 2611. 老鼠和奶酪
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 costs 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1029.Two%20City%20Scheduling/README.md
namespace method1 {
class Solution {
public:
    int twoCitySchedCost(vector<vector<int>>& costs) {
        sort(costs.begin(), costs.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] - a[1] < b[0] - b[1];
        });
        int n = costs.size() / 2;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            ans += costs[i][0] + costs[i + n][1];
        }
        return ans;
    }
};
}

// 解法 2 · 递归
// 以 dfs(costs, 0, n, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// We need to send exactly `n` people to city A and `n` people to city B, minimizing total cost. For each person, we have two choices: send them to A or B. We can explore all possible assignments using recursion, tracking how many slots remain for each city.
// 时间: O(2 ^ N) 空间: O(N) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-city-scheduling.md
namespace method2 {
class Solution {
public:
    int twoCitySchedCost(vector<vector<int>>& costs) {
        int n = costs.size() / 2;
        return dfs(costs, 0, n, n);
    }

private:
    int dfs(vector<vector<int>>& costs, int i, int aCount, int bCount) {
        if (i == costs.size()) {
            return 0;
        }

        // 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int res = INT_MAX;
        if (aCount > 0) {
            res = costs[i][0] + dfs(costs, i + 1, aCount - 1, bCount);
        }

        if (bCount > 0) {
            res = min(res, costs[i][1] + dfs(costs, i + 1, aCount, bCount - 1));
        }

        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 以 dfs(costs, 0, n, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// The recursive solution has overlapping subproblems because the same state (remaining slots for A and B) can be reached through different paths. We can use memoization to cache results and avoid redundant computation.
// 时间: O(n ^ 2) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-city-scheduling.md
namespace method3 {
class Solution {
public:
    vector<vector<int>> dp;

    int twoCitySchedCost(vector<vector<int>>& costs) {
        int n = costs.size() / 2;
        dp = vector<vector<int>>(n + 1, vector<int>(n + 1, -1));
        return dfs(costs, 0, n, n);
    }

private:
    int dfs(vector<vector<int>>& costs, int i, int aCount, int bCount) {
        if (i == costs.size()) {
            return 0;
        }
        if (dp[aCount][bCount] != -1) {
            return dp[aCount][bCount];
        }

        // 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int res = INT_MAX;
        if (aCount > 0) {
            res = costs[i][0] + dfs(costs, i + 1, aCount - 1, bCount);
        }
        if (bCount > 0) {
            res = min(res, costs[i][1] + dfs(costs, i + 1, aCount, bCount - 1));
        }

        dp[aCount][bCount] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
