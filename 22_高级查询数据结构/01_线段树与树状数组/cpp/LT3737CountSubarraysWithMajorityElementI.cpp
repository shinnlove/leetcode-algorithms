// LeetCode 3737 · 统计主要元素子数组数目 I / Count Subarrays With Majority Element I · Medium
// 配套笔记  ../LT_3737_高级查询数据结构_统计主要元素子数组数目_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3],2] → 5
// 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
// 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #869
// https://leetcode.cn/problems/count-subarrays-with-majority-element-i/
// 枚举、优化前
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3737.Count%20Subarrays%20With%20Majority%20Element%20I/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/169/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 主要元素要求 $target$ 的次数严格大于长度的一半。约束允许枚举全部子数组：固定左端点向右扫描并维护 $target$ 的出现次数，用 $2·cnt>len$ 判定。 我们可以枚举所有子数组，并维护一个计数器 $cnt$ 来记录子数组中 $target$ 出现的次数，然后判断 $target$ 是否为该子数组的主要元素。 具体地，我们枚举子数组的起始位置 $i$，范围为 $[0, n-1]$，然后枚举子数组的结束位置 $j$，范围为 $[i, n-1]$。对于每个子数组 $nums[i..j]$，我们更新计数器 $cnt$。如果 $cnt × 2 > j - i + 1$，说明 $target$ 是该子数组的主要元素，我们将答案加 $1$。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3737.Count%20Subarrays%20With%20Majority%20Element%20I/README.md
namespace method1 {
class Solution {
public:
    int countMajoritySubarrays(vector<int>& nums, int target) {
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int cnt = 0;
            for (int j = i; j < n; ++j) {
                cnt += nums[j] == target;
                if (cnt * 2 > j - i + 1) {
                    ++ans;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和, 频数表
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-subarrays-with-majority-element-i.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// prefix sum, freq table
class Solution {
public:
    int countMajoritySubarrays(vector<int>& nums, int target) {
        vector<int> cnt((2 * size(nums) + 1) + 1);
        vector<int> prefix((2 * size(nums) + 1) + 1);
        prefix[size(nums) + 1] = cnt[size(nums) + 1] = 1;
        int result = 0, curr = size(nums) + 1;
        for (const auto& x : nums) {
            curr += (x == target) ? +1 : -1;
            ++cnt[curr];
            prefix[curr] = prefix[curr - 1] + cnt[curr];
            result += prefix[curr - 1];
        }
        return result;
    }
};
}


using Solution = method1::Solution;
