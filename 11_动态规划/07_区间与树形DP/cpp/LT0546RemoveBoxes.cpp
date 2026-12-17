// LeetCode 546 · 移除盒子 / Remove Boxes · Hard
// 配套笔记  ../LT_0546_动态规划_移除盒子.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,2,2,2,3,4,3,1]] → 23
// 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
// 11_动态规划 / 07_区间与树形DP · 全局 #1002
// https://leetcode.cn/problems/remove-boxes/
// 记忆化搜索、记忆化、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0546.Remove%20Boxes/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/546.%20Remove%20Boxes
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 每次消除一段连续同色，得分为长度平方，消除顺序影响后续拼接。区间 DP 的状态还要带上右侧已经连着的同色个数，否则无法表达「先消中间再与右边合并」。 $dfs(i,j,k)$ 表示区间 $[i,j]$ 且 $boxes[j]$ 右侧已有 $k$ 个同色。先把 $j$ 左侧连续同色收进 $k$，再选择直接消掉 $j$ 或找到更左的同色 $h$ 先清开中间再与 $j$ 合并。记忆化避免重复区间。 设计递归函数 `dfs(i, j, k)` 表示当前处理的区间为 `[i, j]`，且该区间的右边有 `k` 个与 `boxes[j]` 相同的元素，返回该区间的最大积分。答案即为 `dfs(0, n - 1, 0)`。 对于 `dfs(i, j, k)`，我们可以直接删除 `boxes[j]` 和其右边的 `k` 个元素，所得积分为 `dfs(i, j - 1, 0) + (k + 1) * (k + 1)`。
// 时间复杂度 O(n^4)，空间复杂度 O(n^3)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0546.Remove%20Boxes/README.md
namespace method1 {
class Solution {
public:
    int removeBoxes(vector<int>& boxes) {
        int n = boxes.size();
        vector<vector<vector<int>>> f(n, vector<vector<int>>(n, vector<int>(n)));
        function<int(int, int, int)> dfs;
        dfs = [&](int i, int j, int k) {
            if (i > j) return 0;
            while (i < j && boxes[j] == boxes[j - 1]) {
                --j;
                ++k;
            }
            if (f[i][j][k]) return f[i][j][k];
            int ans = dfs(i, j - 1, 0) + (k + 1) * (k + 1);
            for (int h = i; h < j; ++h) {
                if (boxes[h] == boxes[j]) {
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, dfs(h + 1, j - 1, 0) + dfs(i, h, k + 1));
                }
            }
            f[i][j][k] = ans;
            return ans;
        };
        return dfs(0, n - 1, 0);
    }
};
}

// 解法 2 · 记忆化、动态规划
// 时间 O(n^4)，空间 O(n^3)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/546.%20Remove%20Boxes
namespace method2 {
class Solution {
 public:
  int removeBoxes(vector<int>& boxes) {
    const int n = boxes.size();
    vector<vector<vector<int>>> mem(n, vector<vector<int>>(n, vector<int>(n)));
    return removeBoxes(boxes, 0, n - 1, 0, mem);
  }

 private:
  // Returns the maximum score of boxes[i..j] if k boxes eqaul to boxes[j].
  int removeBoxes(const vector<int>& boxes, int i, int j, int k,
                  vector<vector<vector<int>>>& mem) {
    if (i > j)
      return 0;
    if (mem[i][j][k] > 0)
      // 需要交出的状态是 mem[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return mem[i][j][k];

    int r = j;
    int sameBoxes = k + 1;
    while (r > 0 && boxes[r - 1] == boxes[r]) {
      --r;
      ++sameBoxes;
    }
    mem[i][j][k] = removeBoxes(boxes, i, r - 1, 0, mem) + sameBoxes * sameBoxes;

    for (int p = i; p < r; ++p)
      if (boxes[p] == boxes[r])
        mem[i][j][k] =
            max(mem[i][j][k], removeBoxes(boxes, i, p, sameBoxes, mem) +
                                  removeBoxes(boxes, p + 1, r - 1, 0, mem));

    return mem[i][j][k];
  }
};
}

using Solution = method1::Solution;
