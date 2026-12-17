// LeetCode 3025 · 人员站位的方案数 I / Find the Number of Ways to Place People I · Medium
// 配套笔记  ../LT_3025_排序与分治_人员站位的方案数_I.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[3,3]]] → 0
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #835
// https://leetcode.cn/problems/find-the-number-of-ways-to-place-people-i/
// 排序 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3025.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 枚举
// $n ≤ 50$，枚举左上角与右下角后检查矩形内是否有其它点，最坏 $O(n^3)$ 可过，但重复检查较多。 将点按 $x$ 升序、 $x$ 相同时按 $y$ 降序排列后，从左到右扫描时候选右下角的 $y$ 必须严格递增，否则会落入已形成的矩形内部。 为此对每个左上角维护已选用的最大 $y_2$，仅当 $maxY < y_2 ≤ y_1$ 时计一对并更新 $maxY$。 我们不妨考虑枚举矩形左上角的点 $(x_1, y_1)$，那么根据题目，右下角的点 $(x_2, y_2)$ 随着 $x$ 的增大，纵坐标 $y$ 也会要严格增大，才符合题意。 因此，我们对所有点按照 $x$ 坐标升序排序，如果 $x$ 坐标相同，按照 $y$ 坐标降序排序。 然后我们枚举左上角的点 $(x_1, y_1)$，并且维护一个最大的 $y_2$，记为 $maxY$，表示所有右下角的点的纵坐标的最大值。
// 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 是点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3025.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20I/README.md
namespace method1 {
class Solution {
public:
    int numberOfPairs(vector<vector<int>>& points) {
        sort(points.begin(), points.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] < b[0] || (a[0] == b[0] && b[1] < a[1]);
        });
        int n = points.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int y1 = points[i][1];
            // 给 maxY 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int maxY = INT_MIN;
            for (int j = i + 1; j < n; ++j) {
                int y2 = points[j][1];
                if (maxY < y2 && y2 <= y1) {
                    maxY = y2;
                    ++ans;
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
