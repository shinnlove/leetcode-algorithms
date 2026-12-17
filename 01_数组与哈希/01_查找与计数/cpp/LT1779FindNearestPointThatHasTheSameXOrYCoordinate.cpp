// LeetCode 1779 · 找到最近的有相同 X 或 Y 坐标的点 / Find Nearest Point That Has the Same X or Y Coordinate · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1395
// https://leetcode.cn/problems/find-nearest-point-that-has-the-same-x-or-y-coordinate/
// 直接遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1779.Find%20Nearest%20Point%20That%20Has%20the%20Same%20X%20or%20Y%20Coordinate/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接遍历
// 有效点与给定点共享横坐标或纵坐标，要曼哈顿距离最小者的最小下标。 $n≤ 10^4$，扫一遍即可。 对每个有效点算 $|a-x|+|b-y|$，维护最小距离及其下标。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为 points 数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1779.Find%20Nearest%20Point%20That%20Has%20the%20Same%20X%20or%20Y%20Coordinate/README.md
namespace method1 {
class Solution {
public:
    int nearestValidPoint(int x, int y, vector<vector<int>>& points) {
        int ans = -1, mi = 1e6;
        for (int i = 0; i < points.size(); ++i) {
            int a = points[i][0], b = points[i][1];
            if (a == x || b == y) {
                int d = abs(a - x) + abs(b - y);
                if (d < mi) {
                    mi = d;
                    ans = i;
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
