// LeetCode 1288 · 删除被覆盖区间 / Remove Covered Intervals · Medium
// 配套笔记  ../LT_1288_区间与扫描线_删除被覆盖区间.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,4],[3,6],[2,8]]] → 2
// 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
// 12_区间与扫描线 / 01_合并插入与交集 · 全局 #522
// https://leetcode.cn/problems/remove-covered-intervals/
// 排序、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1288.Remove%20Covered%20Intervals/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-covered-intervals.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 判断区间是否被另一个完全覆盖。按左端升序、左端相同时右端降序排序后，靠前的区间不可能被后面更窄的区间盖住。只需维护已见最大右端：当前右端更大则不被覆盖。排序把二维包含变成一维右端比较。 我们可以按照区间的左端点升序排序，如果左端点相同，则按照右端点降序排序。 排序后，我们可以遍历区间，如果当前区间的右端点大于之前的右端点，说明当前区间不被覆盖，答案加一。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是区间的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1288.Remove%20Covered%20Intervals/README.md
namespace method1 {
class Solution {
public:
    int removeCoveredIntervals(vector<vector<int>>& intervals) {
        // 直接重排 intervals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(intervals, [](const vector<int>& a, const vector<int>& b) {
            return a[0] == b[0] ? a[1] > b[1] : a[0] < b[0];
        });
        int ans = 0, pre = INT_MIN;
        for (const auto& e : intervals) {
            int cur = e[1];
            if (cur > pre) {
                ++ans;
                pre = cur;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// An interval is "covered" if another interval completely contains it. We check every pair of intervals to see if one covers the other. For interval `i` to be covered by interval `j`, we need `j`'s start to be at or before `i`'s start, and `j`'s end to be at or after `i`'s end. We count how many intervals are not covered by any other.
// 时间: O(n ^ 2) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-covered-intervals.md
namespace method2 {
class Solution {
public:
    int removeCoveredIntervals(vector<vector<int>>& intervals) {
        int n = intervals.size();
        int res = n;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && intervals[j][0] <= intervals[i][0] &&
                    intervals[j][1] >= intervals[i][1]) {
                    res--;
                    break;
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
