// LeetCode 1748 · 唯一元素的和 / Sum of Unique Elements · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #840
// https://leetcode.cn/problems/sum-of-unique-elements/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1748.Sum%20of%20Unique%20Elements/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 只把恰好出现一次的元素求和。值域与长度均不超过 $100$，计数后筛频次为 $1$ 的键即可。
// 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 和 m 分别是数组 nums 的长度和 nums 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1748.Sum%20of%20Unique%20Elements/README.md
namespace method1 {
class Solution {
public:
    int sumOfUnique(vector<int>& nums) {
        int cnt[101]{};
        for (int& x : nums) {
            ++cnt[x];
        }
        int ans = 0;
        for (int x = 0; x < 101; ++x) {
            if (cnt[x] == 1) {
                ans += x;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-unique-elements.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    int sumOfUnique(vector<int>& nums) {
        unordered_map<int, int> count;
        for (const auto& num : nums) {
            ++count[num];
        }
        return accumulate(cbegin(count), cend(count), 0,
                          [](const auto& total, const auto& p) {
                              return total + (p.second == 1 ? p.first : 0);
                          });
    }
};
}

using Solution = method1::Solution;
