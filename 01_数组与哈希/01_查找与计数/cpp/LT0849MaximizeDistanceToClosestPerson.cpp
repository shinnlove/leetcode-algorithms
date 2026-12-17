// LeetCode 849 · 到最近的人的最大距离 / Maximize Distance to Closest Person · Medium
// 配套笔记  ../LT_0849_数组与哈希_到最近的人的最大距离.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,0,0,1,0,1]] → 2
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1231
// https://leetcode.cn/problems/maximize-distance-to-closest-person/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0849.Maximize%20Distance%20to%20Closest%20Person/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 在空座位中选一个，最大化到最近有人座位的距离。端点空位的距离是到第一个/最后一个有人座位的距离，中间空段的最佳位置在段中点。 一次遍历记录首尾有人下标及相邻有人座位的最大间隔。答案取「最左空段、最右空段、中间间隔的一半」三者最大。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 seats 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0849.Maximize%20Distance%20to%20Closest%20Person/README.md
namespace method1 {
class Solution {
public:
    int maxDistToClosest(vector<int>& seats) {
        int first = -1, last = -1;
        int d = 0, n = seats.size();
        for (int i = 0; i < n; ++i) {
            if (seats[i] == 1) {
                if (last != -1) {
                    // d 是滚动维护的历史最大值。新候选 i - last 不能改进时保留原值。
                    d = max(d, i - last);
                }
                if (first == -1) {
                    first = i;
                }
                last = i;
            }
        }
        return max({d / 2, max(first, n - last - 1)});
    }
};
}

using Solution = method1::Solution;
