// LeetCode 812 · 最大三角形面积 / Largest Triangle Area · Easy
// 配套笔记  ../LT_0812_数学与数论_最大三角形面积.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,0],[0,1],[1,0],[0,2],[2,0]]] → 2.0
// 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
// 20_数学与数论 / 02_几何 · 全局 #1174
// https://leetcode.cn/problems/largest-triangle-area/
// 枚举三点面积公式
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0812.Largest%20Triangle%20Area/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举三点面积公式
// 最大三角形面积由三点叉积的一半给出。点数至多 $50$，三重枚举约 $10^5$ 次可接受。 对每组三点用向量叉积取绝对值的一半，维护全局最大值。共线三点面积为 $0$，不会干扰答案。
// 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 是点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0812.Largest%20Triangle%20Area/README.md
namespace method1 {
class Solution {
public:
    double largestTriangleArea(vector<vector<int>>& points) {
        double ans = 0;
        for (auto& p1 : points) {
            int x1 = p1[0], y1 = p1[1];
            for (auto& p2 : points) {
                int x2 = p2[0], y2 = p2[1];
                for (auto& p3 : points) {
                    int x3 = p3[0], y3 = p3[1];
                    int u1 = x2 - x1, v1 = y2 - y1;
                    int u2 = x3 - x1, v2 = y3 - y1;
                    double t = abs(u1 * v2 - u2 * v1) / 2.0;
                    // ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                    ans = max(ans, t);
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
