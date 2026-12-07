// LeetCode 1893 · 检查是否区域内所有整数都被覆盖 / Check if All the Integers in a Range Are Covered · Easy
// 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1997
// https://leetcode.cn/problems/check-if-all-the-integers-in-a-range-are-covered/
// 差分数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1893.Check%20if%20All%20the%20Integers%20in%20a%20Range%20Are%20Covered/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 判断 $[left,right]$ 是否都被给定区间覆盖。值域不超过 $50$，不必用线段树。 差分数组在每个 $[l,r]$ 的左端 $+1$、右端后一位 $-1$，前缀和即该点被覆盖次数。若 $[left,right]$ 中出现前缀和为 $0$ 的点则未完全覆盖。
// 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 ranges 的长度，而 M 是区间的最大值，本题中 M ≤ 50。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1893.Check%20if%20All%20the%20Integers%20in%20a%20Range%20Are%20Covered/README.md
namespace method1 {
class Solution {
public:
    bool isCovered(vector<vector<int>>& ranges, int left, int right) {
        vector<int> diff(52);
        for (auto& range : ranges) {
            int l = range[0], r = range[1];
            ++diff[l];
            --diff[r + 1];
        }
        int s = 0;
        for (int i = 0; i < diff.size(); ++i) {
            s += diff[i];
            if (s <= 0 && left <= i && i <= right) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · if r is big, this is better
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-all-the-integers-in-a-range-are-covered.cpp
namespace method2 {
class Solution {
public:
    bool isCovered(vector<vector<int>>& ranges, int left, int right) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(ranges), end(ranges));
        for (const auto& r : ranges) {
            if (r[0] <= left && left <= r[1]) {
                left = r[1] + 1;
            }
        }
        return left > right;
    }
};
}

using Solution = method1::Solution;
