// LeetCode 860 · 柠檬水找零 / Lemonade Change · Easy
// 配套笔记  ../LT_0860_贪心_柠檬水找零.md
// 优先用大面额找零以保留五元钞票。
// 手算样例 1（参数列表 → 参考结果）  [[5,5,5,10,20]] → true
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #472
// https://leetcode.cn/problems/lemonade-change/
// 贪心 + 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0860.Lemonade%20Change/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 模拟
// 只有 $5$、 $10$、 $20$，找零必须用手头已有的钞票。 $n≤ 10^5$，应贪心：收 $20$ 时优先配一张 $10$ 加一张 $5$，否则三张 $5$。 维护 $5$ 与 $10$ 的张数，任一步 $5$ 变为负数即失败。无需保存整段交易历史。 我们从前往后遍历账单数组 $bills$，对于当前遍历到的账单： - 如果是 $5$ 美元，那么直接收下即可； - 如果是 $10$ 美元，那么需要找零 $5$ 美元； - 如果是 $20$ 美元，那么需要找零 $15$ 美元，此时有两种找零方式：找零 $1$ 张 $10$ 美元 + $1$ 张 $5$ 美元；找零 $3$ 张 $5$ 美元。我们优先用第一种找零方式，如果没有足够的 $10$ 美元，那么用第二种方式； - 如果发现 $5$ 美元的数量不够，直接返回 `false`。 遍历结束，说明我们没有遇到无法找零的情况，返回 `true` 即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为账单数组 bills 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0860.Lemonade%20Change/README.md
namespace method1 {
class Solution {
public:
    bool lemonadeChange(vector<int>& bills) {
        int five = 0, ten = 0;
        for (int v : bills) {
            if (v == 5) {
                ++five;
            } else if (v == 10) {
                ++ten;
                --five;
            } else {
                if (ten) {
                    --ten;
                    --five;
                } else {
                    five -= 3;
                }
            }
            // 边界自测  令 five 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (five < 0) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lemonade-change.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    bool lemonadeChange(vector<int>& bills) {
        static const vector<int> coins = {20, 10, 5};
        unordered_map<int, int> counts;
        for (const auto& bill : bills) {
            // counts 以 bill 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++counts[bill];
            auto change = bill - coins.back();
            for (const auto& coin : coins) {
                if (change == 0) {
                        break;
                }
                if (change >= coin) {
                    const auto count = min(counts[coin], change / coin);
                    counts[coin] -= count;
                    change -= coin * count;
                }
            }
            if (change != 0) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
