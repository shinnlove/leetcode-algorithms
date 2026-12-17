// LeetCode 1504 · 统计全 1 子矩形 / Count Submatrices With All Ones · Medium
// 配套笔记  ../LT_1504_动态规划_统计全_1_子矩形.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0,1],[1,1,0],[1,1,0]]] → 13
// 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
// 11_动态规划 / 05_网格与路径 · 全局 #758
// https://leetcode.cn/problems/count-submatrices-with-all-ones/
// 枚举 + 前缀和、单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1504.Count%20Submatrices%20With%20All%20Ones/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 前缀和
// 统计全 $1$ 子矩阵的个数，若枚举四个边界再检查内部，时间可达 $O(m^3n^3)$。即便改为枚举右下角与左上角后用二维前缀和判断，仍是 $O(m^2 n^2)$。矩阵边长可达 $150$，需要再降一维。 固定右下角 $(i,j)$ 后，子矩阵由向上延伸的高度决定。先对每一行预处理「以该格为右端的连续 $1$ 宽度」 $g[i][j]$，再从 $i$ 向上枚举上边界 $k$，宽度取沿途 $g[k][j]$ 的最小值，每升高一行就累加当前宽度。这样每个右下角用 $O(m)$ 完成统计，总时间 $O(m^2 n)$。 我们可以枚举矩阵的右下角 $(i, j)$，然后向上枚举矩阵的第一行 $k$，那么每一行以 $(i, j)$ 为右下角的矩阵的宽度就是 $min_{k ≤ i} g[k][j]$，其中 $g[k][j]$ 表示第 $k$ 行以 $(k, j)$ 为右下角的矩阵的宽度。
// 时间复杂度 O(m^2n)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1504.Count%20Submatrices%20With%20All%20Ones/README.md
namespace method1 {
class Solution {
public:
    int numSubmat(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        vector<vector<int>> g(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mat[i][j] == 1) {
                    g[i][j] = j == 0 ? 1 : 1 + g[i][j - 1];
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int col = 1 << 30;
                for (int k = i; k >= 0 && col > 0; --k) {
                    // col 是滚动维护的历史最小值。新候选 g[k][j] 不能改进时保留原值。
                    col = min(col, g[k][j]);
                    ans += col;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 单调栈
// 方法一里，每个右下角仍要从当前行向上扫描 $O(m)$ 行，再把沿途最小宽度累加进去，总时间是 $O(m^2n)$。矩阵边长可达 $150$，这一层循环就是剩余的开销。 同一列上，一旦出现更窄的宽度，它上方每一行的贡献都会被这个宽度卡住，没有必要从当前行再逐行重扫。对每一列维护宽度严格递增的单调栈，栈顶就是上方最近的更窄位置：当前行到栈顶之间的最小宽度就是本行的 $g[i][j]$，栈顶及其上方的答案已经算好，直接沿用。每个格子至多入栈一次、出栈一次，向上的扫描就被摊成 $O(1)$。 我们仍先预处理二维数组 $g$，其中 $g[i][j]$ 表示第 $i$ 行从第 $j$ 列向左连续 $1$ 的个数。 然后按列统计。对于第 $j$ 列，从上到下扫描每一行 $i$，并用单调栈保存三元组 $(w, r, c)$：宽度 $w$、所在行 $r$，以及以 $(r, j)$ 为右下角的全 $1$ 子矩阵个数 $c$。栈中的宽度保持严格递增。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1504.Count%20Submatrices%20With%20All%20Ones/README.md
namespace method2 {
class Solution {
public:
    int numSubmat(vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();
        vector<vector<int>> g(m, vector<int>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (mat[i][j] == 1) {
                    g[i][j] = j == 0 ? 1 : 1 + g[i][j - 1];
                }
            }
        }
        int ans = 0;
        for (int j = 0; j < n; ++j) {
            vector<array<int, 3>> stk;
            for (int i = 0; i < m; ++i) {
                int cur = g[i][j];
                while (!stk.empty() && stk.back()[0] >= cur) {
                    stk.pop_back();
                }
                int cnt = cur * (i + 1);
                if (!stk.empty()) {
                    cnt = stk.back()[2] + cur * (i - stk.back()[1]);
                }
                // 本轮对 ans 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += cnt;
                stk.push_back({cur, i, cnt});
            }
        }
        return ans;
    }
};
}

// 解法 3 · Naive
// 时间 O(m^2n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1504.%20Count%20Submatrices%20With%20All%20Ones
namespace method3 {
class Solution {
 public:
  int numSubmat(vector<vector<int>>& mat) {
    int ans = 0;
    vector<int> hist(mat[0].size());

    for (const vector<int>& row : mat) {
      for (int i = 0; i < row.size(); ++i)
        hist[i] = row[i] == 0 ? 0 : hist[i] + 1;
      // 本轮对 ans 的贡献是 count(hist)。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += count(hist);
    }

    return ans;
  }

 private:
  int count(const vector<int>& hist) {
    // submatrices[i] := the number of submatrices, where the i-th column is the
    // right border
    vector<int> submatrices(hist.size());
    stack<int> stack;

    for (int i = 0; i < hist.size(); ++i) {
      while (!stack.empty() && hist[stack.top()] >= hist[i])
        stack.pop();
      if (!stack.empty()) {
        const int prevIndex = stack.top();
        submatrices[i] = submatrices[prevIndex] + hist[i] * (i - prevIndex);
      } else {
        submatrices[i] = hist[i] * (i + 1);
      }
      stack.push(i);
    }

    return accumulate(submatrices.begin(), submatrices.end(), 0);
  }
};
}

using Solution = method1::Solution;
