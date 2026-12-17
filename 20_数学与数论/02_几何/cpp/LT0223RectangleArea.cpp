// LeetCode 223 · 矩形面积 / Rectangle Area · Medium
// 配套笔记  ../LT_0223_数学与数论_矩形面积.md
// 两个矩形面积之和减交集，边界不交时交集为零。
// 手算样例 1（参数列表 → 参考结果）  [-3,0,3,4,0,-1,9,2] → 45
// 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
// 20_数学与数论 / 02_几何 · 全局 #502
// https://leetcode.cn/problems/rectangle-area/
// 计算重叠面积
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0223.Rectangle%20Area/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计算重叠面积
// 两矩形并面积等于各自面积之和减去重叠。重叠宽度为右边界较小者减去左边界较大者，高度同理；若为负则不相交。 为此先算两面积，再用 $max(width,0)×max(height,0)$ 扣掉重叠。 我们先计算出两个矩形各自的面积，记为 $a$ 和 $b$，然后计算重叠的宽度 $width$ 和高度 $height$，那么重叠的面积为 $max(width, 0) × max(height, 0)$，最后将 $a$, $b$ 和重叠面积相减即可。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0223.Rectangle%20Area/README.md
namespace method1 {
class Solution {
public:
    int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        int a = (ax2 - ax1) * (ay2 - ay1);
        int b = (bx2 - bx1) * (by2 - by1);
        int width = min(ax2, bx2) - max(ax1, bx1);
        int height = min(ay2, by2) - max(ay1, by1);
        return a + b - max(height, 0) * max(width, 0);
    }
};
}

using Solution = method1::Solution;
