// LeetCode 378 · 有序矩阵中第 K 小的元素 / Kth Smallest Element in a Sorted Matrix · Medium
// 04_二分查找 / 01_有序查找与边界 · 全局 #302
// https://leetcode.cn/problems/kth-smallest-element-in-a-sorted-matrix/
// 题解实现、堆、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0378.Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按值二分并统计矩阵秩
// 每行每列递增，求第 $k$ 小。展开排序为 $O(n^2 log n)$。第 $k$ 小必在 $[matrix[0][0], matrix[n-1][n-1]]$，可对值二分。 `check(mid)` 从左下（或右上）统计 $≤ mid$ 的个数，利用单调性 $O(n)$。个数 $≥ k$ 则收缩右界。答案为最小可行 $mid$。
// 若矩阵边长为 n，值域跨度为 R，阶梯计数一次 O(n)，总时间 O(n log(R+1))，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0378.Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix/README.md
namespace method1 {
class Solution {
public:
    int kthSmallest(vector<vector<int>>& matrix, int k) {
        int n = matrix.size();
        int left = matrix[0][0], right = matrix[n - 1][n - 1];
        while (left < right) {
            int mid = left + right >> 1;
            if (check(matrix, mid, k, n)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

private:
    bool check(vector<vector<int>>& matrix, int mid, int k, int n) {
        int count = 0;
        int i = n - 1, j = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] <= mid) {
                count += (i + 1);
                ++j;
            } else {
                --i;
            }
        }
        return count >= k;
    }
};
}

// 解法 2 · 堆
// 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
// 时间 O(x + klog x), 其中 x = min(n, k)，空间 O(x), 其中 x = min(n, k)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
namespace method2 {
class Solution {
 public:
  int kthSmallest(vector<vector<int>>& matrix, int k) {
    int l = matrix[0][0];
    int r = matrix.back().back();

    while (l < r) {
      const int m = l + (r - l) / 2;
      if (numsNoGreaterThan(matrix, m) >= k)
        r = m;
      else
        l = m + 1;
    }

    return l;
  }

 private:
  int numsNoGreaterThan(const vector<vector<int>>& matrix, int m) {
    int count = 0;
    int j = matrix[0].size() - 1;
    // For each row, find the first index j s.t. row[j] <= m s.t. the number of
    // numbers <= m for this row will be j + 1.
    for (const vector<int>& row : matrix) {
      while (j >= 0 && row[j] > m)
        --j;
      count += j + 1;
    }
    return count;
  }
};
}

// 解法 3 · 二分查找
// 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
// 时间 O(nlog(max - min))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
namespace method3 {
struct T {
  int i;
  int j;
  int num;  // matrix[i][j]
};

class Solution {
 public:
  int kthSmallest(vector<vector<int>>& matrix, int k) {
    auto compare = [&](const T& a, const T& b) { return a.num > b.num; };
    priority_queue<T, vector<T>, decltype(compare)> minHeap(compare);

    for (int i = 0; i < k && i < matrix.size(); ++i)
      minHeap.emplace(i, 0, matrix[i][0]);

    while (k-- > 1) {
      // 取出当前优先级最高的候选，后续更新可能产生新的候选。
      const auto [i, j, _] = minHeap.top();
      minHeap.pop();
      if (j + 1 < matrix[0].size())
        minHeap.emplace(i, j + 1, matrix[i][j + 1]);
    }

    return minHeap.top().num;
  }
};
}

using Solution = method1::Solution;
