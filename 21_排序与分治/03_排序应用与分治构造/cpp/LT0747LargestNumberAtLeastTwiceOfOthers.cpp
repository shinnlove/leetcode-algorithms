// LeetCode 747 · 至少是其他数字两倍的最大数 / Largest Number At Least Twice of Others · Easy
// 配套笔记  ../LT_0747_排序与分治_至少是其他数字两倍的最大数.md
// 手算样例 1（参数列表 → 参考结果）  [[3,6,1,0]] → 1
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1706
// https://leetcode.cn/problems/largest-number-at-least-twice-of-others/
// 遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0747.Largest%20Number%20At%20Least%20Twice%20of%20Others/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历
// 判断唯一最大值是否至少是其余元素的两倍。长度不超过 $50$，找出最大与次大比较即可。 最大值唯一，故只需 $x≥ 2y$。取最大的两个数，再用 $index$ 找回 $x$ 的下标。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0747.Largest%20Number%20At%20Least%20Twice%20of%20Others/README.md
namespace method1 {
class Solution {
public:
    int dominantIndex(vector<int>& nums) {
        int n = nums.size();
        int k = 0;
        for (int i = 0; i < n; ++i) {
            if (nums[k] < nums[i]) {
                k = i;
            }
        }
        for (int i = 0; i < n; ++i) {
            if (k != i && nums[k] < nums[i] * 2) {
                return -1;
            }
        }
        return k;
    }
};
}

using Solution = method1::Solution;
