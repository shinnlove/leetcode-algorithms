// LeetCode 3197 · 包含所有 1 的最小矩形面积 II / Find the Minimum Area to Cover All Ones II · Hard
// 配套笔记  ../LT_3197_矩阵与模拟_包含所有_1_的最小矩形面积_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0,1],[1,1,1]]] → 5
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1730
// https://leetcode.cn/problems/find-the-minimum-area-to-cover-all-ones-ii/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3197.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 三个边平行矩形盖住全部 $1$，矩形不可重叠地分割平面。枚举三个矩形的位置高达坐标四次方以上。 三个矩形对网格的剖分只有六种拓扑：两刀全横、两刀全竖，以及一横一竖的四种「先切再切一半」。 函数 $f$ 计算一块子矩形内 $1$ 的外接面积。枚举分割线，把三块面积相加取最小。网格不大，四重循环可过。
// 时间复杂度 O(m^2n^2)，空间复杂度 O(1)。其中 m 和 n 分别是矩形的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3197.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20II/README.md
namespace method1 {
class Solution {
public:
    int minimumSum(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        int ans = m * n;
        int inf = INT_MAX / 4;
        auto f = [&](int i1, int j1, int i2, int j2) {
            int x1 = inf, y1 = inf;
            int x2 = -inf, y2 = -inf;
            for (int i = i1; i <= i2; i++) {
                for (int j = j1; j <= j2; j++) {
                    if (grid[i][j] == 1) {
                        // 1. x1 是滚动维护的历史最小值。新候选 i 不能改进时保留原值。
                        x1 = min(x1, i);
                        y1 = min(y1, j);
                        // 2. x2 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
                        x2 = max(x2, i);
                        y2 = max(y2, j);
                    }
                }
            }
            return x1 > x2 || y1 > y2 ? inf : (x2 - x1 + 1) * (y2 - y1 + 1);
        };

        for (int i1 = 0; i1 < m - 1; i1++) {
            for (int i2 = i1 + 1; i2 < m - 1; i2++) {
                ans = min(ans, f(0, 0, i1, n - 1) + f(i1 + 1, 0, i2, n - 1) + f(i2 + 1, 0, m - 1, n - 1));
            }
        }

        for (int j1 = 0; j1 < n - 1; j1++) {
            for (int j2 = j1 + 1; j2 < n - 1; j2++) {
                ans = min(ans, f(0, 0, m - 1, j1) + f(0, j1 + 1, m - 1, j2) + f(0, j2 + 1, m - 1, n - 1));
            }
        }

        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                ans = min(ans, f(0, 0, i, j) + f(0, j + 1, i, n - 1) + f(i + 1, 0, m - 1, n - 1));
                ans = min(ans, f(0, 0, i, n - 1) + f(i + 1, 0, m - 1, j) + f(i + 1, j + 1, m - 1, n - 1));
                ans = min(ans, f(0, 0, i, j) + f(i + 1, 0, m - 1, j) + f(0, j + 1, m - 1, n - 1));
                ans = min(ans, f(0, 0, m - 1, j) + f(0, j + 1, i, n - 1) + f(i + 1, j + 1, m - 1, n - 1));
            }
        }

