// LeetCode 2320 · 统计放置房子的方式数 / Count Number of Ways to Place Houses · Medium
// 配套笔记  ../LT_2320_动态规划_统计放置房子的方式数.md
// 手算样例 1（参数列表 → 参考结果）  [1] → 4
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1934
// https://leetcode.cn/problems/count-number-of-ways-to-place-houses/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2320.Count%20Number%20of%20Ways%20to%20Place%20Houses/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 街道两侧独立，每侧相邻地块不能同时盖房。 $n ≤ 10^4$，一侧方案数平方即答案。一侧若按位置搜索，状态可压缩为「上一块是否已建」。 令 $f[i]$、 $g[i]$ 分别表示前 $i+1$ 块中最后一块建或不建的方案。建则上一块必须空，不建则上一块任意。两侧相乘取模。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为街道的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2320.Count%20Number%20of%20Ways%20to%20Place%20Houses/README.md
namespace method1 {
class Solution {
public:
    int countHousePlacements(int n) {
        const int mod = 1e9 + 7;
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n], g[n];
        f[0] = g[0] = 1;
        for (int i = 1; i < n; ++i) {
            f[i] = g[i - 1];
            g[i] = (f[i - 1] + g[i - 1]) % mod;
        }
        long v = f[n - 1] + g[n - 1];
        return v * v % mod;
    }
};
}

using Solution = method1::Solution;
