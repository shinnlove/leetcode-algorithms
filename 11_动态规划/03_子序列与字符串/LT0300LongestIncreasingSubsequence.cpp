// LeetCode 300 · 最长递增子序列 / Longest Increasing Subsequence · Medium
// 11_动态规划 / 03_子序列与字符串 · 全局 #33
// https://leetcode.cn/problems/longest-increasing-subsequence/
// 贪心维护最小末尾 + 二分、按结尾位置做二次动态规划、离散化 + 树状数组
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence.md
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心维护最小末尾 + 二分
// We maintain an array `dp` where `dp[i]` is the smallest ending element of all increasing subsequences of length `i + 1`. This array stays sorted. For each new element, if it's larger than the last element in `dp`, it extends the longest subsequence. Otherwise, we use binary search to find the position where it can replace an element, keeping the array optimal for future extensions.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence.md
namespace method1 {
class Solution {
public:
    int lengthOfLIS(vector<int>& nums) {
        vector<int> dp;
        dp.push_back(nums[0]);

        int LIS = 1;
        for (int i = 1; i < nums.size(); i++) {
            if (dp.back() < nums[i]) {
                dp.push_back(nums[i]);
                LIS++;
                continue;
            }

            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int idx = lower_bound(dp.begin(),
                                  dp.end(), nums[i]) - dp.begin();
            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[idx] = nums[i];
        }

        return LIS;
    }
};
}

// 解法 2 · 按结尾位置做二次动态规划
// 子序列须保持相对顺序且严格递增。若枚举全部子序列，长度为 $n$ 时状态过多； $n ≤ 2500$，故可接受按结尾位置转移。 以 $nums[i]$ 结尾的最长递增子序列，只依赖于左侧更小的元素。为此定义 $f[i]$ 为该长度，枚举 $j < i$ 且 $nums[j] < nums[i]$，取 $f[j]+1$ 的最大值。每个位置独立成段时长度为 $1$，最终答案为 $max f$。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
namespace method2 {
class Solution {
public:
    int lengthOfLIS(vector<int>& nums) {
        int n = nums.size();
        vector<int> f(n, 1);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (nums[j] < nums[i]) {
                    f[i] = max(f[i], f[j] + 1);
                }
            }
        }
        return *max_element(f.begin(), f.end());
    }
};
}

// 解法 3 · 离散化 + 树状数组
// 方法一查询「左侧小于 $x$ 的最大 $f[j]$」需线性扫描，整体为 $O(n^2)$。将数值离散化后，该查询变为秩上的前缀最大值，树状数组可在 $O(log n)$ 内维护。 按原序遍历每个 $x$：先查询小于 $x$ 的前缀最大长度再写回 $x$ 处，保证只用到左侧信息。因此时间降至 $O(n log n)$，转移语义与方法一相同。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
namespace method3 {
class BinaryIndexedTree {
public:
    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int v) {
        while (x <= n) {
            c[x] = max(c[x], v);
            x += x & -x;
        }
    }

    int query(int x) {
        int mx = 0;
        while (x) {
            mx = max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }

private:
    int n;
    vector<int> c;
};

class Solution {
public:
    int lengthOfLIS(vector<int>& nums) {
        vector<int> s = nums;
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(s.begin(), s.end());
        s.erase(unique(s.begin(), s.end()), s.end());
        BinaryIndexedTree tree(s.size());
        for (int x : nums) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            x = lower_bound(s.begin(), s.end(), x) - s.begin() + 1;
            int t = tree.query(x - 1) + 1;
            tree.update(x, t);
        }
        return tree.query(s.size());
    }
};
}

using Solution = method1::Solution;
