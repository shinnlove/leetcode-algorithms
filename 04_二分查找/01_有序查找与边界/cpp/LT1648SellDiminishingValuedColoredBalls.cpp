// LeetCode 1648 · 销售价值减少的颜色球 / Sell Diminishing-Valued Colored Balls · Medium
// 配套笔记  ../LT_1648_二分查找_销售价值减少的颜色球.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5],4] → 14
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1446
// https://leetcode.cn/problems/sell-diminishing-valued-colored-balls/
// 贪心 + 优化模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1648.Sell%20Diminishing-Valued%20Colored%20Balls/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优化模拟
// 每次应卖出当前库存最大的颜色。 $orders$ 可达 $10^9$，逐个卖会超时，需要按「同一最高库存的颜色个数」批量卖。 库存降序后，最高档与下一档的差值是一批，一批数量为档内颜色数乘以该差值；若超过剩余订单，再按等差数列求和拆成整轮与余数。 卖完一批后把最高库存降到下一档，继续直到订单耗尽，答案对 $10^9+7$ 取模。
// 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组 inventory 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1648.Sell%20Diminishing-Valued%20Colored%20Balls/README.md
namespace method1 {
class Solution {
public:
    int maxProfit(vector<int>& inventory, int orders) {
        long ans = 0, mod = 1e9 + 7;
        int i = 0, n = inventory.size();
        sort(inventory.rbegin(), inventory.rend());
        // 边界自测  令 orders 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while (orders > 0) {
            while (i < n && inventory[i] >= inventory[0]) {
                ++i;
            }
            int nxt = i < n ? inventory[i] : 0;
            int cnt = i;
            long x = inventory[0] - nxt;
            long tot = cnt * x;
            if (tot > orders) {
                int decr = orders / cnt;
                long a1 = inventory[0] - decr + 1, an = inventory[0];
                ans += (a1 + an) * decr / 2 * cnt;
                ans += (a1 - 1) * (orders % cnt);
            } else {
                long a1 = nxt + 1, an = inventory[0];
                ans += (a1 + an) * x / 2 * cnt;
                inventory[0] = nxt;
            }
            if (tot >= orders) {
                orders = 0;
            } else {
                orders -= (int) tot;
            }
            ans %= mod;
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// 时间 O(nlogm), m is the max of inventory, n is the size of inventory，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sell-diminishing-valued-colored-balls.cpp
namespace method2 {
// Time:  O(nlogm), m is the max of inventory, n is the size of inventory
// Space: O(1)

class Solution {
public:
    int maxProfit(vector<int>& inventory, int orders) {
        static const int MOD = 1e9 + 7;

        int left = 1, right = *max_element(cbegin(inventory), cend(inventory));
        while (left <= right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            const auto mid = left + (right - left) / 2;
            if (!check(inventory, orders, mid)) {
                right = mid - 1;
            } else {
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        uint64_t result = 0;
        for (const auto& cnt : inventory) {
            if (cnt >= left) {
                result = (result + (uint64_t(left + cnt) * (cnt - left + 1) / 2) % MOD) % MOD;
            }
        }
        // assert(orders - count(inventory, left) >= 0);
        return (result + uint64_t(left - 1) * (orders - count(inventory, left)) % MOD) % MOD;
    }
            
private:
    int count(const vector<int>& inventory, int x) {
        static const int MAX_ORDERS = 1e9;

        int result = 0;
        for (const auto& cnt : inventory) {
            if (cnt >= x) {
                if (result >= (MAX_ORDERS + 1) - (cnt - x + 1)) {
                    result = MAX_ORDERS + 1;
                    break;
                }
                result += cnt - x + 1;
            }
        }
        return result;
    }

    bool check(const vector<int>& inventory, int orders, int x) {
        return count(inventory, x) > orders;
    }
};
}

// 解法 3 · 排序
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1648.%20Sell%20Diminishing-Valued%20Colored%20Balls
namespace method3 {
class Solution {
 public:
  int maxProfit(vector<int>& inventory, int orders) {
    constexpr int kMod = 1'000'000'007;
    long ans = 0;
    long largestCount = 1;

    ranges::sort(inventory, greater<>());

    for (int i = 0; i < inventory.size(); ++i, ++largestCount)
      if (i == inventory.size() - 1 || inventory[i] > inventory[i + 1]) {
        // If we are at the last inventory, or inventory[i] > inventory[i + 1].
        // In either case, we will pick inventory[i - largestCount + 1..i].
        const int pick = (i == inventory.size() - 1)
                             ? inventory[i]
                             : inventory[i] - inventory[i + 1];
        if (largestCount * pick >= orders) {
          // We have run out of orders, so we need to recalculate the number of
          // balls that we actually pick for inventory[i - largestCount + 1..i].
          const int actualPick = orders / largestCount;
          const int remaining = orders % largestCount;
          return (ans +
                  largestCount *
                      trapezoid(inventory[i], inventory[i] - actualPick + 1) +
                  static_cast<long>(remaining) * (inventory[i] - actualPick)) %
                 kMod;
        }
        ans += largestCount * trapezoid(inventory[i], inventory[i] - pick + 1);
        ans %= kMod;
        orders -= largestCount * pick;
      }

    throw;
  }

 private:
  long trapezoid(long a, long b) {
    return (a + b) * (a - b + 1) / 2;
  }
};
}

using Solution = method1::Solution;
