// LeetCode 1838 · 最高频元素的频数 / Frequency of the Most Frequent Element · Medium
// 配套笔记  ../LT_1838_滑动窗口_最高频元素的频数.md
// 排序后用窗口总差计算提升到右端值的成本。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,4],5] → 3
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #372
// https://leetcode.cn/problems/frequency-of-the-most-frequent-element/
// 排序 + 前缀和 + 二分查找、排序 + 双指针、前缀和 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1838.Frequency%20of%20the%20Most%20Frequent%20Element/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/frequency-of-the-most-frequent-element.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 前缀和 + 二分查找
// 每次把一个元素加一，最多 $k$ 次，求能达到的最大频数。目标值一定是原数组中的某个数，且操作对象应是不大于它的一段连续数。若枚举右端再暴力找左端， $n≤ 10^5$ 会超时。 排序后，长度 $m$ 可行则更短也可行，可二分频数。前缀和判断长为 $m$ 的窗口把全部元素抬到右端值的花费是否不超过 $k$。 根据题目描述，我们可以得出三个结论： 1. 经过若干次操作后，数组中最高频元素一定是原数组中的某个元素。为什么呢？我们不妨假设操作的若干个元素分别为 $a_1, a_2, …, a_m$，其中最大值为 $a_m$，这几个元素都变成了同一个值 $x$，其中 $x ≥ a_m$，那么也一定可以将这些元素全部变成 $a_m$，这样操作次数不会增加。 1. 操作的若干个元素一定是排序后的数组的一段连续子数组。 1. 如果一个频数 $m$ 满足条件，那么所有 $m' \lt m$ 也满足条件。这启发我们可以考虑使用二分查找，找到最大的满足条件的频数。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1838.Frequency%20of%20the%20Most%20Frequent%20Element/README.md
namespace method1 {
class Solution {
public:
    int maxFrequency(vector<int>& nums, int k) {
        int n = nums.size();
        // 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());
        long long s[n + 1];
        s[0] = 0;
        for (int i = 1; i <= n; ++i) {
            s[i] = s[i - 1] + nums[i - 1];
        }
        int l = 1, r = n;
        auto check = [&](int m) {
            for (int i = m; i <= n; ++i) {
                if (1LL * nums[i - 1] * m - (s[i] - s[i - m]) <= k) {
                    return true;
                }
            }
            return false;
        };
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 排序 + 双指针
// 方法一额外需要前缀和与二分。窗口花费随右端增大而单调，可用双指针： $i$ 右移时把窗口内已有元素都抬到 $nums[i]$，若花费超过 $k$ 则右移 $j$。线性扫一遍即可得到最大窗口。 我们也可以使用双指针来维护一个滑动窗口，窗口内中的元素都可以变成窗口中的最大值，窗口内元素的操作次数为 $s$，且 $s ≤ k$。 初始时，我们将左指针 $j$ 指向数组的第一个元素，右指针 $i$ 也指向数组的第一个元素。接下来，我们每一次移动右指针 $i$，将窗口中的元素都变成 $nums[i]$，此时需要增加的操作次数为 $(nums[i] - nums[i - 1]) × (i - j)$。如果这个操作次数超过了 $k$，那么我们就需要移动左指针 $j$，直到窗口内元素的操作次数不超过 $k$。然后，我们更新答案为窗口的长度的最大值。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1838.Frequency%20of%20the%20Most%20Frequent%20Element/README.md
namespace method2 {
class Solution {
public:
    int maxFrequency(vector<int>& nums, int k) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int ans = 1;
        long long s = 0;
        for (int i = 1, j = 0; i < nums.size(); ++i) {
            s += 1LL * (nums[i] - nums[i - 1]) * (i - j);
            while (s > k) {
                s -= nums[i] - nums[j++];
            }
            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, i - j + 1);
        }
        return ans;
    }
};
}

// 解法 3 · 前缀和 + 二分查找
// Instead of extending leftward one element at a time, we can use binary search to find the optimal left boundary. The cost to make all elements in a range equal to the rightmost element is: `(count * target) - sum_of_range`. Using prefix sums, we compute range sums in `O(1)`. For each right boundary `i`, we binary search for the smallest left boundary `m` such that the cost is within budget `k`. The window size `i - m + 1` g…
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/frequency-of-the-most-frequent-element.md
namespace method3 {
class Solution {
public:
    int maxFrequency(vector<int>& nums, int k) {
        // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        vector<long long> prefixSum(n + 1, 0);
        for (int i = 0; i < n; ++i) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        int res = 1;
        for (int i = 0; i < n; ++i) {
            int l = 0, r = i;
            while (l <= r) {
                int m = (l + r) / 2;
                long long curSum = prefixSum[i + 1] - prefixSum[m];
                long long need = (i - m + 1) * 1LL * nums[i] - curSum;
                if (need <= k) {
                    r = m - 1;
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = max(res, i - m + 1);
                } else {
                    l = m + 1;
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
