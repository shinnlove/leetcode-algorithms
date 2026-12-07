// LeetCode 2706 · 购买两块巧克力 / Buy Two Chocolates · Easy
// 15_贪心 / 01_局部选择与证明 · 全局 #1831
// https://leetcode.cn/problems/buy-two-chocolates/
// 排序、一次遍历、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buy-two-chocolates.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 必须恰好买两块且花费不超过 $money$，并最大化剩余。枚举所有无序对在 $n≤ 50$ 下可通过，但答案只取决于最便宜的两块。 将价格排序后取前两项之和 $cost$，若 $cost>money$ 则无法购买，否则剩余为 $money-cost$。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 prices 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
namespace method1 {
class Solution {
public:
    int buyChoco(vector<int>& prices, int money) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(prices.begin(), prices.end());
        int cost = prices[0] + prices[1];
        return money < cost ? money : money - cost;
    }
};
}

// 解法 2 · 一次遍历
// 排序付出 $O(n log n)$，而我们只需要两个最小值。一次扫描维护当前最小与次小，即可在线性时间内得到同样的 $cost$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 prices 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
namespace method2 {
class Solution {
public:
    int buyChoco(vector<int>& prices, int money) {
        int a = 1000, b = 1000;
        for (int x : prices) {
            if (x < a) {
                b = a;
                a = x;
            } else if (x < b) {
                b = x;
            }
        }
        int cost = a + b;
        return money < cost ? money : money - cost;
    }
};
}

// 解法 3 · 枚举所有候选
// We want to buy two chocolates and maximize the leftover money, which means we should minimize the total cost of the two chocolates. The brute force approach tries every possible pair of chocolates and keeps track of the maximum leftover (or equivalently, the pair with minimum total cost that we can afford).
// 时间: O(n ^ 2) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buy-two-chocolates.md
namespace method3 {
class Solution {
public:
    int buyChoco(vector<int>& prices, int money) {
        int res = -1;
        for (int i = 0; i < prices.size(); i++) {
            for (int j = i + 1; j < prices.size(); j++) {
                if (prices[i] + prices[j] <= money) {
                    res = max(res, money - prices[i] - prices[j]);
                }
            }
        }
        return res == -1 ? money : res;
    }
};
}

using Solution = method1::Solution;
