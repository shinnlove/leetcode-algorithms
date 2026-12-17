// LeetCode 1518 · 换水问题 / Water Bottles · Easy
// 配套笔记  ../LT_1518_数学与数论_换水问题.md
// 手算样例 1（参数列表 → 参考结果）  [9,3] → 13
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #716
// https://leetcode.cn/problems/water-bottles/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1518.Water%20Bottles/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 喝完的空瓶可按 $numExchange$ 个兑换一瓶新酒，问总共能喝多少瓶。数值上限不大，按轮次模拟兑换即可，无需闭式。 先喝掉手上的 $numBottles$ 瓶。每当空瓶数不少于兑换阈值，就拿出 $numExchange$ 个空瓶换回一瓶，喝完后又多一个空瓶，净减少 $numExchange-1$ 个空瓶并给答案加一。直到不够兑换为止。
// 时间复杂度 O(\frac{numBottles}{numExchange})，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1518.Water%20Bottles/README.md
namespace method1 {
class Solution {
public:
    int numWaterBottles(int numBottles, int numExchange) {
        int ans = numBottles;
        for (; numBottles >= numExchange; ++ans) {
            numBottles -= (numExchange - 1);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
