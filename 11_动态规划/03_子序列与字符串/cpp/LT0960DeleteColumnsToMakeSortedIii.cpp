// LeetCode 960 · 删列造序 III / Delete Columns to Make Sorted III · Hard
// 配套笔记  ../LT_0960_动态规划_删列造序_III.md
// 手算样例 1（参数列表 → 参考结果）  [["babca","bbazb"]] → 3
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1748
// https://leetcode.cn/problems/delete-columns-to-make-sorted-iii/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0960.Delete%20Columns%20to%20Make%20Sorted%20III/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 可删任意列，使留下的列对每一行都非降，求最少删除。等价于在列下标上求最长“对所有行都非降”的子序列，删除数为 $n$ 减该长度。 $f[i]$ 以第 $i$ 列结尾，枚举 $j<i$ 且所有行 $s[j]≤ s[i]$ 时转移。
// 时间复杂度 O(n^2m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 strs 每个字符串的长度和数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0960.Delete%20Columns%20to%20Make%20Sorted%20III/README.md
namespace method1 {
class Solution {
public:
    int minDeletionSize(vector<string>& strs) {
        int n = strs[0].size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(n, 1);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (ranges::all_of(strs, [&](const string& s) { return s[j] <= s[i]; })) {
                    // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], f[j] + 1);
                }
            }
        }
        return n - ranges::max(f);
    }
};
}

using Solution = method1::Solution;
