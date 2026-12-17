// LeetCode 2874 · 有序三元组中的最大值 II / Maximum Value of an Ordered Triplet II · Medium
// 配套笔记  ../LT_2874_数组与哈希_有序三元组中的最大值_II.md
// 手算样例 1（参数列表 → 参考结果）  [[12,6,1,2,7]] → 77
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1434
// https://leetcode.cn/problems/maximum-value-of-an-ordered-triplet-ii/
// 维护前缀最大值和最大差值
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2874.Maximum%20Value%20of%20an%20Ordered%20Triplet%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护前缀最大值和最大差值
// 与上一题公式相同而 $n$ 更大，三重枚举不可行。仍在一次扫描中维护前缀最大值与最大差值，按 $k$ 更新答案后再更新差值和最大值，保证下标顺序。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2874.Maximum%20Value%20of%20an%20Ordered%20Triplet%20II/README.md
namespace method1 {
class Solution {
public:
    long long maximumTripletValue(vector<int>& nums) {
        long long ans = 0, mxDiff = 0;
        int mx = 0;
        for (int x : nums) {
            // 1. ans 是滚动维护的历史最大值。新候选 mxDiff * x 不能改进时保留原值。
            ans = max(ans, mxDiff * x);
            mxDiff = max(mxDiff, 1LL * mx - x);
            // 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
