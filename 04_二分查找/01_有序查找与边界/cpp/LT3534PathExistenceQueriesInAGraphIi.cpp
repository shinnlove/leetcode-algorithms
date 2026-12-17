// LeetCode 3534 · 针对图的路径存在性查询 II / Path Existence Queries in a Graph II · Hard
// 配套笔记  ../LT_3534_二分查找_针对图的路径存在性查询_II.md
// 手算样例 1（参数列表 → 参考结果）  [5,[1,8,3,4,2],3,[[0,3],[2,4]]] → [1,1]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1111
// https://leetcode.cn/problems/path-existence-queries-in-a-graph-ii/
// 排序 + 二分倍增
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3534.Path%20Existence%20Queries%20in%20a%20Graph%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分倍增
// 上一题只问是否连通；此处还要最短路长度，且询问次数大。按值排序后，从较小值出发每步可跳到差值不超过 $maxDiff$ 的最远点，该贪心给出最短路。 双指针求出每点的一步最远跳，再倍增 $f[i][k]$。查询时先对齐较小值，用倍增累加跳跃次数，无法越过终点则返回 $-1$。
// 时间复杂度 O(n log n + (n + q) log n)，空间复杂度 O(n log n)。其中 n 为节点数， q 为查询次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3534.Path%20Existence%20Queries%20in%20a%20Graph%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> pathExistenceQueries(int n, vector<int>& nums, int maxDiff, vector<vector<int>>& queries) {
        vector<pair<int, int>> pairs;
        for (int i = 0; i < n; i++) {
            pairs.emplace_back(nums[i], i);
        }
        // 先使 pairs 有序，后面的二分才能根据中点判断整侧元素。
        sort(pairs.begin(), pairs.end());

        int m = 20;
        vector<vector<int>> f(n, vector<int>(m));
        int r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            while (pairs[r].first - pairs[l].first > maxDiff) {
                r--;
            }
            int i = pairs[l].second, j = pairs[r].second;
            f[i][0] = j;
            for (int k = 1; k < m; k++) {
                f[i][k] = f[f[i][k - 1]][k - 1];
            }
        }

        vector<int> ans;
        for (auto& q : queries) {
            int i = q[0], j = q[1];
            if (nums[i] > nums[j]) {
                swap(i, j);
            }
            if (i == j) {
                ans.push_back(0);
                continue;
            }
            if (nums[i] == nums[j]) {
                ans.push_back(1);
                continue;
            }
            int d = 0;
            for (int k = m - 1; k >= 0; k--) {
                if (nums[f[i][k]] < nums[j]) {
                    d |= 1 << k;
                    i = f[i][k];
                }
            }
            if (nums[f[i][0]] < nums[j]) {
                ans.push_back(-1);
            } else {
                ans.push_back(d + 1);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序、位运算
// 时间 O(qlog n)，空间 O(nlog n + q)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3534.%20Path%20Existence%20Queries%20in%20a%20Graph%20II
namespace method2 {
class Solution {
 public:
  vector<int> pathExistenceQueries(int n, vector<int>& nums, int maxDiff,
                                   vector<vector<int>>& queries) {
    vector<int> ans;
    vector<int> sortedNums;
    vector<int> indexMap(n);
    vector<pair<int, int>> sortedNumAndIndexes;

    for (int i = 0; i < n; ++i)
      sortedNumAndIndexes.emplace_back(nums[i], i);

    // 先使 sortedNumAndIndexes 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(sortedNumAndIndexes);

    for (int i = 0; i < n; ++i) {
      const auto& [num, sortedIndex] = sortedNumAndIndexes[i];
      sortedNums.push_back(num);
      indexMap[sortedIndex] = i;
    }

    const int maxLevel = std::bit_width(static_cast<unsigned>(n)) + 1;
    // jump[i][j] := the index of the j-th ancestor of i
    vector<vector<int>> jump(n, vector<int>(maxLevel));

    int right = 0;
    for (int i = 0; i < n; ++i) {
      while (right + 1 < n && sortedNums[right + 1] - sortedNums[i] <= maxDiff)
        ++right;
      jump[i][0] = right;
    }

    for (int level = 1; level < maxLevel; ++level)
      for (int i = 0; i < n; ++i) {
        const int prevJump = jump[i][level - 1];
        jump[i][level] = jump[prevJump][level - 1];
      }

    for (const vector<int>& query : queries) {
      const int u = query[0];
      const int v = query[1];
      const int uIndex = indexMap[u];
      const int vIndex = indexMap[v];
      const int start = min(uIndex, vIndex);
      const int end = max(uIndex, vIndex);
      const int res = minJumps(jump, start, end, maxLevel - 1);
      ans.push_back(res == INT_MAX ? -1 : res);
    }

    return ans;
  }

 private:
  // Returns the minimum number of jumps from `start` to `end` using binary
  // lifting.
  int minJumps(const vector<vector<int>>& jump, int start, int end, int level) {
    if (start == end)
      return 0;
    if (jump[start][0] >= end)
      return 1;
    if (jump[start][level] < end)
      return INT_MAX;
    int j = level;
    for (; j >= 0; --j)
      if (jump[start][j] < end)
        break;
    return (1 << j) + minJumps(jump, jump[start][j], end, j);
  }
};
}

// 解法 3 · 前缀和, 贪心, binary lifting
// 时间 O((n + q) * logn)，空间 O(nlogn)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/path-existence-queries-in-a-graph-ii.cpp
namespace method3 {
// Time:  O((n + q) * logn)
// Space: O(nlogn)

// prefix sum, greedy, binary lifting
class Solution {
public:
    vector<int> pathExistenceQueries(int n, vector<int>& nums, int maxDiff, vector<vector<int>>& queries) {
        const auto& bit_length = [](int x) {
            return (x ? std::__lg(x) : -1) + 1;
        };

        const auto& ceil_log2_x = [&](int x) {
            return bit_length(x - 1);
        };

        vector<int> sorted_i(n);
        iota(begin(sorted_i), end(sorted_i), 0);
        sort(begin(sorted_i), end(sorted_i), [&](int i, int j) {
            return nums[i] < nums[j];
        });
        vector<int> i_to_idx(n);
        for (int idx = 0; idx < n; ++idx) {
            i_to_idx[sorted_i[idx]] = idx;
        }
        vector<int> prefix(n);
        for (int i = 0; i < n - 1; ++i) {
            prefix[i + 1] = prefix[i] + (nums[sorted_i[i + 1]] - nums[sorted_i[i]] <= maxDiff ? 0 : 1);
        }
        vector<vector<int>> P(ceil_log2_x(n - 1) + 1, vector<int>(n, n - 1));
        for (int right = 0, left = 0; right < n; ++right) {
            for (; nums[sorted_i[right]] - nums[sorted_i[left]] > maxDiff; ++left) {
                P[0][left] = right - 1;
            }
        }
        for (int i = 0; i + 1 < size(P); ++i) {
            for (int j = 0; j < n; ++j) {
                P[i + 1][j] = P[i][P[i][j]];
            }
        }
        vector<int> result(size(queries), -1);
        for (int idx = 0; idx < size(queries); ++idx) {
            int i = queries[idx][0], j = queries[idx][1];
            if (i == j) {
                result[idx] = 0;
                continue;
            }
            if (prefix[i_to_idx[i]] != prefix[i_to_idx[j]]) {
                continue;
            }
            if (i_to_idx[i] > i_to_idx[j]) {
                swap(i, j);
            }
            int curr = i_to_idx[i], l = 0;
            for (int k = size(P) - 1; k >= 0; --k) {
                if (P[k][curr] < i_to_idx[j]) {
                    curr = P[k][curr];
                    l += 1 << k;
                }
            }
            result[idx] = l + 1;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
