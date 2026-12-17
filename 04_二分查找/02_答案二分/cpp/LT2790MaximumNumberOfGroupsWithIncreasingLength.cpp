// LeetCode 2790 · 长度递增组的最大数目 / Maximum Number of Groups With Increasing Length · Hard
// 配套笔记  ../LT_2790_二分查找_长度递增组的最大数目.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,5]] → 3
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1769
// https://leetcode.cn/problems/maximum-number-of-groups-with-increasing-length/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2790.Maximum%20Number%20of%20Groups%20With%20Increasing%20Length/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 第 $k$ 组需要 $k$ 个两两不同的数，且每个数 $i$ 至多用 $usageLimits[i]$ 次，求最多组数。直接枚举组数再分配额度需要匹配。 限额升序后从左消耗：累计剩余额度一旦够开第 $k+1$ 组就开一组并扣掉 $k+1$，余量滚入下一个限额。贪心保证先用掉较小配额，组数尽量多。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2790.Maximum%20Number%20of%20Groups%20With%20Increasing%20Length/README.md
namespace method1 {
class Solution {
public:
    int maxIncreasingGroups(vector<int>& usageLimits) {
        // 1. 先使 usageLimits 有序，后面的二分才能根据中点判断整侧元素。
        sort(usageLimits.begin(), usageLimits.end());
        int k = 0;
        long long s = 0;
        for (int x : usageLimits) {
            // 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x;
            if (s > k) {
                ++k;
                s -= k;
            }
        }
        return k;
    }
};
}

// 解法 2 · constructive algorithms, 计数排序, 贪心
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-groups-with-increasing-length.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// constructive algorithms, counting sort, greedy
class Solution {
public:
    int maxIncreasingGroups(vector<int>& usageLimits) {
        const auto& inplace_counting_sort = [](vector<int> *nums, bool is_reverse) {
            if (empty(*nums)) {
                return;
            }
            const int max_num = *max_element(cbegin(*nums), cend(*nums));
            vector<int> count(max_num + 1);
            for (const auto& num : *nums) {
                ++count[num];
            }
            for (int i = 1; i < size(count); ++i) {
                count[i] += count[i - 1];
            }
            for (int i = size(*nums) - 1; i >= 0; --i) {  // inplace but unstable sort
                while ((*nums)[i] >= 0) {
                    --count[(*nums)[i]];
                    const int j = count[(*nums)[i]];
                    tie((*nums)[i], (*nums)[j]) = pair((*nums)[j], ~(*nums)[i]);
                }
            }
            for (auto& num : *nums) {
                num = ~num;  // restore values
            }
            if (is_reverse) {  // unstable sort
                reverse(begin(*nums), end(*nums));
            }
        };
        
        for (auto& x : usageLimits) {
            x = min(x, static_cast<int>(size(usageLimits)));
        }
        inplace_counting_sort(&usageLimits, false);
        int result = 0;
        int64_t curr = 0;
        for (const auto& x : usageLimits) {
            curr += x;
            if (curr >= result + 1) {
                curr -= result + 1;
                ++result;
            }
        }
        return result;
    }
};
}

// 解法 3 · constructive algorithms, 排序, 二分查找, 贪心
// 时间 O(nlogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-groups-with-increasing-length.cpp
namespace method3 {
class Solution {
public:
    int maxIncreasingGroups(vector<int>& usageLimits) {
        const auto& check = [&](int l) {
            int64_t curr = 0;
            for (int i = 0; i < l; ++i) {
                curr += usageLimits[(size(usageLimits) - 1) - i] - (l - i);
                // 1. curr 是滚动维护的历史最小值。新候选 static_cast<int64_t>(0) 不能改进时保留原值。
                curr = min(curr, static_cast<int64_t>(0));
            }
            for (int i = 0; i < size(usageLimits) - l; ++i) {
                curr += usageLimits[i];
            }
            return curr >= 0;
        };

        sort(begin(usageLimits), end(usageLimits));
        int left = 1, right = size(usageLimits);
        while (left <= right) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            const int mid = left + (right - left) / 2;
            if (!check(mid)) {
                right = mid - 1;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return right;
    }
};
}

using Solution = method1::Solution;
