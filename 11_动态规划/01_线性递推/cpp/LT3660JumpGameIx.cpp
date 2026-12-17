// LeetCode 3660 · 跳跃游戏 IX / Jump Game IX · Medium
// 配套笔记  ../LT_3660_动态规划_跳跃游戏_IX.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → [2,2,3]
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1472
// https://leetcode.cn/problems/jump-game-ix/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3660.Jump%20Game%20IX/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 从 $i$ 出发按规则跳跃，求能到达的最大值。直接模拟每点的跳跃链为平方级。 前缀最大值 $preMax[i]$ 是向左能「抬升」到的上界；右侧最小值 $sufMin$ 决定能否跨过 $i$ 继续向右。 从右往左：若 $preMax[i]>sufMin$，则 $i$ 能走到 $i+1$ 所能到的值，故 $ans[i]=ans[i+1]$；否则停留在 $preMax[i]$。再更新 $sufMin$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3660.Jump%20Game%20IX/README.md
namespace method1 {
class Solution {
public:
    vector<int> maxValue(vector<int>& nums) {
        int n = nums.size();
        vector<int> ans(n);
        vector<int> preMax(n, nums[0]);
        for (int i = 1; i < n; ++i) {
            preMax[i] = max(preMax[i - 1], nums[i]);
        }
        int sufMin = 1 << 30;
        for (int i = n - 1; i >= 0; --i) {
            ans[i] = preMax[i] > sufMin ? ans[i + 1] : preMax[i];
            // sufMin 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
            sufMin = min(sufMin, nums[i]);
        }
        return ans;
    }
};
}

// 解法 2 · graph, 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/jump-game-ix.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// graph, prefix sum
class Solution {
public:
    vector<int> maxValue(vector<int>& nums) {
        vector<int> result(size(nums));
        result[0] = nums[0];
        for (int i = 0; i + 1 < size(nums); ++i) {
            result[i + 1] = max(result[i], nums[i + 1]);
        }
        for (int i = size(nums) - 1, mn = numeric_limits<int>::max(); i >= 0; --i) {
            if (result[i] > mn) {
                result[i] = result[i + 1];
            }
            // mn 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
            mn = min(mn, nums[i]);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
