// LeetCode 3785 · 避免禁用值的最小交换次数 / Minimum Swaps to Avoid Forbidden Values · Hard
// 配套笔记  ../LT_3785_贪心_避免禁用值的最小交换次数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[3,2,1]] → 1
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1809
// https://leetcode.cn/problems/minimum-swaps-to-avoid-forbidden-values/
// 多数投票与冲突配对
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 多数投票与冲突配对
// 先只在冲突位置确定可能的多数值，再判断非冲突位置能否替它吸收多余冲突。一次交换最多处理两个坏位置，也最多处理一个这个多数值的冲突。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp
namespace method1 {
// Time:  O(n)
// Space: O(1)

// boyer-moore majority vote algorithm, greedy
class Solution {
public:
    int minSwaps(vector<int>& nums, vector<int>& forbidden) {
        const auto& boyer_moore_majority_vote = [&]() {
            int result = 0, cnt = 0;
            for (int i = 0; i < size(nums); ++i) {
                if (nums[i] != forbidden[i]) {
                    continue;
                }
                if (cnt == 0) {
                    result = nums[i];
                }
                if (nums[i] == result) {
                    ++cnt;
                } else {
                    --cnt;
                }
            }
            return result; 
        };

        const auto& m = boyer_moore_majority_vote();
        int cnt = 0, cnt_m = 0, bal = 0;
        for (int i = 0; i < size(nums); ++i) {
            if (nums[i] != forbidden[i]) {
                if (nums[i] != m  && m != forbidden[i]) {
                    ++bal;
                }
                continue;
            }
            ++cnt;
            if (nums[i] != m) {
                ++bal;
            } else {
                --bal;
                ++cnt_m;
            }
        }
        return bal >= 0 ? max(cnt_m, (cnt + 1) / 2) : -1;
    }
};
}

// 解法 2 · 频数表, 贪心
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp
namespace method2 {
class Solution {
public:
    int minSwaps(vector<int>& nums, vector<int>& forbidden) {
        unordered_map<int, int> cnt1;
        for (const auto& x : nums) {
            // 1. cnt1 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt1[x];
        }
        unordered_map<int, int> cnt2;
        for (const auto& x : forbidden) {
            // 2. cnt2 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt2[x];
        }
        if (any_of(cbegin(cnt1), cend(cnt1), [&](const auto& x) {
            return x.second +cnt2[x.first] > size(nums);
        })) {
            return -1;
        }
        unordered_map<int, int> cnt3;
        int cnt = 0, cnt_m = 0;
        for (int i = 0; i < size(nums); ++i) {
            if (nums[i] != forbidden[i]) {
                continue;
            }
            ++cnt;
            // 3. cnt_m 是滚动维护的历史最大值。新候选 ++cnt3[nums[i]] 不能改进时保留原值。
            cnt_m = max(cnt_m, ++cnt3[nums[i]]);
        }
        return max(cnt_m, (cnt + 1) / 2);
    }
};
}

using Solution = method1::Solution;
