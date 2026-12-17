// LeetCode 668 · 乘法表中第k小的数 / Kth Smallest Number in Multiplication Table · Hard
// 04_二分查找 / 01_有序查找与边界 · 全局 #1287
// https://leetcode.cn/problems/kth-smallest-number-in-multiplication-table/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0668.Kth%20Smallest%20Number%20in%20Multiplication%20Table/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// $m× n$ 乘法表中第 $k$ 小。表最大 $3· 10^4$ 边，物化排序不可行。 对值 $x$ 二分：第 $i$ 行不超过 $x$ 的个数为 $min(⌊ x/i⌋, n)$。累加后与 $k$ 比较，找最小满足 $cnt≥ k$ 的 $x$。
// m×n 的乘法表。二分 1…mn，一轮按行计数 O(m)，总 O(m log(mn+1))，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0668.Kth%20Smallest%20Number%20in%20Multiplication%20Table/README.md
namespace method1 {
class Solution {
public:
    int findKthNumber(int m, int n, int k) {
        int left = 1, right = m * n;
        while (left < right) {
            int mid = (left + right) >> 1;
            int cnt = 0;
            for (int i = 1; i <= m; ++i) cnt += min(mid / i, n);
            if (cnt >= k)
                right = mid;
            else
                left = mid + 1;
        }
        return left;
    }
};
}

using Solution = method1::Solution;
