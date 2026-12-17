// LeetCode 2965 · 找出缺失和重复的数字 / Find Missing and Repeated Values · Easy
// 配套笔记  ../LT_2965_数组与哈希_找出缺失和重复的数字.md
// 矩阵展平后仍是重复与缺失计数。
// 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,2]]] → [2,4]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #379
// https://leetcode.cn/problems/find-missing-and-repeated-values/
// 计数、哈希表、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2965.Find%20Missing%20and%20Repeated%20Values/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-missing-and-repeated-values.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// $n × n$ 矩阵应含 $1 \ldots n^2$ 各一次，却有一个重复、一个缺失。 $n ≤ 50$，开 $n^2+1$ 的计数数组扫两遍即可。 出现 $2$ 次者为重复， $0$ 次者为缺失。无需数学公式。 我们创建一个长度为 $n^2 + 1$ 的数组 $cnt$，统计矩阵中每个数字出现的次数。 接下来遍历 $i \in [1, n^2]$，如果 $cnt[i] = 2$，则 $i$ 是重复的数字，我们将答案的第一个元素设为 $i$；如果 $cnt[i] = 0$，则 $i$ 是缺失的数字，我们将答案的第二个元素设为 $i$。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是矩阵的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2965.Find%20Missing%20and%20Repeated%20Values/README.md
namespace method1 {
class Solution {
public:
    vector<int> findMissingAndRepeatedValues(vector<vector<int>>& grid) {
        int n = grid.size();
        vector<int> cnt(n * n + 1);
        vector<int> ans(2);
        for (auto& row : grid) {
            for (int x : row) {
                if (++cnt[x] == 2) {
                    ans[0] = x;
                }
            }
        }
        for (int x = 1;; ++x) {
            if (cnt[x] == 0) {
                ans[1] = x;
                return ans;
            }
        }
    }
};
}

// 解法 2 · 哈希表
// Instead of rescanning the grid for every number, we can count all occurrences in a single pass using a hash map. First, we iterate through the grid once and record how many times each value appears. Then, we check each number from `1` to `n*n` in the map: a frequency of `2` indicates the repeated number, and a frequency of `0` indicates the missing number.
// 时间: O(n ^ 2) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-missing-and-repeated-values.md
namespace method2 {
class Solution {
public:
    vector<int> findMissingAndRepeatedValues(vector<vector<int>>& grid) {
        int N = grid.size();
        unordered_map<int, int> count;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                // count 以 grid[i][j] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                count[grid[i][j]]++;
            }
        }

        int doubleVal = 0, missing = 0;

        for (int num = 1; num <= N * N; num++) {
            int freq = count[num];
            if (freq == 0) missing = num;
            if (freq == 2) doubleVal = num;
        }

        return {doubleVal, missing};
    }
};
}

// 解法 3 · 哈希集合
// A hash set can detect duplicates efficiently. As we scan the grid, we add each number to a set. If we try to add a number that already exists in the set, we have found the repeated value. After processing the grid, we iterate from `1` to `n*n` and check which number is not in the set; that is the missing value.
// 时间: O(n ^ 2) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-missing-and-repeated-values.md
namespace method3 {
class Solution {
public:
    vector<int> findMissingAndRepeatedValues(vector<vector<int>>& grid) {
        int N = grid.size();
        unordered_set<int> seen;
        int doubleVal = 0, missing = 0;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (seen.count(grid[i][j])) {
                    doubleVal = grid[i][j];
                }
                seen.insert(grid[i][j]);
            }
        }

        for (int num = 1; num <= N * N; num++) {
            if (!seen.count(num)) {
                missing = num;
                break;
            }
        }

        return {doubleVal, missing};
    }
};
}

using Solution = method1::Solution;
