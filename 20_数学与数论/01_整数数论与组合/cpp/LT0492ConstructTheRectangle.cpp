// LeetCode 492 · 构造矩形 / Construct the Rectangle · Easy
// 配套笔记  ../LT_0492_数学与数论_构造矩形.md
// 手算样例 1（参数列表 → 参考结果）  [4] → [2,2]
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1520
// https://leetcode.cn/problems/construct-the-rectangle/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0492.Construct%20the%20Rectangle/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 面积固定，要求 $L≥ W$ 且 $L-W$ 最小，即尽量接近正方形。从 $1$ 扫到 $area$ 找因子偏慢。 从 $W=⌊\sqrt{area}⌋$ 向下找能整除的 $W$，则 $L=area/W$ 自动不小于 $W$，差值最小。 从平方根向下保证第一组因子就是最接近的一对。
// 从整数平方根向下找因数，最坏 O(√n)，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0492.Construct%20the%20Rectangle/README.md
namespace method1 {
class Solution {
public:
    vector<int> constructRectangle(int area) {
        int w = sqrt(1.0 * area);
        while (area % w != 0) --w;
        return {area / w, w};
    }
};
}

using Solution = method1::Solution;
