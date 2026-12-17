// LeetCode 3867 · 数对的最大公约数之和 / Sum of GCD of Formed Pairs · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #1237
// https://leetcode.cn/problems/sum-of-gcd-of-formed-pairs/
// 模拟、前缀和, 排序, 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3867.Sum%20of%20GCD%20of%20Formed%20Pairs/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-gcd-of-formed-pairs.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 先由前缀最大值构造 $prefixGcd$，排序后最小与最大配对应的 $\gcd$ 之和。 $n ≤ 10^5$，按定义做即可。 前缀最大值可在一次扫描中维护，同时算 $\gcd(nums[i],mx)$。 排序后第 $i$ 小与第 $i$ 大配对，奇数中间元丢弃。 配对次数为 $⌊ n/2 ⌋$。
// 时间复杂度 O(n log M + n log n)，空间复杂度 O(n)。其中 n 是数组的长度，而 M 是数组中整数的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3867.Sum%20of%20GCD%20of%20Formed%20Pairs/README.md
namespace method1 {
class Solution {
public:
    long long gcdSum(vector<int>& nums) {
        int n = nums.size();
        vector<int> prefix_gcd(n);
        int mx = 0;

        for (int i = 0; i < n; i++) {
            int x = nums[i];
            mx = max(mx, x);
            prefix_gcd[i] = gcd(x, mx);
        }

        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(prefix_gcd.begin(), prefix_gcd.end());

        long long ans = 0;
        for (int i = 0; i < n / 2; i++) {
            ans += gcd(prefix_gcd[i], prefix_gcd[n - i - 1]);
        }

        return ans;
    }
};
}

// 解法 2 · 前缀和, 排序, 双指针
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogr)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-gcd-of-formed-pairs.cpp
namespace method2 {
// Time:  O(nlogr)
// Space: O(n)

// prefix sum, sort, two pointers
class Solution {
public:
    long long gcdSum(vector<int>& nums) {
        vector<int> prefix;
        prefix.reserve(size(nums));
        int mx = 0;
        for (const auto& x : nums) {
            mx = max(mx, x);
            prefix.emplace_back(gcd(mx, x));
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(prefix);
        int64_t result = 0;
        for (int left = 0, right = size(nums) - 1; left < right; ++left, --right) {
            result += gcd(prefix[left], prefix[right]);
        }
        return result;
    }
};
}

// 解法 3 · 排序
// 题目怎么说，我们就怎么做。把题目要求翻译成代码即可。
// 时间复杂度：O(nlog U + nlog n)，其中 n 是 nums 的长度，U=max(nums)。计算一次 \gcd 需要 O(log U) 的时间。排序需要 O(nlog n) 的时间。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/178/b/README.md
namespace method3 {
class Solution {
public:
    long long gcdSum(vector<int>& nums) {
        int n = nums.size();
        vector<int> pre(n);
        int mx = 0;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            mx = max(mx, x);
            pre[i] = gcd(x, mx);
        }

        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(pre);
        long long ans = 0;
        for (int i = 0; i < n / 2; i++) {
            ans += gcd(pre[i], pre[n - 1 - i]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
