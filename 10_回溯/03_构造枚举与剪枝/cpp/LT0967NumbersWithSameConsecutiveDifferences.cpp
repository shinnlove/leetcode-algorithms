// LeetCode 967 · 连续差相同的数字 / Numbers With Same Consecutive Differences · Medium
// 配套笔记  ../LT_0967_回溯_连续差相同的数字.md
// 手算样例 1（参数列表 → 参考结果）  [3,7] → [181,292,707,818,929]
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1422
// https://leetcode.cn/problems/numbers-with-same-consecutive-differences/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0967.Numbers%20With%20Same%20Consecutive%20Differences/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(x * 10 + last + k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 构造 $n$ 位整数，相邻数位差的绝对值为 $k$。 $n≤ 9$，从最高位 $1..9$ 出发 DFS，下一位为 $last\pm k$（落在 $0..9$ 内）； $k=0$ 时只走一次以免重复。达到 $n$ 位后收入答案。
// 时间复杂度 O(n 2^n／\Sigma／)，空间复杂度 O(2^n)。其中 ／\Sigma／ 表示数字集合，本题中 ／\Sigma／ = 9。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0967.Numbers%20With%20Same%20Consecutive%20Differences/README.md
namespace method1 {
class Solution {
public:
    vector<int> numsSameConsecDiff(int n, int k) {
        vector<int> ans;
        int boundary = pow(10, n - 1);
        auto dfs = [&](this auto&& dfs, int x) {
            if (x >= boundary) {
                ans.push_back(x);
                return;
            }
            int last = x % 10;
            if (last + k < 10) {
                dfs(x * 10 + last + k);
            }
            if (k != 0 && last - k >= 0) {
                dfs(x * 10 + last - k);
            }
        };
        for (int i = 1; i < 10; ++i) {
            dfs(i);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(2^n)，空间 O(2^n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/numbers-with-same-consecutive-differences.cpp
namespace method2 {
// Time:  O(2^n)
// Space: O(2^n)

class Solution {
public:
    vector<int> numsSameConsecDiff(int N, int K) {
        vector<int> curr(10);
        iota(curr.begin(), curr.end(), 0);
        for (int i = 0; i < N - 1; ++i) {
            vector<int> next;
            for (const auto& x : curr) {
                int y = x % 10;
                if (x > 0 && y + K < 10) {
                    next.emplace_back(x * 10 + y + K);
                }
                if (x > 0 && K > 0 && y - K >= 0) {
                    next.emplace_back(x * 10 + y - K);
                }
            }
            curr = move(next);
        }
        return curr;
    }
};
}

using Solution = method1::Solution;
