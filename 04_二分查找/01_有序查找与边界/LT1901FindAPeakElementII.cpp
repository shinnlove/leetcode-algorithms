// LeetCode 1901 · 寻找峰值 II / Find a Peak Element II · Medium
// 04_二分查找 / 01_有序查找与边界 · 全局 #534
// https://leetcode.cn/problems/find-a-peak-element-ii/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1901.Find%20a%20Peak%20Element%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 逐格比较四邻可在 $O(mn)$ 内找出峰值，但题目要求 $O(n log m)$ 或 $O(m log n)$，全表扫描不满足时间限制。 若只看某一行的最大值 $mat[i][j]$，其与下一行使该列单调上升或下降，峰值必落在对应的半侧：向上则上半部分必有峰，向下则下半部分必有峰。反证可知，若该半侧无峰，边界处的行最大值将与外围 $-1$ 矛盾。 因此对行下标二分，每次在中行求最大值列 $j$，再与 $mat[mid+1][j]$ 比较以收缩区间。行数按对数收缩，每步扫描一列宽为 $n$ 的行，总时间为 $O(n log m)$。 记 $m$ 和 $n$ 分别为矩阵的行数和列数。 我们考虑第 $i$ 行的最大值，不妨将其下标记为 $j$。 如果 $mat[i][j] \gt mat[i + 1][j]$，那么第 $[0,..i]$ 行中必然存在一个峰值，我们只需要在第 $[0,..i]$ 行中找到最大值即可。
// 题目要求我们寻找峰值，并且时间复杂度为 O(m log n) 或 O(n log m)，那么我们可以考虑使用二分查找。 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 m 和 n 分别为矩阵的行数和列数。二分查找的时间复杂度为 O(log m)，每次二分查找时，我们需要遍历第 mid 行的所有元素，时间复杂度为 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1901.Find%20a%20Peak%20Element%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> findPeakGrid(vector<vector<int>>& mat) {
        int l = 0, r = mat.size() - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            int j = distance(mat[mid].begin(), max_element(mat[mid].begin(), mat[mid].end()));
            if (mat[mid][j] > mat[mid + 1][j]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        int j = distance(mat[l].begin(), max_element(mat[l].begin(), mat[l].end()));
        return {l, j};
    }
};
}


using Solution = method1::Solution;
