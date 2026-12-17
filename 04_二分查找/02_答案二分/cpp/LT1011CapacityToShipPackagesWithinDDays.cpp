// LeetCode 1011 · 在 D 天内送达包裹的能力 / Capacity To Ship Packages Within D Days · Medium
// 配套笔记  ../LT_1011_二分查找_在_D_天内送达包裹的能力.md
// 容量越大运输所需天数越少。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8,9,10],5] → 15
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #298
// https://leetcode.cn/problems/capacity-to-ship-packages-within-d-days/
// 二分查找、Linear Search
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1011.Capacity%20To%20Ship%20Packages%20Within%20D%20Days/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 运载能力的下界是最重包裹，上界是全部重量之和，在该范围内逐一验证所需天数， $n≤ 5× 10^4$ 且总和可达千万级，线性枚举不可行。 能力增大时所需天数不会增加，因此「能否在 $days$ 天内运完」对能力值单调，最小可行能力可以用二分定位。 对给定上限 $x$，按顺序把包裹装入当前船，超重则换一天。在 $[max w_i,\sum w_i]$ 上二分第一次使 $check$ 为真的位置。 我们注意到，如果运载能力 $x$ 能够在 $days$ 天内运送完所有包裹，那么运载能力 $x + 1$ 也能在 $days$ 天内运送完所有包裹。也即是说，随着运载能力的增加，运送天数只会减少，不会增加。这存在一个单调性，因此我们可以使用二分查找的方法来寻找最小的运载能力。
// 时间复杂度 O(n log Σ\limits_{i=0}^{n-1} weights[i])，空间复杂度 O(1)。其中 n 为包裹数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1011.Capacity%20To%20Ship%20Packages%20Within%20D%20Days/README.md
namespace method1 {
class Solution {
public:
    int shipWithinDays(vector<int>& weights, int days) {
        int left = 0, right = 0;
        for (auto& w : weights) {
            // 1. left 是滚动维护的历史最大值。新候选 w 不能改进时保留原值。
            left = max(left, w);
            right += w;
        }
        auto check = [&](int mx) {
            int ws = 0, cnt = 1;
            for (auto& w : weights) {
                ws += w;
                if (ws > mx) {
                    ws = w;
                    ++cnt;
                }
            }
            return cnt <= days;
        };
        while (left < right) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right) >> 1;
            if (check(mid)) {
                // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};
}

// 解法 2 · 线性扫描
// The minimum possible ship capacity must be at least as large as the heaviest package (otherwise that package could never be shipped). Starting from this minimum value, we can try each capacity one by one, simulating the shipping process to see if all packages can be delivered within the given number of days. The first capacity that works is our answer.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
namespace method2 {
class Solution {
public:
    int shipWithinDays(vector<int>& weights, int days) {
        int res = *max_element(weights.begin(), weights.end());
        while (true) {
            int ships = 1, cap = res;
            for (int w : weights) {
                if (cap - w < 0) {
                    ships++;
                    cap = res;
                }
                cap -= w;
            }
            // 边界自测  令 ships 恰好等于 days，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (ships <= days) {
                return res;
            }
            res++;
        }
    }
};
}

// 解法 3 · 前缀或后缀表、递归调用实现
// Instead of checking every capacity linearly, we can use binary search because the problem has a monotonic property: if a capacity works, any larger capacity will also work. The search space ranges from the maximum package weight (minimum valid capacity) to the sum of all weights (shipping everything in one day). For each mid-point capacity, we check if it allows shipping within the day limit and adjust our search accordingly.
// 时间: O(n log n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
namespace method3 {
class Solution {
public:
    int shipWithinDays(vector<int>& weights, int days) {
        int l = *max_element(weights.begin(), weights.end());
        int r = accumulate(weights.begin(), weights.end(), 0);
        int res = r;

        while (l <= r) {
            int cap = (l + r) / 2;
            if (canShip(weights, days, cap)) {
                // res 是滚动维护的历史最小值。新候选 cap 不能改进时保留原值。
                res = min(res, cap);
                r = cap - 1;
            } else {
                l = cap + 1;
            }
        }
        return res;
    }

private:
    bool canShip(const vector<int>& weights, int days, int cap) {
        int ships = 1, currCap = cap;
        for (int w : weights) {
            if (currCap - w < 0) {
                ships++;
                if (ships > days) {
                    return false;
                }
                currCap = cap;
            }
            currCap -= w;
        }
        return true;
    }
};
}

using Solution = method1::Solution;
