// LeetCode 832 · 翻转图像 / Flipping an Image · Easy
// 配套笔记  ../LT_0832_双指针_翻转图像.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[1,0,1],[0,0,0]]] → [[1,0,0],[0,1,0],[1,1,1]]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #644
// https://leetcode.cn/problems/flipping-an-image/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0832.Flipping%20an%20Image/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/832.%20Flipping%20an%20Image
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 每行先水平翻转再取反。 $n≤ 20$，可在原数组上用首尾双指针同时完成两步。 若两端相等，翻转后仍相等，取反使它们同时变号；若两端不等，翻转加取反恰好互换，无需改值。中间单独一格只取反。 我们可以遍历矩阵，对于遍历到的每一行 $row$，我们使用双指针 $i$ 和 $j$ 分别指向该行的首尾元素，如果 $row[i] = row[j]$，交换后两者的值仍然保持不变，因此，我们只需要对 $row[i]$ 和 $row[j]$ 进行异或反转即可，然后将 $i$ 和 $j$ 分别向中间移动一位，直到 $i ≥ j$。如果 $row[i] \neq row[j]$，此时交换后再反转两者的值，仍然保持不变，因此，可以不进行任何操作。 最后，如果 $i = j$，我们直接对 $row[i]$ 进行反转即可。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的行数或列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0832.Flipping%20an%20Image/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> flipAndInvertImage(vector<vector<int>>& image) {
        for (auto& row : image) {
            // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int i = 0, j = row.size() - 1;
            for (; i < j; ++i, --j) {
                if (row[i] == row[j]) {
                    row[i] ^= 1;
                    row[j] ^= 1;
                }
            }
            if (i == j) {
                row[i] ^= 1;
            }
        }
        return image;
    }
};
}

// 解法 2 · 位运算
// 时间 O(n^2)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/832.%20Flipping%20an%20Image
namespace method2 {
class Solution {
 public:
  vector<vector<int>> flipAndInvertImage(vector<vector<int>>& A) {
    const int n = A.size();

    for (int i = 0; i < n; ++i)
      for (int j = 0; j < (n + 1) / 2; ++j) {
        const int temp = A[i][j];
        A[i][j] = A[i][n - j - 1] ^ 1;
        A[i][n - j - 1] = temp ^ 1;
      }

    return A;
  }
};
}

using Solution = method1::Solution;
