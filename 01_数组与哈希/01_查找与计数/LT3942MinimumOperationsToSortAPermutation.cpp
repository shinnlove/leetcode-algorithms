// LeetCode 3942 · 排序排列的最少操作数 / Minimum Operations to Sort a Permutation · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #1844
// https://leetcode.cn/problems/minimum-operations-to-sort-a-permutation/
// 分类讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3942.Minimum%20Operations%20to%20Sort%20a%20Permutation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分类讨论
// 允许的操作是旋转与翻转的组合，并不能任意重排。排列若能排序，从 $0$ 出发沿环看必须是单调递增或沿反方向单调递增。 找到 $0$ 的位置 $zero$，检查步长 $+1$ 与 $-1$ 两种环序是否递增。对每种合法方向，旋转次数与「先翻再旋再翻」的次数可直接由 $zero$ 与 $n$ 算出，取最小；两种方向都不成立则无法排序。 验证为 $O(n)$，无需模拟每一步操作。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3942.Minimum%20Operations%20to%20Sort%20a%20Permutation/README.md
namespace method1 {
class Solution {
public:
    int minOperations(vector<int>& nums) {
        int n = nums.size();

        int zero = ranges::find(nums, 0) - nums.begin();

        auto check = [&](int step) -> bool {
            for (int i = 1; i < n; i++) {
                int prev = (zero + (i - 1) * step + n) % n;
                int curr = (zero + i * step + n) % n;

                if (nums[prev] > nums[curr]) {
                    return false;
                }
            }
            return true;
        };

        int ans = INT_MAX;

        if (check(1)) {
            ans = min(ans, zero);
            ans = min(ans, n - zero + 2);
        }

        if (check(-1)) {
            ans = min(ans, zero + 2);
            ans = min(ans, n - zero);
        }

        return ans == INT_MAX ? -1 : ans;
    }
};
}

using Solution = method1::Solution;
