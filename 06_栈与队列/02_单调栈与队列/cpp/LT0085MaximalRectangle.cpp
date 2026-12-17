// LeetCode 85 · 最大矩形 / Maximal Rectangle · Hard
// 配套笔记  ../LT_0085_栈与队列_最大矩形.md
// 把每一行累积高度转成柱状图问题。
// 手算样例 1（参数列表 → 参考结果）  [[["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]] → 6
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #369
// https://leetcode.cn/problems/maximal-rectangle/
// 单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0085.Maximal%20Rectangle/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 若枚举矩形的左上、右下两个角点，再检查内部是否全为 $1$，时间复杂度为 $O(m^2 n^2)$。 $m, n ≤ 200$，无法通过。 同一片区域会被反复检查。注意到：固定底边所在行 $i$ 后，第 $j$ 列向上连续 $1$ 的个数，恰好是一根柱子的高度。因此每一行都可以化成一道「柱状图中最大的矩形」，而后者已由第 84 题用单调栈在线性时间内解决。 为此我们逐行维护 $heights[j]$：当前格为 $1$ 则高度加一，为 $0$ 则清零，再对当前直方图求最大矩形。总时间 $O(mn)$。 我们把每一行视为柱状图的底部，对每一行求柱状图的最大面积即可。 具体地，我们维护一个与矩阵列数相同的数组 $heights$，其中 $heights[j]$ 表示以当前行为底部、以第 $j$ 列为高度的柱子的高度。对于每一行，我们遍历每一列： - 如果当前元素为 '1'，则将 $heights[j]$ 加 $1$。
// 时间复杂度 O(mn)。其中 m 表示 matrix 的行数， n 表示 matrix 的列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0085.Maximal%20Rectangle/README.md
namespace method1 {
class Solution {
public:
    int maximalRectangle(vector<vector<char>>& matrix) {
        int n = matrix[0].size();
        vector<int> heights(n);
        int ans = 0;
        for (auto& row : matrix) {
            for (int j = 0; j < n; ++j) {
                if (row[j] == '1')
                    ++heights[j];
                else
                    heights[j] = 0;
            }
            // 1. ans 是滚动维护的历史最大值。新候选 largestRectangleArea(heights) 不能改进时保留原值。
            ans = max(ans, largestRectangleArea(heights));
        }
        return ans;
    }

    int largestRectangleArea(vector<int>& heights) {
        int res = 0, n = heights.size();
        // 2. 栈内保留尚有可能参与后续比较的项。观察压入的是下标还是数值，二者能恢复的信息不同。
        stack<int> stk;
        vector<int> left(n, -1);
        vector<int> right(n, n);
        for (int i = 0; i < n; ++i) {
            // 3. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stk.empty() && heights[stk.top()] >= heights[i]) {
                right[stk.top()] = i;
                stk.pop();
            }
            if (!stk.empty()) left[i] = stk.top();
            stk.push(i);
        }
        for (int i = 0; i < n; ++i)
            res = max(res, heights[i] * (right[i] - left[i] - 1));
        return res;
    }
};
}

using Solution = method1::Solution;