        return ans;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(max(n, m)^2)，空间 O(max(n, m)^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-minimum-area-to-cover-all-ones-ii.cpp
namespace method2 {
// Time:  O(max(n, m)^2)
// Space: O(max(n, m)^2)

// dp
class Solution {
public:
    int minimumSum(vector<vector<int>>& grid) {
        const auto& cmp = [](int x, int y) {
            return x < y ? -1 : (x > y ? 1 : 0);
        };

        const auto& count = [&](int start1, int end1, int start2, int end2) {
            vector<vector<int>> dp(size(grid), vector<int>(size(grid[0])));
            vector<int> up(size(grid[0]), size(grid));
            vector<int> down(size(grid[0]), -1);
            for (int i = start1, d1 = cmp(end1, start1); i != end1; i += d1) {
                int l = size(grid[0]);
                int r = -1;
                int u = size(grid);
                int d = -1;
                for (int j = start2, d2 = cmp(end2, start2); j != end2; j += d2) {
                    if (grid[i][j]) {
                        up[j] = min(up[j], i);
                        down[j] = max(down[j], i);
                    }
                    // 1. u 是滚动维护的历史最小值。新候选 up[j] 不能改进时保留原值。
                    u = min(u, up[j]);
                    d = max(d, down[j]);
                    if (down[j] >= 0) {
                        // 2. l 是滚动维护的历史最小值。新候选 j 不能改进时保留原值。
                        l = min(l, j);
                        r = max(r, j);
                    }
                    dp[i][j] = r >= 0 ? (r - l + 1) * (d - u + 1) : 0;
                }
            }
            return dp;
        };
        
        const auto& count2 = [&](bool is_vertical) {
            const auto& get_n = [&]() {
                return !is_vertical ? size(grid) : size(grid[0]);
            };

            const auto& get_m = [&]() {
                return !is_vertical ? size(grid[0]) : size(grid);
            };

            const auto& get = [&](int i, int j) {
                return !is_vertical ? grid[i][j] : grid[j][i];
            };

            vector<int> left(get_n(), get_m());
            vector<int> right(get_n(), -1);
            for (int i = 0; i < get_n(); ++i) {
                for (int j = 0; j < get_m(); ++j) {
                    if (get(i, j) == 0) {
                        continue;
                    }
                    left[i] = min(left[i], j);
                    right[i] = max(right[i], j);
                }
            }
            vector<vector<int>> dp(get_n(), vector<int>(get_n()));
            for (int i = 0; i < size(dp); ++i) {
                int l = get_m();
                int r = -1;
                int u = get_n();
                int d = -1;
                for (int j = i; j < size(dp[0]); ++j) {
                    if (right[j] != -1) {
                        // 3. l 是滚动维护的历史最小值。新候选 left[j] 不能改进时保留原值。
                        l = min(l, left[j]);
                        r = max(r, right[j]);
                        u = min(u, j);
                        d = max(d, j);
                    }
                    dp[i][j] = r >= 0 ? (r - l + 1) * (d - u + 1) : 0;
                }
            }
            return dp;
        };

        const auto& up_left = count(0, size(grid), 0, size(grid[0]));
        const auto& up_right = count(0, size(grid), size(grid[0]) - 1, -1);
        const auto& down_left = count(size(grid) - 1, -1, 0, size(grid[0]));
        const auto& down_right = count(size(grid) - 1, -1, size(grid[0]) - 1, -1);
        const auto& horizon = count2(false);
        const auto& vertical = count2(true);
        int result = numeric_limits<int>::max();
        for (int i = 0; i + 1 < size(grid); ++i) {
            for (int j = 0; j + 1 < size(grid[0]); ++j) {
                result = min({result,
                    up_left[i][j] + up_right[i][j + 1] + horizon[i + 1][size(grid) - 1],
                    horizon[0][i] + down_left[i + 1][j] + down_right[i + 1][j + 1],
                    up_left[i][j] + down_left[i + 1][j] + vertical[j + 1][size(grid[0]) - 1],
                    vertical[0][j] + up_right[i][j + 1] + down_right[i + 1][j + 1]
                });
            }
        }
        for (int i = 0; i + 2 < size(grid); ++i) {
            for (int j = i + 1; j + 1 < size(grid); ++j) {
                result = min(result, horizon[0][i] + horizon[i + 1][j] + horizon[j + 1][size(grid) - 1]);
            }
        }
        for (int i = 0; i + 2 < size(grid[0]); ++i) {
            for (int j = i + 1; j + 1 < size(grid[0]); ++j) {
                result = min(result, vertical[0][i] + vertical[i + 1][j] + vertical[j + 1][size(grid[0]) - 1]);
            }
        }
        return result;
    }
};
}

// 解法 3 · sparse table
// 时间 O(n * m * log(max(n, m)) + max(n, m)^2)，空间 O(n * m * log(max(n, m)))
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-minimum-area-to-cover-all-ones-ii.cpp
namespace method3 {
class Solution {
public:
    int minimumSum(vector<vector<int>>& grid) {
        vector<SparseTable> st_min_i, st_max_i, st_min_j, st_max_j;
        const auto& minimumArea = [&](int min_i, int max_i, int min_j, int max_j) {
            const int min_r = min(st_min_i[(size(grid) - 1) - min_i].query(min_j, max_j), max_i + 1);
            const int max_r = max(st_max_i[max_i].query(min_j, max_j), min_i - 1);
            const int min_c = min(st_min_j[(size(grid[0]) - 1) - min_j].query(min_i, max_i), max_j + 1);
            const int max_c = max(st_max_j[max_j].query(min_i, max_i), min_j - 1);
            return min_r <= max_i ? (max_r - min_r + 1) * (max_c - min_c + 1) : 0;
        };

        vector<int> curr;
        curr.assign(size(grid[0]), size(grid));
        for (int i = size(grid) - 1; i >= 0; --i) {
            for (int j = 0; j < size(grid[0]); ++j) {
                if (grid[i][j]) {
                    curr[j] = i;
                }
            }
            st_min_i.emplace_back(SparseTable(curr, [&](int i, int j) { return min(i, j); }));
        }
        curr.assign(size(grid[0]), -1);
        for (int i = 0; i < size(grid); ++i) {
            for (int j = 0; j < size(grid[0]); ++j) {
                if (grid[i][j]) {
                    curr[j] = i;
                }
            }
            st_max_i.emplace_back(SparseTable(curr, [&](int i, int j) { return max(i, j); }));
        }
        curr.assign(size(grid), size(grid[0]));
        for (int j = size(grid[0]) - 1; j >= 0; --j) {
            for (int i = 0; i < size(grid); ++i) {
                if (grid[i][j]) {
                    curr[i] = j;
                }
            }
            st_min_j.emplace_back(SparseTable(curr, [&](int i, int j) { return min(i, j); }));
        }
        curr.assign(size(grid), -1);
        for (int j = 0; j < size(grid[0]); ++j) {
            for (int i = 0; i < size(grid); ++i) {
                if (grid[i][j]) {
                    curr[i] = j;
                }
            }
            st_max_j.emplace_back(SparseTable(curr, [&](int i, int j) { return max(i, j); }));
        }
        int result = numeric_limits<int>::max();
        for (int i = 0; i + 1 < size(grid); ++i) {
            int a = minimumArea(i + 1, size(grid) - 1, 0, size(grid[0]) - 1);
            for (int j = 0; j + 1 < size(grid[0]); ++j) {
                const int b = minimumArea(0, i, 0, j);
                const int c = minimumArea(0, i, j + 1, size(grid[0]) - 1);
                // result 是滚动维护的历史最小值。新候选 a + b + c 不能改进时保留原值。
                result = min(result, a + b + c);
            }
        }
        for (int i = 0; i + 1 < size(grid); ++i) {
            int a = minimumArea(0, i, 0, size(grid[0]) - 1);
            for (int j = 0; j + 1 < size(grid[0]); ++j) {
                const int b = minimumArea(i + 1, size(grid) - 1, 0, j);
                const int c = minimumArea(i + 1, size(grid) - 1, j + 1, size(grid[0]) - 1);
                result = min(result, a + b + c);
            }
        }
        for (int j = 0; j + 1 < size(grid[0]); ++j) {
            int a = minimumArea(0, size(grid) - 1, j + 1, size(grid[0]) - 1);
            for (int i = 0; i + 1 < size(grid); ++i) {
                const int b = minimumArea(0, i, 0, j);
                const int c = minimumArea(i + 1, size(grid) - 1, 0, j);
                result = min(result, a + b + c);
            }
        }
        for (int j = 0; j + 1 < size(grid[0]); ++j) {
            int a = minimumArea(0, size(grid) - 1, 0, j);
            for (int i = 0; i + 1 < size(grid); ++i) {
                const int b = minimumArea(0, i, j + 1, size(grid[0]) - 1);
                const int c = minimumArea(i + 1, size(grid) - 1, j + 1, size(grid[0]) - 1);
                result = min(result, a + b + c);
            }
        }
        for (int i = 0; i + 2 < size(grid); ++i) {
            int a = minimumArea(0, i, 0, size(grid[0]) - 1);
            for (int j = i + 1; j + 1 < size(grid); ++j) {
                const int b = minimumArea(i + 1, j, 0, size(grid[0]) - 1);
                const int c = minimumArea(j + 1, size(grid) - 1, 0, size(grid[0]) - 1);
                result = min(result, a + b + c);
            }
        }
        for (int i = 0; i + 2 < size(grid[0]); ++i) {
            int a = minimumArea(0, size(grid) - 1, 0, i);
            for (int j = i + 1; j + 1 < size(grid[0]); ++j) {
                const int b = minimumArea(0, size(grid) - 1, i + 1, j);
                const int c = minimumArea(0, size(grid) - 1, j + 1, size(grid[0]) - 1);
                result = min(result, a + b + c);
            }
        }
        return result;
    }

private:
    // Reference: https://cp-algorithms.com/data_structures/sparse-table.html
    class SparseTable {
    public:
        SparseTable(const vector<int>& arr, function<int (int, int)> fn)
         :  fn(fn) {  // Time: O(nlogn) * O(fn) = O(nlogn), Space: O(nlogn)
            const int n = size(arr);
            const int k = __lg(n);
            st.assign(k + 1, vector<int>(n));
            st[0].assign(cbegin(arr), cend(arr));
            for (int i = 1; i <= k; ++i) {
                for (int j = 0; j + (1 << i) <= n; ++j) {
                    st[i][j] = fn(st[i - 1][j], st[i - 1][j + (1 << (i - 1))]);
                }
            }
         }

        int query(int L, int R) const {
            const int i = __lg(R - L + 1);
            return fn(st[i][L], st[i][R - (1 << i) + 1]);  // Time: O(fn) = O(1)
        }
    
    private:
        vector<vector<int>> st;
        const function<int (int, int)>& fn;
    };
};
}

using Solution = method1::Solution;
