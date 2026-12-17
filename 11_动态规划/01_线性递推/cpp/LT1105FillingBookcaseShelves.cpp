// LeetCode 1105 · 填充书架 / Filling Bookcase Shelves · Medium
// 配套笔记  ../LT_1105_动态规划_填充书架.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,3],[2,3],[1,1],[1,1],[1,1],[1,2]],4] → 6
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1440
// https://leetcode.cn/problems/filling-bookcase-shelves/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1105.Filling%20Bookcase%20Shelves/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 每本书可单独开一层，或与前面若干本同层，决策随层划分指数增长。 $n≤ 1000$，可用 $O(n^2)$ 动态规划。 令 $f[i]$ 为摆放前 $i$ 本书的最小总高度。最后一层以 $books[i-1]$ 结尾，自后向前扩张同层书籍并累加宽度，一旦超过 $shelfWidth$ 即可停止；层高取这些书的最大高度，再接上 $f[j-1]$。从后往前枚举同时保证宽度单调增加。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 books 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1105.Filling%20Bookcase%20Shelves/README.md
namespace method1 {
class Solution {
public:
    int minHeightShelves(vector<vector<int>>& books, int shelfWidth) {
        int n = books.size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1];
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            int w = books[i - 1][0], h = books[i - 1][1];
            f[i] = f[i - 1] + h;
            for (int j = i - 1; j > 0; --j) {
                w += books[j - 1][0];
                if (w > shelfWidth) {
                    break;
                }
                // 2. h 是滚动维护的历史最大值。新候选 books[j - 1][1] 不能改进时保留原值。
                h = max(h, books[j - 1][1]);
                f[i] = min(f[i], f[j - 1] + h);
            }
        }
        // 3. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n];
    }
};
}

using Solution = method1::Solution;
