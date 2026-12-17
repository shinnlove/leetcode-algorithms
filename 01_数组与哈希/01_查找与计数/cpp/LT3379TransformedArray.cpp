// LeetCode 3379 · 转换数组 / Transformed Array · Easy
// 配套笔记  ../LT_3379_数组与哈希_转换数组.md
// 手算样例 1（参数列表 → 参考结果）  [[3,-2,1,1]] → [1,1,1,3]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1514
// https://leetcode.cn/problems/transformed-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3379.Transformed%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 从 $i$ 出发按 $nums[i]$ 的符号移动 $|nums[i]|$ 步（环形），写入落点的值。 $n ≤ 100$，直接算下标。 步数对 $n$ 取模时注意负数： $(i + x \bmod n + n) \bmod n$ 即可。 结果数组与原数组分离，避免覆盖尚未使用的 $nums[i]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3379.Transformed%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> constructTransformedArray(vector<int>& nums) {
        int n = nums.size();
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            ans[i] = nums[(i + nums[i] % n + n) % n];
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
