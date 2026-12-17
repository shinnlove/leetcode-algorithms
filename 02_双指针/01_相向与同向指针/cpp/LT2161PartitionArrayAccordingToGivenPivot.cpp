// LeetCode 2161 · 根据给定数字划分数组 / Partition Array According to Given Pivot · Medium
// 配套笔记  ../LT_2161_双指针_根据给定数字划分数组.md
// 手算样例 1（参数列表 → 参考结果）  [[9,12,5,10,14,3,10],10] → [9,5,3,10,10,12,14]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #645
// https://leetcode.cn/problems/partition-array-according-to-given-pivot/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2161.Partition%20Array%20According%20to%20Given%20Pivot/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 相对 $pivot$ 分成小于、等于、大于三段，且各段保持原相对顺序。稳定划分一次扫描即可。 三个列表按出现顺序收集，再拼接。 额外空间与 $n$ 同阶。 我们可以遍历数组 $nums$，按顺序找出所有小于 $pivot$ 的元素，所有等于 $pivot$ 的元素，以及所有大于 $pivot$ 的元素，然后将它们按照题目要求的顺序拼接起来。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2161.Partition%20Array%20According%20to%20Given%20Pivot/README.md
namespace method1 {
class Solution {
public:
    vector<int> pivotArray(vector<int>& nums, int pivot) {
        vector<int> ans;
        for (int& x : nums) {
            // 边界自测  令 x 恰好等于 pivot，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (x < pivot) {
                ans.push_back(x);
            }
        }
        for (int& x : nums) {
            if (x == pivot) {
                ans.push_back(x);
            }
        }
        for (int& x : nums) {
            if (x > pivot) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
