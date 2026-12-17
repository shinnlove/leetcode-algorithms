// LeetCode 910 · 最小差值 II / Smallest Range II · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1849
// https://leetcode.cn/problems/smallest-range-ii/
// 贪心 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0910.Smallest%20Range%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 枚举
// 每个数只能 $+k$ 或 $-k$，枚举 $2^n$ 种分配不可行。排序后，较小的应倾向 $+k$，较大的倾向 $-k$，最优划分是某个前缀加 $k$、后缀减 $k$。 枚举分界 $i$，新的最小值为 $min(nums[0]+k,\,nums[i]-k)$，最大值为 $max(nums[i-1]+k,\,nums[-1]-k)$，取所有极差与原极差的最小值。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0910.Smallest%20Range%20II/README.md
namespace method1 {
class Solution {
public:
    int smallestRangeII(vector<int>& nums, int k) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        int ans = nums[n - 1] - nums[0];
        for (int i = 1; i < n; ++i) {
            int mi = min(nums[0] + k, nums[i] - k);
            int mx = max(nums[i - 1] + k, nums[n - 1] - k);
            ans = min(ans, mx - mi);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
