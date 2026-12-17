// LeetCode 3010 · 将数组分成最小总代价的子数组 I / Divide an Array Into Subarrays With Minimum Cost I · Easy
// 配套笔记  ../LT_3010_排序与分治_将数组分成最小总代价的子数组_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,12]] → 6
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #816
// https://leetcode.cn/problems/divide-an-array-into-subarrays-with-minimum-cost-i/
// 遍历找最小值和次小值
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3010.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历找最小值和次小值
// $n ≤ 50$，分成三段，代价为各段首元素之和。第一段的首元素固定为 $nums[0]$。 其余两个首元素来自下标 $[1,n)$，且互不相同。要使和最小，应取该区间的最小与次小值。 一遍扫描维护最小、次小即可，无需真正切分数组。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3010.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20I/README.md
namespace method1 {
class Solution {
public:
    int minimumCost(vector<int>& nums) {
        int a = nums[0], b = 100, c = 100;
        for (int i = 1; i < nums.size(); ++i) {
            // 边界自测  令 nums[i] 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (nums[i] < b) {
                c = b;
                b = nums[i];
            } else if (nums[i] < c) {
                c = nums[i];
            }
        }
        return a + b + c;
    }
};
}

// 解法 2 · array, 快速选择
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/divide-an-array-into-subarrays-with-minimum-cost-i.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// array, quick select
class Solution {
public:
    int minimumCost(vector<int>& nums) {
        nth_element(begin(nums) + 1, (begin(nums) + 1) + (2 - 1), end(nums));
        return nums[0] + nums[1] + nums[2];
    }
};
}

using Solution = method1::Solution;
