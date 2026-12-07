// LeetCode 2952 · 需要添加的硬币的最小数量 / Minimum Number of Coins to be Added · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1877
// https://leetcode.cn/problems/minimum-number-of-coins-to-be-added/
// 贪心 + 构造
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2952.Minimum%20Number%20of%20Coins%20to%20be%20Added/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 构造
// 要用现有及新加的硬币凑出 $[1,target]$。若已能表示 $[0,s-1]$，加入 $x ≤ s$ 可将区间扩到 $s+x-1$；若下一个硬币太大，则必须先补一枚 $s$，区间翻倍。这是构造完全覆盖的经典贪心。 硬币先排序，指针只前进。 $s ≤ target$ 时循环，每次要么吃掉当前硬币，要么 $s ≤ftarrow 2s$ 并计数。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2952.Minimum%20Number%20of%20Coins%20to%20be%20Added/README.md
namespace method1 {
class Solution {
public:
    int minimumAddedCoins(vector<int>& coins, int target) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(coins.begin(), coins.end());
        int ans = 0;
        for (int i = 0, s = 1; s <= target;) {
            if (i < coins.size() && coins[i] <= s) {
                s += coins[i++];
            } else {
                s <<= 1;
                ++ans;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
