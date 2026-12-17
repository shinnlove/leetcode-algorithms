// LeetCode 896 · 单调数列 / Monotonic Array · Easy
// 配套笔记  ../LT_0896_数组与哈希_单调数列.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3]] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #647
// https://leetcode.cn/problems/monotonic-array/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0896.Monotonic%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 判断数组是否单调不降或不升。 $n≤ 10^5$，一次遍历同时检查两种方向即可。 相邻两两比较，分别验证是否全 $≤$ 或全 $≥$，满足其一即为单调。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0896.Monotonic%20Array/README.md
namespace method1 {
class Solution {
public:
    bool isMonotonic(vector<int>& nums) {
        bool asc = false, desc = false;
        for (int i = 1; i < nums.size(); ++i) {
            if (nums[i - 1] < nums[i]) {
                asc = true;
            } else if (nums[i - 1] > nums[i]) {
                desc = true;
            }
            if (asc && desc) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
