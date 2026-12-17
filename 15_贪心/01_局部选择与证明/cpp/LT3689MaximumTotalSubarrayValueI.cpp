// LeetCode 3689 · 最大子数组总值 I / Maximum Total Subarray Value I · Medium
// 配套笔记  ../LT_3689_贪心_最大子数组总值_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,2],2] → 4
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #909
// https://leetcode.cn/problems/maximum-total-subarray-value-i/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3689.Maximum%20Total%20Subarray%20Value%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 子数组值为段内最大值减最小值。选 $k$ 个子数组（可重叠）使值和最大。任意子数组的值不超过全局 $max-min$，而包含全局最值的那段恰好取到该上界。 因此每次都选「覆盖全局最大与最小」的子数组， $k$ 次贡献均为 $max-min$。 答案为 $k·(max(nums)-min(nums))$。 我们可以发现，子数组的值只与全局的最大值和最小值有关。因此，我们只需要找到全局的最大值和最小值，然后用它们的差乘以 $k$ 即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3689.Maximum%20Total%20Subarray%20Value%20I/README.md
namespace method1 {
class Solution {
public:
    long long maxTotalValue(vector<int>& nums, int k) {
        auto [mn, mx] = minmax_element(nums.begin(), nums.end());
        return 1LL * k * (*mx - *mn);
    }
};
}

using Solution = method1::Solution;
