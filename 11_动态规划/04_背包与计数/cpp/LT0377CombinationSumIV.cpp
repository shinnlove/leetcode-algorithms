// LeetCode 377 · 组合总和 Ⅳ / Combination Sum IV · Medium
// 配套笔记  ../LT_0377_动态规划_组合总和_Ⅳ.md
// 求排列数，总金额在外层让不同顺序分别计数。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3],4] → 7
// 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
// 11_动态规划 / 04_背包与计数 · 全局 #448
// https://leetcode.cn/problems/combination-sum-iv/
// 动态规划、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0377.Combination%20Sum%20IV/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-sum-iv.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 排列（顺序不同算不同）凑出 $target$ 的方案数。若按组合背包外层物品，会漏掉不同顺序。须先枚举和、再枚举末项。 $f[i]$ 为和为 $i$ 的排列数， $f[0]=1$。对每个 $i$ 枚举 $x$，若 $i≥ x$ 则加上 $f[i-x]$。与 322 同形，目标从最少枚数改为计数。 我们定义 $f[i]$ 表示总和为 $i$ 的元素组合的个数，初始时 $f[0] = 1$，其余 $f[i] = 0$。最终答案即为 $f[target]$。 对于 $f[i]$，我们可以枚举数组中的每个元素 $x$，如果 $i ≥ x$，则 $f[i] = f[i] + f[i - x]$。 最后返回 $f[target]$ 即可。
// 时间复杂度 O(n target)，空间复杂度 O(target)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0377.Combination%20Sum%20IV/README.md
namespace method1 {
class Solution {
public:
    int combinationSum4(vector<int>& nums, int target) {
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[target + 1];
        memset(f, 0, sizeof(f));
        f[0] = 1;
        for (int i = 1; i <= target; ++i) {
            for (int x : nums) {
                if (i >= x && f[i - x] < INT_MAX - f[i]) {
                    f[i] += f[i - x];
                }
            }
        }
        // 2. 需要交出的状态是 f[target]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[target];
    }
};
}

// 解法 2 · 递归
// 以 dfs(nums, target) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// We need to count all possible combinations (with different orderings counted separately) that sum to the target. At each step, we can pick any number from the array and subtract it from our remaining sum. This naturally leads to a recursive approach where we try every number at each position.
// 时间: O(n ^ t) 空间: O(t)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-sum-iv.md
namespace method2 {
class Solution {
public:
    int combinationSum4(vector<int>& nums, int target) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        return dfs(nums, target);
    }

    int dfs(vector<int>& nums, int total) {
        if (total == 0) {
            return 1;
        }

        int res = 0;
        for (int num : nums) {
            if (total < num) {
                break;
            }
            res += dfs(nums, total - num);
        }
        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// The recursive solution has overlapping subproblems since the same remaining total can be reached through different paths. By caching results for each total value, we avoid redundant computations. This memoization transforms exponential time complexity into polynomial.
// 时间: O(n * t) 空间: O(t)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-sum-iv.md
namespace method3 {
class Solution {
private:
    unordered_map<int, int> memo;

public:
    int combinationSum4(vector<int>& nums, int target) {
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        memo[0] = 1;
        return dfs(nums, target);
    }

    int dfs(vector<int>& nums, int total) {
        if (memo.count(total)) {
            // 2. 需要交出的状态是 memo[total]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return memo[total];
        }

        int res = 0;
        for (int num : nums) {
            if (total < num) {
                break;
            }
            res += dfs(nums, total - num);
        }
        memo[total] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
