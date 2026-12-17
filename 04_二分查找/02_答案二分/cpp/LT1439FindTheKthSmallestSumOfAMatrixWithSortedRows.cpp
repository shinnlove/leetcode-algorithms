// LeetCode 1439 · 有序矩阵中的第 k 个最小数组和 / Find the Kth Smallest Sum of a Matrix With Sorted Rows · Hard
// 配套笔记  ../LT_1439_二分查找_有序矩阵中的第_k_个最小数组和.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,3,11],[2,4,6]],5] → 7
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1325
// https://leetcode.cn/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/
// 逐行遍历 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1439.Find%20the%20Kth%20Smallest%20Sum%20of%20a%20Matrix%20With%20Sorted%20Rows/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐行遍历 + 排序
// 每行选一个数求和， $n^m$ 种组合而 $k≤ 200$。只需保留前 $k$ 小的部分和。行已有序，与下一行相加时只需用到该行前 $k$ 个元素。 设 $pre$ 为已处理行的前 $k$ 小和，与当前行做笛卡尔加后排序截断前 $k$ 项。处理完所有行后 $pre[k-1]$ 即为答案。
// 时间复杂度 O(mnk log (nk))，空间复杂度 O(nk)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1439.Find%20the%20Kth%20Smallest%20Sum%20of%20a%20Matrix%20With%20Sorted%20Rows/README.md
namespace method1 {
class Solution {
public:
    int kthSmallest(vector<vector<int>>& mat, int k) {
        int pre[k];
        int cur[mat[0].size() * k];
        memset(pre, 0, sizeof pre);
        int size = 1;
        for (auto& row : mat) {
            int i = 0;
            for (int j = 0; j < size; ++j) {
                for (int& v : row) {
                    cur[i++] = pre[j] + v;
                }
            }
            // 先使 cur 有序，后面的二分才能根据中点判断整侧元素。
            sort(cur, cur + i);
            size = min(i, k);
            for (int j = 0; j < size; ++j) {
                pre[j] = cur[j];
            }
        }
        return pre[k - 1];
    }
};
}

// 解法 2 · 堆
// 时间 O(m * klogk)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows.cpp
namespace method2 {
// Time:  O(m * klogk)
// Space: O(k)

class Solution {
public:
    int kthSmallest(vector<vector<int>>& mat, int k) {
        auto result = mat[0];
        for (int r = 1; r < mat.size(); ++r) {
            result = kSmallestPairs(result, mat[r], k);
        }
        return result[k - 1];
    }

private:
    vector<int> kSmallestPairs(const vector<int>& nums1, const vector<int>&  nums2, int k) {
        vector<int> result;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> min_heap;
        for (int c = 0; c < min(int(nums1.size()), k); ++c) {
            min_heap.emplace(nums1[c] + nums2[0], 0);
        }
        while (result.size() != k && !min_heap.empty()) {
            const auto [total, c] = min_heap.top(); min_heap.pop();
            result.emplace_back(total);
            if (c + 1 == nums2.size()) {
                continue;
            }
            min_heap.emplace(total - nums2[c] + nums2[c + 1], c + 1);
        }
        return result;
    }
};
}

// 解法 3 · 堆、二分查找
// 时间 O((k + m) * log(m * MAX_NUM)) ~ O(k * m * log(m * MAX_NUM))，空间 O(m)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows.cpp
namespace method3 {
class Solution {
public:
    int kthSmallest(vector<vector<int>>& mat, int k) {
        int max_num = 0;
        for (const auto& row : mat) {
            max_num = max(max_num, *max_element(cbegin(row), cend(row)));
        }
        int left = mat.size(), right = mat.size() * max_num;
        while (left <= right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            const auto& mid = left + (right - left) / 2;
            const auto& cnt = countArraysHaveSumLessOrEqual(mat, k, 0, mid);
            if (cnt >= k) {
                right = mid - 1;
            } else {
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return left;
    }

private:
    int countArraysHaveSumLessOrEqual(const vector<vector<int>>& mat, int k, int r, int target) {  // Time: O(k + m) ~ O(k * m)
        if (target < 0)  {
            return 0;
        }
        if (r == mat.size()) {
            return 1;
        }
        int result = 0;
        for (int c = 0; c < mat[0].size(); ++c) {
            int cnt = countArraysHaveSumLessOrEqual(mat, k - result, r + 1, target - mat[r][c]);
            if (!cnt) {
                break;
            }
            result += cnt;
            if (result > k) {
                break;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
