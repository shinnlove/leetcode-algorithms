// LeetCode 3134 · 找出唯一性数组的中位数 / Find the Median of the Uniqueness Array · Hard
// 配套笔记  ../LT_3134_二分查找_找出唯一性数组的中位数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1908
// https://leetcode.cn/problems/find-the-median-of-the-uniqueness-array/
// 二分查找 + 双指针、提示 1：二分答案
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3134.Find%20the%20Median%20of%20the%20Uniqueness%20Array/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/395/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 双指针
// 唯一性数组含全部 $O(n^2)$ 个子数组的不同元素个数，显式构造后再取中位数不可行。 子数组不同元素个数 $≤ x$ 的个数随 $x$ 单调，中位数即第一个使该个数达到一半的 $x$。滑动窗口可在线性时间内统计「不同元素 $≤ mx$」的子数组数。 因此对 $x$ 二分，窗口右端纳入新值，当种类超过 $mx$ 时左端右移，累加 $r-l+1$。个数达到 $⌈ m/2⌉$ 即合法。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3134.Find%20the%20Median%20of%20the%20Uniqueness%20Array/README.md
namespace method1 {
class Solution {
public:
    int medianOfUniquenessArray(vector<int>& nums) {
        int n = nums.size();
        using ll = long long;
        ll m = (1LL + n) * n / 2;
        int l = 0, r = n;
        auto check = [&](int mx) -> bool {
            unordered_map<int, int> cnt;
            ll k = 0;
            for (int l = 0, r = 0; r < n; ++r) {
                int x = nums[r];
                ++cnt[x];
                while (cnt.size() > mx) {
                    int y = nums[l++];
                    if (--cnt[y] == 0) {
                        cnt.erase(y);
                    }
                }
                k += r - l + 1;
                if (k >= (m + 1) / 2) {
                    return true;
                }
            }
            return false;
        };
        while (l < r) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (l + r) >> 1;
            if (check(mid)) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 提示 1：二分答案
// $nums$ 的唯一性数组有多少个？也就是 $nums$ 的非空连续子数组的个数。 长为 $n$ 的子数组有 $1$ 个，长为 $n-1$ 的子数组有 $2$ 个，……，长为 $1$ 的子数组有 $n$ 个。 所有一共有 $m = 1+2+… +n = \dfrac{n(n+1)}{2}$ 个非空连续子数组。 这 $m$ 个子数组，对应着 $m$ 个 $\text{distinct}$ 值。 中位数是这 $m$ 个数中的第 $$ k = ≤ft⌈\dfrac{m}{2}\right⌉ = ≤ft⌊\dfrac{m+1}{2}\right⌋ $$ 小。例如 $m=4$ 时，中位数是其中第 $2$ 小元素。$m=5$ 时，中位数是其中第 $3$ 小元素。 考虑这 $m$ 个数中，小于等于某个定值 $upper$ 的数有多少个。
// 时间复杂度：O(nlog n)，其中 n 为 nums 的长度。二分 O(log n) 次，每次会跑一个 O(n) 的滑动窗口。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/395/d/README.md
namespace method2 {
class Solution {
public:
    int medianOfUniquenessArray(vector<int>& nums) {
        int n = nums.size();
        long long k = ((long long) n * (n + 1) / 2 + 1) / 2;

        auto check = [&](int upper) {
            long long cnt = 0;
            int l = 0;
            unordered_map<int, int> freq;
            for (int r = 0; r < n; r++) {
                freq[nums[r]]++; // 移入右端点
                while (freq.size() > upper) { // 窗口内元素过多
                    int out = nums[l++];
                    if (--freq[out] == 0) { // 移出左端点
                        freq.erase(out);
                    }
                }
                cnt += r - l + 1; // 右端点固定为 r 时，有 r-l+1 个合法左端点
                if (cnt >= k) {
                    return true;
                }
            }
            return false;
        };

        int left = 0, right = n;
        while (left + 1 < right) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right) / 2;
            (check(mid) ? right : left) = mid;
        }
        return right;
    }
};
}

// 解法 3 · 二分查找, 双指针, 滑动窗口
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-median-of-the-uniqueness-array.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

// binary search, two pointers, sliding window
class Solution {
public:
    int medianOfUniquenessArray(vector<int>& nums) {
        const auto& binary_search = [&](int left, int right, const auto& check) {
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
        };

        const int64_t total = (size(nums) + 1ll) * size(nums) / 2;
        return binary_search(1, size(unordered_set<int>(cbegin(nums), cend(nums))), [&](int k) {
            int64_t result = 0;
            unordered_map<int, int> cnt;
            for (int right = 0, left = 0; right < size(nums); ++right) {
                ++cnt[nums[right]];
                for (; size(cnt) == k + 1; ++left) {
                    if (--cnt[nums[left]] == 0) {
                        cnt.erase(nums[left]);
                    }
                }
                result += right - left + 1;
            }
            return result >= total - result;
        });
    }
};
}

using Solution = method1::Solution;
