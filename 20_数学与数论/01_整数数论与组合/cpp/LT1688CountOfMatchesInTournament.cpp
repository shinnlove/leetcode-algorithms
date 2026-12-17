// LeetCode 1688 · 比赛中的配对次数 / Count of Matches in Tournament · Easy
// 配套笔记  ../LT_1688_数学与数论_比赛中的配对次数.md
// 手算样例 1（参数列表 → 参考结果）  [7] → 6
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1521
// https://leetcode.cn/problems/count-of-matches-in-tournament/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1688.Count%20of%20Matches%20in%20Tournament/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 每场比赛淘汰一支队伍，产生一名冠军需要淘汰 $n-1$ 支，因此比赛场数恒为 $n-1$，不必按奇偶模拟。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1688.Count%20of%20Matches%20in%20Tournament/README.md
namespace method1 {
class Solution {
public:
    int numberOfMatches(int n) {
        return n - 1;
    }
};
}

using Solution = method1::Solution;
