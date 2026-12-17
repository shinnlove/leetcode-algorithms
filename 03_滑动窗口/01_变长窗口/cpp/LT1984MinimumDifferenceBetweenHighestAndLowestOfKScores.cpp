// LeetCode 1984 · 学生分数的最小差值 / Minimum Difference Between Highest and Lowest of K Scores · Easy
// 配套笔记  ../LT_1984_滑动窗口_学生分数的最小差值.md
// 手算样例 1（参数列表 → 参考结果）  [[90],1] → 0
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1045
// https://leetcode.cn/problems/minimum-difference-between-highest-and-lowest-of-k-scores/
// 排序 + 滑动窗口
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1984.Minimum%20Difference%20Between%20Highest%20and%20Lowest%20of%20K%20Scores/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 滑动窗口
// 选 $k$ 个分数使最大最小之差最小。排序后最优的 $k$ 个必连续，否则两端只会更远。 对每个窗口 $nums[i+k-1]-nums[i]$ 取最小。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是学生的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1984.Minimum%20Difference%20Between%20Highest%20and%20Lowest%20of%20K%20Scores/README.md
namespace method1 {
class Solution {
public:
    int minimumDifference(vector<int>& nums, int k) {
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int ans = 1e5;
        for (int i = 0; i < nums.size() - k + 1; ++i) {
            // 2. ans 是滚动维护的历史最小值。新候选 nums[i + k - 1] - nums[i] 不能改进时保留原值。
            ans = min(ans, nums[i + k - 1] - nums[i]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
