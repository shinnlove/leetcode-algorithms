// LeetCode 807 · 保持城市天际线 / Max Increase to Keep City Skyline · Medium
// 配套笔记  ../LT_0807_贪心_保持城市天际线.md
// 手算样例 1（参数列表 → 参考结果）  [[[3,0,8,4],[2,4,5,7],[9,2,6,3],[0,3,1,0]]] → 35
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1811
// https://leetcode.cn/problems/max-increase-to-keep-city-skyline/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0807.Max%20Increase%20to%20Keep%20City%20Skyline/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 天际线由每行、每列的最大值决定，升高某格不能超过其所在行、列的天际线。 $n≤ 50$，先扫出各行列最大值再逐格计算即可。 格子 $(i,j)$ 最多升到 $min(rowMax[i],colMax[j])$，与原高度之差即为该格贡献。对所有格子求和得到总增高。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为矩阵 grid 的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0807.Max%20Increase%20to%20Keep%20City%20Skyline/README.md
namespace method1 {
class Solution {
public:
    int maxIncreaseKeepingSkyline(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        vector<int> rowMax(m);
        vector<int> colMax(n);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                rowMax[i] = max(rowMax[i], grid[i][j]);
                colMax[j] = max(colMax[j], grid[i][j]);
            }
        }
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans += min(rowMax[i], colMax[j]) - grid[i][j];
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
