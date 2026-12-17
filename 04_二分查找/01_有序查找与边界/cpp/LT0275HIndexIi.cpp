// LeetCode 275 · H 指数 II / H-Index II · Medium
// 配套笔记  ../LT_0275_二分查找_H_指数_II.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,3,5,6]] → 3
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1453
// https://leetcode.cn/problems/h-index-ii/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 数组已升序，上一题的排序可以省去。 $citations[n-h]≥ h$ 当且仅当 $h$ 可行，对 $h$ 二分即可在对数时间内得到最大 $h$。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 citations 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md
namespace method1 {
class Solution {
public:
    int hIndex(vector<int>& citations) {
        int n = citations.size();
        int left = 0, right = n;
        while (left < right) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right + 1) >> 1;
            if (citations[n - mid] >= mid)
                left = mid;
            else
                right = mid - 1;
        }
        return left;
    }
};
}

using Solution = method1::Solution;
