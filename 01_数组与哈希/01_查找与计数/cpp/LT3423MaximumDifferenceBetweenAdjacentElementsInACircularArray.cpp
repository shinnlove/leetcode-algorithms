// LeetCode 3423 · 循环数组中相邻元素的最大差值 / Maximum Difference Between Adjacent Elements in a Circular Array · Easy
// 配套笔记  ../LT_3423_数组与哈希_循环数组中相邻元素的最大差值.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,4]] → 3
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1130
// https://leetcode.cn/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3423.Maximum%20Difference%20Between%20Adjacent%20Elements%20in%20a%20Circular%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 环形数组的相邻差还包含首尾一对。 $n≤ 100$，扫一遍即可。 把 $nums[0]$ 接到末尾后，所有相邻对都落在线性序列里，无需特判最后一对。 因此对 $nums+[nums[0]]$ 做 $pairwise$，取绝对差的最大值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3423.Maximum%20Difference%20Between%20Adjacent%20Elements%20in%20a%20Circular%20Array/README.md
namespace method1 {
class Solution {
public:
    int maxAdjacentDistance(vector<int>& nums) {
        int ans = abs(nums[0] - nums.back());
        for (int i = 1; i < nums.size(); ++i) {
            // ans 是滚动维护的历史最大值。新候选 abs(nums[i] - nums[i - 1]) 不能改进时保留原值。
            ans = max(ans, abs(nums[i] - nums[i - 1]));
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
