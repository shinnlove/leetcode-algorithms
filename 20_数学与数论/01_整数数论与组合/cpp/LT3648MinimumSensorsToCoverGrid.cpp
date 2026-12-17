// LeetCode 3648 · 覆盖网格的最少传感器数目 / Minimum Sensors to Cover Grid · Medium
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1318
// https://leetcode.cn/problems/minimum-sensors-to-cover-grid/
// 分块覆盖与向上取整
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sensors-to-cover-grid.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分块覆盖与向上取整
// 每个传感器最多覆盖边长 2k+1 的方块。两轴分别取上整，相距一个完整边长的采样点给出相同的下界。
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sensors-to-cover-grid.cpp
namespace method1 {
// Time:  O(1)
// Space: O(1)

// math
class Solution {
public:
    int minSensors(int n, int m, int k) {
        const auto& ceil_divide = [](int a, int b) {
            return (a + b - 1) / b;
        };

        return static_cast<int64_t>(ceil_divide(n, 2 * k + 1)) * ceil_divide(m, 2 * k + 1);
    }
};
}

using Solution = method1::Solution;
