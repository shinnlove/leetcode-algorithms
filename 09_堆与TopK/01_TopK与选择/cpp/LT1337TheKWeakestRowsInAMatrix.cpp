// LeetCode 1337 · 矩阵中战斗力最弱的 K 行 / The K Weakest Rows in a Matrix · Easy
// 配套笔记  ../LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md
// 行内二分与稳定排序：每行1在0之前，用二分定位首个0得到军人数。按军人数稳定排序原始行编号，频次相同自动保留较小行号，再取前k个。
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0,0,0],[1,1,1,1,0],[1,0,0,0,0],[1,1,0,0,0],[1,1,1,1,1]],3] → [2,0,3]
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #694
// https://leetcode.cn/problems/the-k-weakest-rows-in-a-matrix/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1337.The%20K%20Weakest%20Rows%20in%20a%20Matrix/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按行强度排序
// 行按军人数量升序、行号升序取前 $k$ 行。每行 $1$ 在左、 $0$ 在右，军人个数等于首次 $0$ 的位置。将行反转后二分 $0$ 的右界，得到军人数量；再按该数量对行号排序，截取前 $k$ 个。
// m 行、每行 n 列。二分定位每行边界并给 m 行排序，时间 O(m log(n+1)+m log(m+1))，辅助 O(m)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1337.The%20K%20Weakest%20Rows%20in%20a%20Matrix/README.md
namespace method1 {
class Solution {
public:
    int search(vector<int>& m) {
        int l = 0;
        int h = m.size() - 1;
        while (l <= h) {
            int mid = l + (h - l) / 2;
            if (m[mid] == 0)
                h = mid - 1;
            else
                l = mid + 1;
        }
        return l;
    }

    vector<int> kWeakestRows(vector<vector<int>>& mat, int k) {
        vector<pair<int, int>> p;
        vector<int> res;
        for (int i = 0; i < mat.size(); i++) {
            int count = search(mat[i]);
            p.push_back({count, i});
        }
        // 直接重排 p 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(p.begin(), p.end());
        for (int i = 0; i < k; i++) {
            res.push_back(p[i].second);
        }
        return res;
    }
};
}

// 解法 2 · 排序
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1337.%20The%20K%20Weakest%20Rows%20in%20a%20Matrix
namespace method2 {
class Solution {
 public:
  vector<int> kWeakestRows(vector<vector<int>>& mat, int k) {
    vector<int> ans;
    vector<pair<int, int>> rowSums;  // (sum(mat[i]), i)

    for (int i = 0; i < mat.size(); ++i)
      rowSums.emplace_back(accumulate(mat[i].begin(), mat[i].end(), 0), i);

    ranges::sort(rowSums, ranges::less{},
                 [](const pair<int, int>& rowSum) { return rowSum; });

    for (int i = 0; i < k; ++i)
      ans.push_back(rowSums[i].second);

    return ans;
  }
};
}

// 解法 3 · 哈希集合
// 时间 O(m * n)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/the-k-weakest-rows-in-a-matrix.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(k)

class Solution {
public:
    vector<int> kWeakestRows(vector<vector<int>>& mat, int k) {
        vector<int> result;
        unordered_set<int> lookup;
        for (int j = 0; j < mat[0].size(); ++j) {
            for (int i = 0; i < mat.size(); ++i) {
                if (mat[i][j] || lookup.count(i)) {
                    continue;
                }
                lookup.emplace(i);
                result.emplace_back(i);
                if (result.size() == k) {
                    return result;
                }
            }
        }
        for (int i = 0; i < mat.size(); ++i) {
            if (lookup.count(i)) {
                continue;
            }
            lookup.emplace(i);
            result.emplace_back(i);
            if (result.size() == k) {
                break;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
