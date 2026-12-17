// LeetCode 2967 · 使数组成为等数数组的最小代价 / Minimum Cost to Make Array Equalindromic · Medium
// 配套笔记  ../LT_2967_二分查找_使数组成为等数数组的最小代价.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 6
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1803
// https://leetcode.cn/problems/minimum-cost-to-make-array-equalindromic/
// 预处理 + 排序 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2967.Minimum%20Cost%20to%20Make%20Array%20Equalindromic/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 排序 + 二分查找
// 把所有数改成同一个回文数，代价为绝对差之和，最优目标接近中位数。回文数可在 $[1,10^5]$ 枚举半边并镜像，预处理排序后的 $ps$。 对 $nums$ 排序取中位数，在 $ps$ 中二分出邻近的两三个回文，计算代价取最小。 $n ≤ 10^5$，避免枚举全部目标。
// 时间复杂度 O(n log n)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是回文数组 ps 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2967.Minimum%20Cost%20to%20Make%20Array%20Equalindromic/README.md
namespace method1 {
using ll = long long;

ll ps[2 * 100000];

int init = [] {
    for (int i = 1; i <= 100000; i++) {
        string s = to_string(i);
        string t1 = s;
        reverse(t1.begin(), t1.end());
        string t2 = s.substr(0, s.length() - 1);
        reverse(t2.begin(), t2.end());
        ps[2 * i - 2] = stoll(s + t1);
        ps[2 * i - 1] = stoll(s + t2);
    }
    // 1. 先使 ps 有序，后面的二分才能根据中点判断整侧元素。
    sort(ps, ps + 2 * 100000);
    return 0;
}();

class Solution {
public:
    long long minimumCost(vector<int>& nums) {
        // 2. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        int i = lower_bound(ps, ps + 2 * 100000, nums[nums.size() / 2]) - ps;
        auto f = [&](ll x) {
            ll ans = 0;
            for (int& v : nums) {
                // 3. 本轮对 ans 的贡献是 abs(v - x)。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += abs(v - x);
            }
            return ans;
        };
        ll ans = LLONG_MAX;
        for (int j = i - 1; j <= i + 1; j++) {
            if (0 <= j && j < 2 * 100000) {
                ans = min(ans, f(ps[j]));
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2967.%20Minimum%20Cost%20to%20Make%20Array%20Equalindromic
namespace method2 {
class Solution {
 public:
  long long minimumCost(vector<int>& nums) {
    // 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(nums);
    const int median = nums[nums.size() / 2];
    const int nextPalindrome = getPalindrome(median, /*delta=*/1);
    const int prevPalindrome = getPalindrome(median, /*delta=*/-1);
    return min(cost(nums, nextPalindrome), cost(nums, prevPalindrome));
  }

 private:
  // Returns the cost to change all the numbers to `palindrome`.
  long cost(const vector<int>& nums, int palindrome) {
    return accumulate(nums.begin(), nums.end(), 0L,
                      [palindrome](long acc, int num) {
      return acc + abs(palindrome - num);
    });
  }

  // Returns the palindrome `p`, where p = num + a * delta and a > 0.
  int getPalindrome(int num, int delta) {
    while (!isPalindrome(num))
      num += delta;
    return num;
  }

  bool isPalindrome(int num) {
    const string original = to_string(num);
    const string reversed = {original.rbegin(), original.rend()};
    return original == reversed;
  }
};
}

// 解法 3 · 快速选择, 数学, string
// 时间 O(n + logr)，空间 O(logr)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-make-array-equalindromic.cpp
namespace method3 {
// Time:  O(n + logr)
// Space: O(logr)

// lc0564
// quick select, math, string
class Solution {
public:
    long long minimumCost(vector<int>& nums) {
        const auto& nearest_palindromic = [](int x) {
            const auto& n = to_string(x);
            const auto l = size(n);
            unordered_set<long long> result;
            result.emplace(static_cast<long long>(pow(10, l)) + 1);
            result.emplace(static_cast<long long>(pow(10, l - 1)) - 1);
            auto prefix = stol(n.substr(0, (l + 1) / 2));
            for (long long i = -1; i <= 1; ++i) {
                auto p = to_string(prefix + i);
                auto pp = p + string(p.rbegin() + (l % 2), p.rend());
                result.emplace(stol(pp));
            }
            return result;
        };

        nth_element(begin(nums), begin(nums) + size(nums) / 2, end(nums));
        int median = nums[size(nums) / 2];
        if (size(nums) % 2 == 0) {
            nth_element(begin(nums), begin(nums) + (size(nums) / 2 - 1), end(nums));
            median = (median + nums[size(nums) / 2 - 1]) / 2;
        }
        int64_t result = numeric_limits<int64_t>::max();
        for (const auto& p : nearest_palindromic(median)) {
            result = min(result, accumulate(cbegin(nums), cend(nums), static_cast<int64_t>(0ll), [&](const auto& accu, const auto& x) {
                return accu + abs(x - p);
            }));
        }
        return result;
    }
};
}

using Solution = method1::Solution;
