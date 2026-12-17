// LeetCode 539 · 最小时间差 / Minimum Time Difference · Medium
// 配套笔记  ../LT_0539_字符串专项_最小时间差.md
// 手算样例 1（参数列表 → 参考结果）  [["23:59","00:00"]] → 1
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1355
// https://leetcode.cn/problems/minimum-time-difference/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0539.Minimum%20Time%20Difference/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 最小时间差出现在排序后的相邻时刻，还要比较「最后一个与第一个跨午夜」的差。时刻只有 $1440$ 种，点数超过 $1440$ 必有重复，差为 $0$。 化成分钟后排序，再把首元素加 $1440$ 接到末尾，相邻差的最小值即为答案。排序决定总复杂度。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为时间点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0539.Minimum%20Time%20Difference/README.md
namespace method1 {
class Solution {
public:
    int findMinDifference(vector<string>& timePoints) {
        if (timePoints.size() > 1440) {
            return 0;
        }
        int n = timePoints.size();
        vector<int> nums(n + 1);
        for (int i = 0; i < n; ++i) {
            int hours = stoi(timePoints[i].substr(0, 2));
            int minutes = stoi(timePoints[i].substr(3, 2));
            nums[i] = hours * 60 + minutes;
        }
        sort(nums.begin(), nums.begin() + n);
        nums[n] = nums[0] + 1440;
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MAX;
        for (int i = 1; i <= n; ++i) {
            // 2. ans 是滚动维护的历史最小值。新候选 nums[i] - nums[i - 1] 不能改进时保留原值。
            ans = min(ans, nums[i] - nums[i - 1]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
