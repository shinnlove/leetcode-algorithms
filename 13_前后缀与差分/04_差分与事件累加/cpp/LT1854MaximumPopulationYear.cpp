// LeetCode 1854 · 人口最多的年份 / Maximum Population Year · Easy
// 配套笔记  ../LT_1854_前后缀与差分_人口最多的年份.md
// 手算样例 1（参数列表 → 参考结果）  [[[1993,1999],[2000,2010]]] → 1993
// 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
// 13_前后缀与差分 / 04_差分与事件累加 · 全局 #749
// https://leetcode.cn/problems/maximum-population-year/
// 差分数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1854.Maximum%20Population%20Year/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 求存活人数最多且最早的年份，年份仅在 $[1950,2050]$。若按年枚举再扫全部人生卒， $O(C × n)$ 虽可通过，但每次都重复计数。 值域很小，用差分数组在出生年 $+1$、死亡年 $-1$，再扫一遍前缀和即可得到每年人口。记录最大前缀及其下标，加回偏移即答案。 我们注意到，年份的范围是 $[1950,..2050]$，因此我们可以将这些年份映射到一个长度为 $101$ 的数组 $d$ 中，数组的下标表示年份减去 $1950$ 的值。 接下来遍历 $logs$，对于每个人，我们将 $d[birth_i - 1950]$ 加 $1$，将 $d[death_i - 1950]$ 减 $1$。最后遍历数组 $d$，求出前缀和的最大值，即为人口最多的年份，再加上 $1950$ 即为答案。
// 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为数组 logs 的长度；而 C 为年份的范围大小，即 2050 - 1950 + 1 = 101。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1854.Maximum%20Population%20Year/README.md
namespace method1 {
class Solution {
public:
    int maximumPopulation(vector<vector<int>>& logs) {
        int d[101]{};
        const int offset = 1950;
        for (auto& log : logs) {
            int a = log[0] - offset;
            int b = log[1] - offset;
            // 1. d 以 a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++d[a];
            --d[b];
        }
        int s = 0, mx = 0;
        int j = 0;
        for (int i = 0; i < 101; ++i) {
            // 2. 本轮对 s 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += d[i];
            if (mx < s) {
                mx = s;
                j = i;
            }
        }
        return j + offset;
    }
};
}

using Solution = method1::Solution;
