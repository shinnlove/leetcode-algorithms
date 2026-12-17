// LeetCode 986 · 区间列表的交集 / Interval List Intersections · Medium
// 配套笔记  ../LT_0986_双指针_区间列表的交集.md
// 两个有序不相交列表，用双指针求交集。
// 手算样例 2（参数列表 → 参考结果）  [[[1,3],[5,9]],[]] → []
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #370
// https://leetcode.cn/problems/interval-list-intersections/
// 双指针、Line Sweep、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0986.Interval%20List%20Intersections/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/interval-list-intersections.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 两份闭区间列表各自已按端点排序且内部不相交，求所有交集。双指针指向当前区间，交集为 $[max(s_1,s_2),min(e_1,e_2)]$，若左端不超过右端则记录。结束较早的那条指针前进。 交集左端取两者较大起点，右端取较小终点；左端不大于右端才有交。结束更早的区间不可能与后续当前区间继续相交，因此移动其指针。
// 时间 O(m+n)，辅助空间 O(1)，输出 O(m+n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0986.Interval%20List%20Intersections/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> intervalIntersection(vector<vector<int>>& firstList, vector<vector<int>>& secondList) {
        vector<vector<int>> ans;
        int m = firstList.size(), n = secondList.size();
        for (int i = 0, j = 0; i < m && j < n;) {
            int l = max(firstList[i][0], secondList[j][0]);
            int r = min(firstList[i][1], secondList[j][1]);
            if (l <= r) ans.push_back({l, r});
            if (firstList[i][1] < secondList[j][1])
                ++i;
            else
                ++j;
        }
        return ans;
    }
};
}

// 解法 2 · Line Sweep
// Line sweep treats intervals as events on a number line. At each interval's start, we increment an "active" counter; at each interval's end plus one, we decrement it. When the active count equals `2`, it means both an interval from the first list and one from the second list are covering that point simultaneously. By processing all events in sorted order, we can identify exactly where overlaps occur without directly comparin…
// 时间: O((m + n) log (m + n)) 空间: O(m + n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/interval-list-intersections.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> intervalIntersection(vector<vector<int>>& firstList, vector<vector<int>>& secondList) {
        map<int, int> mp;
        for (auto& f : firstList) {
            // 1. mp 以 f[0] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            mp[f[0]] += 1;
            mp[f[1] + 1] -= 1;
        }
        for (auto& s : secondList) {
            // 2. mp 以 s[0] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            mp[s[0]] += 1;
            mp[s[1] + 1] -= 1;
        }

        vector<vector<int>> res;
        int active = 0, prev = 0;
        bool started = false;
        for (auto& [x, v] : mp) {
            if (active == 2) {
                res.push_back({prev, x - 1});
            }
            active += v;
            prev = x;
        }
        return res;
    }
};
}

// 解法 3 · 枚举所有候选
// The simplest way to find intersections is to check every interval in the first list against every interval in the second list. Two intervals overlap when one starts before the other ends and vice versa. If they do overlap, the intersection spans from the later start point to the earlier end point. This approach is straightforward but involves redundant comparisons since we ignore the fact that both lists are already sorted.
// 时间: O(m * n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/interval-list-intersections.md
namespace method3 {
class Solution {
public:
    vector<vector<int>> intervalIntersection(vector<vector<int>>& firstList, vector<vector<int>>& secondList) {
        vector<vector<int>> res;
        for (int i = 0; i < firstList.size(); i++) {
            int startA = firstList[i][0], endA = firstList[i][1];
            for (int j = 0; j < secondList.size(); j++) {
                int startB = secondList[j][0], endB = secondList[j][1];
                if ((startA <= startB && startB <= endA) || (startB <= startA && startA <= endB)) {
                    res.push_back({max(startA, startB), min(endA, endB)});
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
