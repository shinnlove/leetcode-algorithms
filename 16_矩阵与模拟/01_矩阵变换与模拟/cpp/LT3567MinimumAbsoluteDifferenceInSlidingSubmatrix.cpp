// LeetCode 3567 · 子矩阵的最小绝对差 / Minimum Absolute Difference in Sliding Submatrix · Medium
// 配套笔记  ../LT_3567_矩阵与模拟_子矩阵的最小绝对差.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,8],[3,-2]],2] → [[2]]
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1817
// https://leetcode.cn/problems/minimum-absolute-difference-in-sliding-submatrix/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3567.Minimum%20Absolute%20Difference%20in%20Sliding%20Submatrix/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 每个 $k × k$ 窗口要不同元素的最小绝对差。窗口内元素个数为 $k^2$，排序后相邻不同值之差的最小值即答案。 枚举左上角，收集、排序、扫相邻即可。全相同则差为 $0$。
// 时间复杂度 O((m - k + 1)(n - k + 1)k^2 log(k))，空间复杂度 O(k^2)。其中 m 和 n 分别是矩阵的行数和列数，而 k 是子矩阵的大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3567.Minimum%20Absolute%20Difference%20in%20Sliding%20Submatrix/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> minAbsDiff(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> ans(m - k + 1, vector<int>(n - k + 1, 0));
        for (int i = 0; i <= m - k; ++i) {
            for (int j = 0; j <= n - k; ++j) {
                vector<int> nums;
                for (int x = i; x < i + k; ++x) {
                    for (int y = j; y < j + k; ++y) {
                        nums.push_back(grid[x][y]);
                    }
                }
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                ranges::sort(nums);
                int d = INT_MAX;
                for (int t = 1; t < nums.size(); ++t) {
                    if (nums[t] != nums[t - 1]) {
                        // 2. d 是滚动维护的历史最小值。新候选 abs(nums[t] - nums[t - 1]) 不能改进时保留原值。
                        d = min(d, abs(nums[t] - nums[t - 1]));
                    }
                }
                ans[i][j] = (d == INT_MAX) ? 0 : d;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 双指针, 滑动窗口, bst
// 时间 O(m * n * k^2)，空间 O(k^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-absolute-difference-in-sliding-submatrix.cpp
namespace method2 {
// Time:  O(m * n * k^2)
// Space: O(k^2)

// two pointers, sliding window, bst
class Solution {
public:
    vector<vector<int>> minAbsDiff(vector<vector<int>>& grid, int k) {
        vector<vector<int>> result(size(grid) - k + 1, vector<int>(size(grid[0]) - k + 1, -1));
        multiset<int> bst;
        for (int di = 0; di < k; ++di) {
            for (int dj = 0; dj < k; ++dj) {
                bst.emplace(grid[0 + di][0 + dj]);
            }
        }
        for (int i = 0; i + (k - 1) < size(grid); ++i) {
            multiset<int> bst2(bst);
            for (int j = 0; j + (k - 1) < size(grid[0]); ++j) {
                int mn = numeric_limits<int>::max();
                int prev = numeric_limits<int>::min();
                for (const auto& x : bst2) {
                    if (prev != numeric_limits<int>::min() && x != prev) {
                        // mn 是滚动维护的历史最小值。新候选 x - prev 不能改进时保留原值。
                        mn = min(mn, x - prev);
                    }
                    prev = x;
                }
                result[i][j] = mn != numeric_limits<int>::max() ? mn : 0;
                if (j + 1 == size(grid[0]) - (k - 1)) {
                    continue;
                }
                for (int di = 0; di < k; ++di) {
                    bst2.erase(bst2.find(grid[i + di][j]));
                    bst2.emplace(grid[i + di][j + k]);
                }
            }
            if (i + 1 == size(grid) - (k-1)) {
                continue;
            }
            for (int dj = 0; dj < k; ++dj) {
                bst.erase(bst.find(grid[i][0 + dj]));
                bst.emplace(grid[i + k][0 + dj]);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
