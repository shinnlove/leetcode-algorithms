// LeetCode 1052 · 爱生气的书店老板 / Grumpy Bookstore Owner · Medium
// 03_滑动窗口 / 01_变长窗口 · 全局 #1034
// https://leetcode.cn/problems/grumpy-bookstore-owner/
// 滑动窗口、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1052.Grumpy%20Bookstore%20Owner/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grumpy-bookstore-owner.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口
// 不生气的顾客始终计入；技巧只能覆盖连续 $minutes$ 分钟的生气顾客。 $n≤ 2× 10^4$，应一次扫清所有窗口。 先把不生气时段的客流求和，再在生气客流上维护长为 $minutes$ 的滑动窗口最大值。 窗口右移时加上新分钟的 $customers[i]· grumpy[i]$、减去滑出的对应项，答案为固定客流加上该最大值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 customers 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1052.Grumpy%20Bookstore%20Owner/README.md
namespace method1 {
class Solution {
public:
    int maxSatisfied(vector<int>& customers, vector<int>& grumpy, int minutes) {
        int cnt = 0;
        int tot = 0;
        for (int i = 0; i < minutes; ++i) {
            cnt += customers[i] * grumpy[i];
            tot += customers[i] * (grumpy[i] ^ 1);
        }
        int mx = cnt;
        int n = customers.size();
        for (int i = minutes; i < n; ++i) {
            cnt += customers[i] * grumpy[i];
            cnt -= customers[i - minutes] * grumpy[i - minutes];
            mx = max(mx, cnt);
            tot += customers[i] * (grumpy[i] ^ 1);
        }
        return tot + mx;
    }
};
}

// 解法 2 · 枚举所有候选
// Customers are satisfied when the owner is not grumpy. The owner can use a secret technique to suppress grumpiness for a consecutive window of `minutes`. We want to find the best position for this window to maximize total satisfied customers. The idea is straightforward: first count all customers who are already satisfied (when grumpy is `0`), then try every possible window position and see how many additional customers we c…
// 时间: O(n * m) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grumpy-bookstore-owner.md
namespace method2 {
class Solution {
public:
    int maxSatisfied(vector<int>& customers, vector<int>& grumpy, int minutes) {
        int res = 0, n = customers.size();
        for (int i = 0; i < n; i++) {
            if (grumpy[i] == 0) {
                res += customers[i];
            }
        }

        int satisfied = res;
        for (int i = 0; i <= n - minutes; i++) {
            int cur = 0;
            for (int j = i; j < i + minutes; j++) {
                if (grumpy[j] == 1) {
                    cur += customers[j];
                }
            }
            res = max(res, satisfied + cur);
        }

        return res;
    }
};
}

using Solution = method1::Solution;
