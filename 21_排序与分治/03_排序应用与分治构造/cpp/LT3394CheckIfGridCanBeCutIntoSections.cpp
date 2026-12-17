// LeetCode 3394 · 判断网格图能否被切割成块 / Check if Grid can be Cut into Sections · Medium
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1348
// https://leetcode.cn/problems/check-if-grid-can-be-cut-into-sections/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3394.Check%20if%20Grid%20can%20be%20Cut%20into%20Sections/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序与位运算
// 矩形互不重叠，问能否用两条平行于轴的直线把它们切成三块非空。 $n$ 可达 $10^9$，只能看投影。 把每个矩形的左右（或上下）端点做成扫描线：起点 $+1$、终点 $-1$，相同坐标时终点优先，以便贴边处断开。 覆盖数回到 $0$ 就形成一条完整缝。横竖任一方向的缝不少于 $3$（两刀形成三块）即合法。
// 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3394.Check%20if%20Grid%20can%20be%20Cut%20into%20Sections/README.md
namespace method1 {
class Solution {
#define pii pair<int, int>

    bool countLineIntersections(vector<pii>& coordinates) {
        int lines = 0;
        int overlap = 0;
        for (int i = 0; i < coordinates.size(); ++i) {
            if (coordinates[i].second == 0)
                overlap--;
            else
                overlap++;
            if (overlap == 0)
                lines++;
        }
        return lines >= 3;
    }

public:
    bool checkValidCuts(int n, vector<vector<int>>& rectangles) {
        vector<pii> y_cordinates, x_cordinates;
        for (auto& rectangle : rectangles) {
            y_cordinates.push_back(make_pair(rectangle[1], 1));
            y_cordinates.push_back(make_pair(rectangle[3], 0));
            x_cordinates.push_back(make_pair(rectangle[0], 1));
            x_cordinates.push_back(make_pair(rectangle[2], 0));
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(y_cordinates.begin(), y_cordinates.end());
        sort(x_cordinates.begin(), x_cordinates.end());

        // Line-Sweep on x and y cordinates
        return (countLineIntersections(y_cordinates) or countLineIntersections(x_cordinates));
    }
};
}

// 解法 2 · 排序, merge intervals
// 与首解相比，省去字符排序键、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-grid-can-be-cut-into-sections.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(1)

// sort, merge intervals
class Solution {
public:
    bool checkValidCuts(int n, vector<vector<int>>& rectangles) {
        const auto& check = [&](int idx) {
            int cnt = 0;
            int curr = rectangles[0][idx + 2];
            for (const auto& x : rectangles) {
                cnt += curr <= x[idx] ? 1 : 0;
                curr = max(curr, x[idx + 2]);
            }
            return cnt >= 2;
        };

        for (int idx = 0; idx < 2; ++idx) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            sort(begin(rectangles), end(rectangles), [&](const auto& a, const auto& b) {
                return a[idx] < b[idx];
            });
            if (check(idx)) {
                return true;
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
