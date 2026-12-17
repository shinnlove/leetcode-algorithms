// LeetCode 1929 · 数组串联 / Concatenation of Array · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #350
// https://leetcode.cn/problems/concatenation-of-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1929.Concatenation%20of%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 答案定义为原数组首尾相接。直接拼接两份 $nums$ 即满足下标映射，无需逐格赋值循环。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1929.Concatenation%20of%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> getConcatenation(vector<int>& nums) {
        for (int i = 0, n = nums.size(); i < n; ++i) {
            nums.push_back(nums[i]);
        }
        return nums;
    }
};
}

using Solution = method1::Solution;
