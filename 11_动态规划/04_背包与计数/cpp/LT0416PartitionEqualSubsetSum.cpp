// LeetCode 416 · 分割等和子集 / Partition Equal Subset Sum · Medium
// 配套笔记  ../LT_0416_动态规划_分割等和子集.md
// 手算样例 1（参数列表 → 参考结果）  [[1,5,11,5]] → true
// 自测  两部分和相等意味着总和必须为偶数。找一组恰好达到总和一半的元素时，每个下标最多取一次。
// 11_动态规划 / 04_背包与计数 · 全局 #50
// https://leetcode.cn/problems/partition-equal-subset-sum/
// 动态规划、动态规划（空间优化）、递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-equal-subset-sum.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 等和划分即能否选出一个子集，其和为总和的一半。总和为奇数则不可能。子集枚举在 $n≤ 200$ 时不可行。 这是容量为 $m=s/2$ 的 $0$-$1$ 背包：令 $f[i][j]$ 表示前 $i$ 个数能否凑出 $j$，转移为选或不选 $x$。 $n$ 与 $m$ 的乘积可接受。 先判奇偶再填表，空集对应 $f[0][0]=true$，保证转移有起点。 我们先计算出数组的总和 $s$，如果总和是奇数，那么一定不能分割成两个和相等的子集，直接返回 $false$。如果总和是偶数，我们记目标子集的和为 $m = \frac{s}{2}$，那么问题就转化成了：是否存在一个子集，使得其元素的和为 $m$。 我们定义 $f[i][j]$ 表示前 $i$ 个数中选取若干个数，使得其元素的和恰好为 $j$。初始时 $f[0][0] = true$，其余 $f[i][j] = false$。答案为 $f[n][m]$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为数组的总和的一半和数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
namespace method1 {
class Solution {
public:
    bool canPartition(vector<int>& nums) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        if (s % 2 == 1) {
            return false;
        }
        int n = nums.size();
        int m = s >> 1;
        bool f[n + 1][m + 1];
        memset(f, false, sizeof(f));
        f[0][0] = true;
        for (int i = 1; i <= n; ++i) {
            int x = nums[i - 1];
            for (int j = 0; j <= m; ++j) {
                f[i][j] = f[i - 1][j] || (j >= x && f[i - 1][j - x]);
            }
        }
        // 需要交出的状态是 f[n][m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][m];
    }
};
}

// 解法 2 · 动态规划（空间优化）
// $f[i][j]$ 只依赖上一行，且同一物品不能用两次，因此将 $j$ 倒序更新并压成一维数组，空间从 $O(nm)$ 降到 $O(m)$。 我们注意到，方法一中 $f[i][j]$ 只与 $f[i - 1][·]$ 有关，因此我们可以将二维数组压缩成一维数组。
// 时间复杂度 O(nm)，空间复杂度 O(m)。其中 n 是数组的长度，而 m 是数组的总和的一半。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
namespace method2 {
class Solution {
public:
    bool canPartition(vector<int>& nums) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        if (s % 2 == 1) {
            return false;
        }
        int m = s >> 1;
        bool f[m + 1];
        memset(f, false, sizeof(f));
        f[0] = true;
        for (int& x : nums) {
            for (int j = m; j >= x; --j) {
                f[j] |= f[j - x];
            }
        }
        // 需要交出的状态是 f[m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m];
    }
};
}

// 解法 3 · 递归
// 以 dfs(nums, 0, sum / 2) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// The problem asks whether we can split the array into two subsets with equal sum. Key observation: - If the total sum is odd, it’s impossible → return `False`. - Otherwise, the problem becomes: > Can we pick a subset whose sum is `totalSum / 2`? This is a classic subset sum decision problem. Using recursion: - At each index, we have two choices: 1. Take the current number into the subset 2. Skip the current number - We keep …
// 时间: O(2 ^ n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-equal-subset-sum.md
namespace method3 {
class Solution {
public:
    bool canPartition(vector<int>& nums) {
        int sum = 0;
        for (int num : nums) {
            // 本轮对 sum 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
            sum += num;
        }
        if (sum % 2 != 0) {
            return false;
        }

        return dfs(nums, 0, sum / 2);
    }

    bool dfs(vector<int>& nums, int i, int target) {
        if (i == nums.size()) {
            return target == 0;
        }
        if (target < 0) {
            return false;
        }

        return dfs(nums, i + 1, target) ||
               dfs(nums, i + 1, target - nums[i]);
    }
};
}

using Solution = method1::Solution;
