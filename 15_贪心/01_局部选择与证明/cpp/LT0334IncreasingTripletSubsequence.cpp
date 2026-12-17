// LeetCode 334 · 递增的三元子序列 / Increasing Triplet Subsequence · Medium
// 配套笔记  ../LT_0334_贪心_递增的三元子序列.md
// 维护长度一和长度二的最小末尾，是 LIS 的特例。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → true
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #187
// https://leetcode.cn/problems/increasing-triplet-subsequence/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0334.Increasing%20Triplet%20Subsequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护最小第一项和第二项
// 判断是否存在下标递增且值严格递增的三元组。枚举中间点为 $O(n^2)$。只需知道左侧更小值与当前可接的第二小值。 维护 $mi<mid$，扫描时：大于 $mid$ 则已构成三元；否则若不大于 $mi$ 则更新 $mi$，不然更新 $mid$。 $mid$ 的原下标不必保存，因其一定出现在更小的 $mi$ 之后。
// 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0334.Increasing%20Triplet%20Subsequence/README.md
namespace method1 {
class Solution {
public:
    bool increasingTriplet(vector<int>& nums) {
        int mi = INT_MAX, mid = INT_MAX;
        for (int num : nums) {
            if (num > mid) return true;
            // 边界自测  令 num 恰好等于 mi，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (num <= mi)
                mi = num;
            else
                mid = num;
        }
        return false;
    }
};
}

// 解法 2 · 二分查找
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/increasing-triplet-subsequence.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    bool increasingTriplet(vector<int>& nums) {
        int min = numeric_limits<int>::max(), a = numeric_limits<int>::max(), b = numeric_limits<int>::max();
        for (const auto& c : nums) {
            // 边界自测  令 min 恰好等于 c，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (min >= c) {
                min = c;
            } else if (b >= c) {
                a = min, b = c;
            } else {  // a < b < c
                return true;
            }
        }
        return false;
    }
};

// Time:  O(n * logk)
// Space: O(k)
// Generalization of k-uplet.
class Solution_Generalization {
public:
    bool increasingTriplet(vector<int>& nums) {
        return increasingKUplet(nums, 3);
    }

private:
    bool increasingKUplet(const vector<int>& nums, const size_t k) {
        vector<int> inc(k - 1, numeric_limits<int>::max());
        for (const auto& num : nums) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto it = lower_bound(inc.begin(), inc.end(), num);
            if (distance(inc.begin(), it) >= k - 1) {
                return true;
            }
            *it = num;
        }
        return k == 0;
    }
};
}

using Solution = method1::Solution;
