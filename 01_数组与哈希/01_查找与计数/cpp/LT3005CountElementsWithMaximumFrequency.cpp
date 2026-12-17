// LeetCode 3005 · 最大频率元素计数 / Count Elements With Maximum Frequency · Easy
// 配套笔记  ../LT_3005_数组与哈希_最大频率元素计数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,1,4]] → 4
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #841
// https://leetcode.cn/problems/count-elements-with-maximum-frequency/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3005.Count%20Elements%20With%20Maximum%20Frequency/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// $n ≤ 100$，统计频次后按定义求和即可。需要的是「达到最高频次的那些元素的频次之和」，而非这样的元素种类数。 先得到每个值的出现次数，再取最大值 $mx$，最后把所有等于 $mx$ 的次数相加。 一次计数、一次扫描最大值即可，哈希表或数组均可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3005.Count%20Elements%20With%20Maximum%20Frequency/README.md
namespace method1 {
class Solution {
public:
    int maxFrequencyElements(vector<int>& nums) {
        int cnt[101]{};
        for (int x : nums) {
            // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        int ans = 0, mx = -1;
        for (int x : cnt) {
            if (mx < x) {
                mx = x;
                ans = x;
            } else if (mx == x) {
                // 2. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += x;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 频数表
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-elements-with-maximum-frequency.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// freq table
class Solution {
public:
    int maxFrequencyElements(vector<int>& nums) {
        unordered_map<int, int> cnt;
        int mx = 0;
        for (const auto& x : nums) {
            // mx 是滚动维护的历史最大值。新候选 ++cnt[x] 不能改进时保留原值。
            mx = max(mx, ++cnt[x]);
        }
        int result = 0;
        for (const auto& [_, v] : cnt) {
            if (v == mx) {
                result += v;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
