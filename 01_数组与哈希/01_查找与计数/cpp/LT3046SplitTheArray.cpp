// LeetCode 3046 · 分割数组 / Split the Array · Easy
// 配套笔记  ../LT_3046_数组与哈希_分割数组.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,3,4]] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1307
// https://leetcode.cn/problems/split-the-array/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3046.Split%20the%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 把数组分成两个等长子集，各自元素互异。 $n ≤ 100$。 每个值最多出现两次，才能分别放进两个子集；出现三次则必在某一侧重复。 因此只需看最大频次是否小于 $3$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3046.Split%20the%20Array/README.md
namespace method1 {
class Solution {
public:
    bool isPossibleToSplit(vector<int>& nums) {
        int cnt[101]{};
        for (int x : nums) {
            if (++cnt[x] >= 3) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
