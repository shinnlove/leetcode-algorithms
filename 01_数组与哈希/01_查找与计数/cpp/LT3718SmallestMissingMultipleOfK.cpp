// LeetCode 3718 · 缺失的最小倍数 / Smallest Missing Multiple of K · Easy
// 配套笔记  ../LT_3718_数组与哈希_缺失的最小倍数.md
// 手算样例 1（参数列表 → 参考结果）  [[8,2,3,4,6],2] → 10
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1583
// https://leetcode.cn/problems/smallest-missing-multiple-of-k/
// 哈希表 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3718.Smallest%20Missing%20Multiple%20of%20K/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 所求是最小的正倍数 $k,2k,\ldots$ 中未出现者。 $n$ 与 $k$ 都不超过 $100$，先把数组放入集合，再从小到大枚举倍数即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3718.Smallest%20Missing%20Multiple%20of%20K/README.md
namespace method1 {
class Solution {
public:
    int missingMultiple(vector<int>& nums, int k) {
        unordered_set<int> s;
        for (int x : nums) {
            s.insert(x);
        }
        for (int i = 1;; ++i) {
            int x = k * i;
            if (!s.contains(x)) {
                return x;
            }
        }
    }
};
}

using Solution = method1::Solution;
