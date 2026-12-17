// LeetCode 2594 · 修车的最少时间 / Minimum Time to Repair Cars · Medium
// 配套笔记  ../LT_2594_二分查找_修车的最少时间.md
// 手算样例 1（参数列表 → 参考结果）  [[4,2,3,1],10] → 16
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #688
// https://leetcode.cn/problems/minimum-time-to-repair-cars/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2594.Minimum%20Time%20to%20Repair%20Cars/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 第 $i$ 名工人修 $x$ 辆车耗时 $r_i x^2$，工人并行，求修完 $cars$ 辆的最短时间。分配方案很多，时间范围达 $r· cars^2$。 时间越长能修的车越多，故对 $t$ 二分。时刻 $t$ 时工人 $r$ 能修 $⌊\sqrt{t/r}⌋$ 辆，总和达到 $cars$ 则可行。 $bisect\_left$ 给出最小 $t$。 我们注意到，修车时间越长，修理的汽车数目也越多。因此，我们可以将修车时间作为二分查找的目标，二分查找修车时间的最小值。 我们定义二分查找的左右边界分别为 $left=0$, $right=ranks[0] × cars × cars$。接下来二分枚举修车时间 $mid$，每个机械工可以修理的汽车数目为 $⌊ \sqrt{\frac{mid}{r}} ⌋$，其中 $⌊ x ⌋$ 表示向下取整。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 为机械工的数量，而 M 为二分查找的上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2594.Minimum%20Time%20to%20Repair%20Cars/README.md
namespace method1 {
class Solution {
public:
    long long repairCars(vector<int>& ranks, int cars) {
        long long left = 0, right = 1LL * ranks[0] * cars * cars;
        while (left < right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = (left + right) >> 1;
            long long cnt = 0;
            for (int r : ranks) {
                cnt += sqrt(mid / r);
            }
            if (cnt >= cars) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return left;
    }
};
}

// 解法 2 · 二分查找、哈希计数
// 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/100/d/README.md
namespace method2 {
class Solution {
public:
    long long repairCars(vector<int> &ranks, int cars) {
        int min_r = ranks[0], cnt[101]{}; // 数组比哈希表更快
        for (int r : ranks) {
            // 1. min_r 是滚动维护的历史最小值。新候选 r 不能改进时保留原值。
            min_r = min(min_r, r);
            cnt[r]++;
        }
        long long left = 0, right = 1LL * min_r * cars * cars;
        while (left + 1 < right) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = (left + right) / 2, s = 0;
            for (int r = min_r; r <= 100 && s < cars; r++) // 至多循环 100 次
                s += (long long) sqrt(mid / r) * cnt[r];
            (s >= cars ? right : left) = mid;
        }
        return right;
    }
};
}

// 解法 3 · 频数表, 二分查找
// 时间 O(mx * log(mn * c^2)) = O(mx * (logc + log(mn))), c = cars, mx = max(ranks), mn = min(ranks)，空间 O(mx)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-time-to-repair-cars.cpp
namespace method3 {
// Time:  O(mx * log(mn * c^2)) = O(mx * (logc + log(mn))), c = cars, mx = max(ranks), mn = min(ranks)
// Space: O(mx)

// freq table, binary search
class Solution {
public:
    long long repairCars(vector<int>& ranks, int cars) {
        unordered_map<int, int> cnt;
        for (const auto& r : ranks) {
            ++cnt[r];
        }
        const auto& check = [&](int64_t x) {
            return accumulate(cbegin(cnt), cend(cnt), 0LL, [&](const auto& total, const auto& v) {
                return total + static_cast<int64_t>(sqrt(x / v.first)) * v.second;
            }) >= cars;
        };

        const int64_t mn = min_element(cbegin(cnt), cend(cnt), [](const auto& a, const auto& b) {
            return a.first < b.first;
        })->first;
        int64_t left = 1, right = mn * cars * cars;
        while (left <= right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            const auto& mid = left + (right - left) / 2;
            if (check(mid)) {
                right = mid - 1;
            } else {
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return left;
    }
};
}

using Solution = method1::Solution;
