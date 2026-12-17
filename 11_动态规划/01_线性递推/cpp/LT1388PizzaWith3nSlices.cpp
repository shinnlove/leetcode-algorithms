// LeetCode 1388 · 3n 块披萨 / Pizza With 3n Slices · Hard
// 配套笔记  ../LT_1388_动态规划_3n_块披萨.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 10
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1982
// https://leetcode.cn/problems/pizza-with-3n-slices/
// 动态规划、better optimized space
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1388.Pizza%20With%203n%20Slices/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/pizza-with-3n-slices.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 环形排列中取 $n$ 块，不能取相邻，总和最大。证明可把问题化成「环上取 $n$ 个不相邻」。环的首尾互斥，故拆成去掉首、去掉尾的两段线性问题。线性部分用 $f[i][j]$：前 $i$ 个里选 $j$ 个不相邻的最大和，不选则 $f[i-1][j]$，选则 $f[i-2][j-1]+nums[i-1]$。两段取较大。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 slices 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1388.Pizza%20With%203n%20Slices/README.md
namespace method1 {
class Solution {
public:
    int maxSizeSlices(vector<int>& slices) {
        int n = slices.size() / 3;
        auto g = [&](vector<int>& nums) -> int {
            int m = nums.size();
            // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
            int f[m + 1][n + 1];
            memset(f, 0, sizeof f);
            for (int i = 1; i <= m; ++i) {
                for (int j = 1; j <= n; ++j) {
                    // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i - 1][j], (i >= 2 ? f[i - 2][j - 1] : 0) + nums[i - 1]);
                }
            }
            // 3. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return f[m][n];
        };
        vector<int> nums(slices.begin(), slices.end() - 1);
        int a = g(nums);
        nums = vector<int>(slices.begin() + 1, slices.end());
        int b = g(nums);
        return max(a, b);
    }
};
}

// 解法 2 · better optimized space
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/pizza-with-3n-slices.cpp
namespace method2 {
// Time:  O(n^2)
// Space: O(n)

// [observation]
// 1. we can never take two adjacent slices
// 2. if we want some set of N / 3 non-adjacent slices, there is always a way to take
//
// [proof]
// - for N = 3, it is obviously true.
// - for N' = N + 3,
//   - because it's impossible to have only one unwanted slices between all wanted slices.
//     if it's true, there will be 3N'/2 unwanted slices rather than 2N' unwanted ones, -><-
//   - so we can always find a sequence of two unwanted slices with one wanted slice
//     to take firstly, then we can find a way to take the remaining N ones by induction, QED

// better optimized space
class Solution {
public:
    int maxSizeSlices(vector<int>& slices) {
        return max(maxSizeSlicesLinear(slices, 0, slices.size() - 1),
                   maxSizeSlicesLinear(slices, 1, slices.size()));
    }

private:
    int maxSizeSlicesLinear(const vector<int>& slices, int start, int end) {
        vector<vector<int>> dp(2, vector<int>(slices.size() / 3 + 1));
        for (int i = start; i < end; ++i) {
            for (int j = min(((i - start + 1) - 1) / 2 + 1, int(slices.size()) / 3);
                 j >= 1;
                 --j) {
                // 写入 dp[i % 2][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i % 2][j] = max(dp[(i - 1 + 2) % 2][j],
                                   dp[(i - 2 + 2) % 2][j - 1] + slices[i]);
            }
        }
        return dp[(end - 1) % 2][slices.size() / 3];
    }
};
}

using Solution = method1::Solution;
