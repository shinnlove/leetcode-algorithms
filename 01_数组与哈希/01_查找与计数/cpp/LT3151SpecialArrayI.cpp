// LeetCode 3151 · 特殊数组 I / Special Array I · Easy
// 配套笔记  ../LT_3151_数组与哈希_特殊数组_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1]] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1216
// https://leetcode.cn/problems/special-array-i/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3151.Special%20Array%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 特殊数组要求相邻元素奇偶性不同。任一相等奇偶即失败，不必看更远的元素。 $n$ 很小，一次相邻比较足够。 对 `pairwise(nums)` 检查模 $2$ 是否都不同，全部不同则返回真。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3151.Special%20Array%20I/README.md
namespace method1 {
class Solution {
public:
    bool isArraySpecial(vector<int>& nums) {
        for (int i = 1; i < nums.size(); ++i) {
            if (nums[i] % 2 == nums[i - 1] % 2) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
