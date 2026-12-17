// LeetCode 1672 · 最富有客户的资产总量 / Richest Customer Wealth · Easy
// 配套笔记  ../LT_1672_矩阵与模拟_最富有客户的资产总量.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[3,2,1]]] → 6
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #531
// https://leetcode.cn/problems/richest-customer-wealth/
// 求和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1672.Richest%20Customer%20Wealth/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 求和
// 财富是一行之和，矩阵不超过 $50× 50$，对每行求和再取最大。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1672.Richest%20Customer%20Wealth/README.md
namespace method1 {
class Solution {
public:
    int maximumWealth(vector<vector<int>>& accounts) {
        int ans = 0;
        for (auto& v : accounts) {
            // ans 是滚动维护的历史最大值。新候选 accumulate(v.begin(), v.end(), 0) 不能改进时保留原值。
            ans = max(ans, accumulate(v.begin(), v.end(), 0));
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
