// LeetCode 2352 · 相等行列对 / Equal Row and Column Pairs · Medium
// 配套笔记  ../LT_2352_数组与哈希_相等行列对.md
// 把整行作为键与列匹配。
// 手算样例 1（参数列表 → 参考结果）  [[[3,2,1],[1,7,6],[2,7,7]]] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #478
// https://leetcode.cn/problems/equal-row-and-column-pairs/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2352.Equal%20Row%20and%20Column%20Pairs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 统计与某行完全相同的列的对数。 $n ≤ 200$，三重循环比较一行与一列的 $n$ 个位置可以接受。 枚举行 $i$、列 $j$，用 $all$ 判断 $grid[i][k]=grid[k][j]$。无需先哈希整行，实现与题意一致。 我们直接将矩阵 $grid$ 的每一行和每一列进行比较，如果相等，那么就是一对相等行列对，答案加一。
// 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 为矩阵 grid 的行数或列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2352.Equal%20Row%20and%20Column%20Pairs/README.md
namespace method1 {
class Solution {
public:
    int equalPairs(vector<vector<int>>& grid) {
        int n = grid.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                int ok = 1;
                for (int k = 0; k < n; ++k) {
                    if (grid[i][k] != grid[k][j]) {
                        ok = 0;
                        break;
                    }
                }
                // 本轮对 ans 的贡献是 ok。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += ok;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希表
// 时间 O(n^2)，空间 O(n^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/equal-row-and-column-pairs.cpp
namespace method2 {
// Time:  O(n^2)
// Space: O(n^2)

// hash table
class Solution {
public:
    int equalPairs(vector<vector<int>>& grid) {
        unordered_map<vector<int>, int, VectorHash<int>> cnt1;
        for (const auto& row : grid) {
            // 1. cnt1 以 row 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt1[row];
        }
        unordered_map<vector<int>, int, VectorHash<int>> cnt2;
        for (int j = 0; j < size(grid[0]); ++j) {
            vector<int> col(size(grid));
            for (int i = 0; i < size(grid); ++i) {
                col[i] = grid[i][j];
            }
            // 2. cnt2 以 col 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt2[col];
        }
        int result = 0;
        for (const auto& [k, _] : cnt1) {
            if (!cnt2.count(k)) {
                continue;
            }
            result += cnt1[k] * cnt2[k];
        }
        return result;
    }

private:
    template<typename T>
    struct VectorHash {
        size_t operator()(const std::vector<T>& v) const {
            size_t seed = 0;
            for (const auto& i : v) {
                seed ^= std::hash<T>{}(i)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            }
            return seed;
        }
    };
};
}

using Solution = method1::Solution;
