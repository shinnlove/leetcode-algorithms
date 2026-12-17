// LeetCode 1689 · 十-二进制数的最少数目 / Partitioning Into Minimum Number Of Deci-Binary Numbers · Medium
// 配套笔记  ../LT_1689_贪心_十-二进制数的最少数目.md
// 手算样例 1（参数列表 → 参考结果）  ["32"] → 3
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1773
// https://leetcode.cn/problems/partitioning-into-minimum-number-of-deci-binary-numbers/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1689.Partitioning%20Into%20Minimum%20Number%20Of%20Deci-Binary%20Numbers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 十进制二进制数每位只能是 $0$ 或 $1$，把它们相加得到 $n$ 时，某一位为 $d$ 至少需要 $d$ 个数在该位为 $1$。因此答案就是 $n$ 各位数字的最大值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1689.Partitioning%20Into%20Minimum%20Number%20Of%20Deci-Binary%20Numbers/README.md
namespace method1 {
class Solution {
public:
    int minPartitions(string n) {
        int ans = 0;
        for (char& c : n) {
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, c - '0');
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
