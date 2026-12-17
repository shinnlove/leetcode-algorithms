// LeetCode 354 · 俄罗斯套娃信封问题 / Russian Doll Envelopes · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #285
// https://leetcode.cn/problems/russian-doll-envelopes/
// 贪心 + 二分查找、动态规划 (自顶向下)、动态规划 (自底向上)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0354.Russian%20Doll%20Envelopes/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/russian-doll-envelopes.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 二分查找
// 套娃信封须宽高都严格更大，求最多层数。二维 LIS 若 $O(n^2)$， $n$ 达 $10^5$ 不可行。宽递增后，高上的 LIS 即答案；同宽须避免套自己。 按宽升序、同宽按高降序排序，再对高做贪心 LIS：大于末尾则追加，否则二分替换。同宽的高降序保证至多选一个。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0354.Russian%20Doll%20Envelopes/README.md
namespace method1 {
class Solution {
public:
    int maxEnvelopes(vector<vector<int>>& envelopes) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(envelopes.begin(), envelopes.end(), [](const auto& e1, const auto& e2) {
            return e1[0] < e2[0] || (e1[0] == e2[0] && e1[1] > e2[1]);
        });
        int n = envelopes.size();
        vector<int> d{envelopes[0][1]};
        for (int i = 1; i < n; ++i) {
            int x = envelopes[i][1];
            if (x > d[d.size() - 1])
                d.push_back(x);
            else {
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                int idx = lower_bound(d.begin(), d.end(), x) - d.begin();
                if (idx == d.size()) idx = 0;
                d[idx] = x;
            }
        }
        return d.size();
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// This problem is essentially finding the longest chain of envelopes where each envelope strictly contains the previous one. If we sort envelopes by width, we only need to find the longest increasing subsequence (`LIS`) of heights. The trick is to sort by width ascending, but when widths are equal, sort by height descending. This prevents envelopes with the same width from being part of the same chain, since we need strictly …
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/russian-doll-envelopes.md
namespace method2 {
class Solution {
    vector<int> nums, memo;
    int n;

    int dfs(int i) {
        if (memo[i] != -1) return memo[i];
        int lis = 1;
        for (int j = i + 1; j < n; j++) {
            if (nums[i] < nums[j]) {
                lis = max(lis, 1 + dfs(j));
            }
        }
        return memo[i] = lis;
    }

public:
    int maxEnvelopes(vector<vector<int>>& envelopes) {
        n = envelopes.size();
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(envelopes.begin(), envelopes.end(), [](auto &a, auto &b) {
            if (a[0] != b[0]) return a[0] < b[0];
            return a[1] > b[1];
        });
        nums.resize(n);
        for (int i = 0; i < n; i++) nums[i] = envelopes[i][1];
        memo.assign(n, -1);

        int result = 0;
        for (int i = 0; i < n; i++) {
            result = max(result, dfs(i));
        }
        return result;
    }
};
}

// 解法 3 · 动态规划 (自底向上)
// Instead of using recursion, we can build the solution iteratively from right to left. For each position, we compute the length of the longest increasing subsequence starting from that position by looking at all valid successors. This bottom-up approach avoids the overhead of recursion and explicitly fills a `DP` table.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/russian-doll-envelopes.md
namespace method3 {
class Solution {
public:
    int maxEnvelopes(vector<vector<int>>& envelopes) {
        int n = envelopes.size();
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(envelopes.begin(), envelopes.end(),
             [](const vector<int>& a, const vector<int>& b) {
                 if (a[0] != b[0]) return a[0] < b[0];
                 return a[1] > b[1];
             });
        vector<int> heights(n);
        for (int i = 0; i < n; ++i) heights[i] = envelopes[i][1];
        vector<int> LIS(n, 1);
        int ans = 0;
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (heights[i] < heights[j]) {
                    LIS[i] = max(LIS[i], 1 + LIS[j]);
                }
            }
            ans = max(ans, LIS[i]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
