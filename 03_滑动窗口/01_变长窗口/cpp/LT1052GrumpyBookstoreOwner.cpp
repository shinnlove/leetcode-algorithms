// LeetCode 1052 · 爱生气的书店老板 / Grumpy Bookstore Owner · Medium
// 配套笔记  ../LT_1052_滑动窗口_爱生气的书店老板.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,1,2,1,1,7,5],[0,1,0,1,0,1,0,1],3] → 16
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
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
            // mx 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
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
                // 1. 本轮对 res 的贡献是 customers[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                res += customers[i];
            }
        }

        int satisfied = res;
        for (int i = 0; i <= n - minutes; i++) {
            int cur = 0;
            for (int j = i; j < i + minutes; j++) {
                if (grumpy[j] == 1) {
                    // 2. 本轮对 cur 的贡献是 customers[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    cur += customers[j];
                }
            }
            // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, satisfied + cur);
        }

        return res;
    }
};
}

using Solution = method1::Solution;
