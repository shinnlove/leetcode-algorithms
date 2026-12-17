// LeetCode 384 · 打乱数组 / Shuffle an Array · Medium
// 配套笔记  ../LT_0384_数学与数论_打乱数组.md
// 手算样例 1（参数列表 → 参考结果）  [["Solution","shuffle","reset","shuffle"],[[[1,2,3]],[],[],[]]] → [null,[3,1,2],[1,2,3],[1,3,2]]
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #726
// https://leetcode.cn/problems/shuffle-an-array/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0384.Shuffle%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 等概率交换洗牌
// 实现重置与均匀乱序。重置须保留原数组副本。Fisher–Yates 从左到右把 $i$ 与 $[i,n)$ 中随机位置交换，每个排列等概。 `reset` 从副本拷回；`shuffle` 就地洗牌后返回。
// 保存初始数组 O(n)。Fisher–Yates 洗牌 O(n)，生成独立数组时额外 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0384.Shuffle%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> nums;
    vector<int> original;

    Solution(vector<int>& nums) {
        this->nums = nums;
        this->original.resize(nums.size());
        copy(nums.begin(), nums.end(), original.begin());
    }

    vector<int> reset() {
        copy(original.begin(), original.end(), nums.begin());
        return nums;
    }

    vector<int> shuffle() {
        for (int i = 0; i < nums.size(); ++i) {
            int j = i + rand() % (nums.size() - i);
            swap(nums[i], nums[j]);
        }
        return nums;
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(nums);
 * vector<int> param_1 = obj->reset();
 * vector<int> param_2 = obj->shuffle();
 */
}

using Solution = method1::Solution;
