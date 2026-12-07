// LeetCode 2355 · 你能拿走的最大图书数量 / Maximum Number of Books You Can Take · Hard
// 06_栈与队列 / 02_单调栈与队列 · 全局 #1808
// https://leetcode.cn/problems/maximum-number-of-books-you-can-take/
// 单调栈 + 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2355.Maximum%20Number%20of%20Books%20You%20Can%20Take/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈 + 动态规划
// 从连续书架取书，且往左每层至少少一本。枚举右端后若再暴力找断裂点，总复杂度过高。 令 $nums[i]=books[i]-i$，断裂发生在左侧第一个更小的 $nums[j]$。单调栈预处理 $left[i]$，再以 $dp[i]$ 表示以 $i$ 为右端的最大取书量：中间一段是等差数列，左侧接上 $dp[j]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2355.Maximum%20Number%20of%20Books%20You%20Can%20Take/README.md
namespace method1 {
using ll = long long;

class Solution {
public:
    long long maximumBooks(vector<int>& books) {
        int n = books.size();
        vector<int> nums(n);
        for (int i = 0; i < n; ++i) nums[i] = books[i] - i;
        vector<int> left(n, -1);
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            while (!stk.empty() && nums[stk.top()] >= nums[i]) stk.pop();
            if (!stk.empty()) left[i] = stk.top();
            stk.push(i);
        }
        vector<ll> dp(n);
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[0] = books[0];
        ll ans = 0;
        for (int i = 0; i < n; ++i) {
            int v = books[i];
            int j = left[i];
            int cnt = min(v, i - j);
            int u = v - cnt + 1;
            ll s = 1ll * (u + v) * cnt / 2;
            dp[i] = s + (j == -1 ? 0 : dp[j]);
            ans = max(ans, dp[i]);
        }
        return ans;
    }
};
}

// 解法 2 · 单调栈
// 完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-books-you-can-take.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// mono stack
class Solution {
public:
    long long maximumBooks(vector<int>& books) {
        const auto& count = [](const auto& right, const auto& l) {
            const auto left = max(right - l + 1, static_cast<int64_t>(0));
            return (left + right) * (right - left + 1) / 2;
        };

        int64_t result = 0;
        vector<int64_t> stk = {-1};
        for (int64_t i = 0, curr = 0; i < size(books); ++i) {
            while (stk.back() != -1 && books[stk.back()] >= books[i] - (i - stk.back())) {
                const int j = stk.back(); stk.pop_back();
                curr -= count(books[j], j - stk.back());
            }
            curr += count(books[i], i - stk.back());
            stk.emplace_back(i);
            result = max(result, curr);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
