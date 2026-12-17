// LeetCode 2347 · 最好的扑克手牌 / Best Poker Hand · Easy
// 配套笔记  ../LT_2347_数组与哈希_最好的扑克手牌.md
// 手算样例 1（参数列表 → 参考结果）  [[13,2,3,1,9],["a","a","a","a","a"]] → "Flush"
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1807
// https://leetcode.cn/problems/best-poker-hand/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2347.Best%20Poker%20Hand/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 五张牌判定同花、三条、对子或高牌，按优先级只返回一种。牌数固定，计数即可。 先看花色是否全同；再用点数频次判断是否存在 $≥ 3$ 或恰好 $2$。都不满足则为高牌。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 ranks 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2347.Best%20Poker%20Hand/README.md
namespace method1 {
class Solution {
public:
    string bestHand(vector<int>& ranks, vector<char>& suits) {
        bool flush = true;
        for (int i = 1; i < 5 && flush; ++i) {
            flush = suits[i] == suits[i - 1];
        }
        if (flush) {
            return "Flush";
        }
        int cnt[14]{};
        bool pair = false;
        for (int& x : ranks) {
            if (++cnt[x] == 3) {
                return "Three of a Kind";
            }
            pair |= cnt[x] == 2;
        }
        return pair ? "Pair" : "High Card";
    }
};
}

using Solution = method1::Solution;
