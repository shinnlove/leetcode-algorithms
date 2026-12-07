// LeetCode 1920 · 基于排列构建数组 / Build Array from Permutation · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #529
// https://leetcode.cn/problems/build-array-from-permutation/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1920.Build%20Array%20from%20Permutation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $ans[i]=nums[nums[i]]$ 已由题面给出，且允许使用额外数组。直接按定义构造即可，不必原地编码。 一次遍历写下每个映射，时间为 $O(n)$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1920.Build%20Array%20from%20Permutation/README.md
namespace method1 {
class Solution {
public:
    vector<int> buildArray(vector<int>& nums) {
        vector<int> ans;
        for (int& num : nums) {
            ans.push_back(nums[num]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
