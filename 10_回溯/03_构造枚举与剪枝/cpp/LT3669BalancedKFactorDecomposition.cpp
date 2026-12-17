// LeetCode 3669 · K 因数分解 / Balanced K-Factor Decomposition · Medium
// 配套笔记  ../LT_3669_回溯_K_因数分解.md
// 手算样例 1（参数列表 → 参考结果）  [100,2] → [10,10]
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1937
// https://leetcode.cn/problems/balanced-k-factor-decomposition/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3669.Balanced%20K-Factor%20Decomposition/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS与位运算
// 以 dfs(k - 1, n, INT_MAX, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 把 $n$ 拆成 $k$ 个正因数之积，使最大数与最小数之差最小。 $k≤ 5$、 $n≤ 10^5$，可预处理每个数的因数表后搜索。 $dfs(i,x,mi,mx)$ 表示还要选 $i$ 个数、当前剩余为 $x$。枚举 $x$ 的因数 $y$ 写入路径，递归 $x/y$。 当 $i=0$ 时用最后的 $x$ 更新极差。记录极差最小的一条路径。因数预筛使每个剩余值的分支为 $O(\sigma(x))$。
// 设 D 为正约数个数、K 为拆分份数。枚举约数并回溯，保守 O(√n+K·D^K) 时间，因数表与搜索路径 O(D+K)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3669.Balanced%20K-Factor%20Decomposition/README.md
namespace method1 {
class Solution {
public:
    static const int MX = 100001;
    static vector<vector<int>> g;

    vector<int> ans;
    vector<int> path;
    int cur;

    vector<int> minDifference(int n, int k) {
        if (g.empty()) {
            g.resize(MX);
            for (int i = 1; i < MX; i++) {
                for (int j = i; j < MX; j += i) {
                    g[j].push_back(i);
                }
            }
        }

        cur = INT_MAX;
        ans.clear();
        path.assign(k, 0);

        dfs(k - 1, n, INT_MAX, 0);
        return ans;
    }

private:
    void dfs(int i, int x, int mi, int mx) {
        if (i == 0) {
            int d = max(mx, x) - min(mi, x);
            if (d < cur) {
                cur = d;
                path[i] = x;
                ans = path;
            }
            return;
        }
        for (int y : g[x]) {
            path[i] = y;
            dfs(i - 1, x / y, min(mi, y), max(mx, y));
        }
    }
};

vector<vector<int>> Solution::g;
}

// 解法 2 · 二分查找、回溯
// 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/balanced-k-factor-decomposition.cpp
namespace method2 {
// Time:  precompute: O(rlogr)
//        runtime:    O(k * (logn)^(k - 1))
// Space: O(rlogr)

// backtracking, number theory
const auto& factors = [](int n) {
    vector<vector<int>> result(n + 1);
    for (int i = 1; i <= n; ++i) {
        for (int j = i; j <= n; j += i) {
            result[j].emplace_back(i);
        }
    }
    return result;
};

const int MAX_N = 1e5;
const auto& FACTORS = factors(MAX_N);
class Solution {
public:
    vector<int> minDifference(int n, int k) {
        vector<int> result, curr;
        function<void (int)> backtracking = [&](int remain) {
            const int start = !empty(curr) ? curr.back() : 1;
            if (size(curr) == k - 1) {
                if (remain >= start) {
                    curr.emplace_back(remain);
                    if (empty(result) || result.back() - result[0] > curr.back() - curr[0]) {
                        result = curr;
                    }
                    // 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                    curr.pop_back();
                }
                return;
            }
            const auto& factors = FACTORS[remain];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            for (auto it = lower_bound(cbegin(factors), cend(factors), start); it != cend(factors); ++it) {
                curr.emplace_back(*it);
                backtracking(remain / *it);
                curr.pop_back();
            }
        };

        backtracking(n);
        return result;
    }
};
}

// 解法 3 · 回溯, 数论
// 时间 O(k * (n^(1/2) * n^(1/4) * n^(1/8) * n^(1/6) + n^(1/2) * n^(1/4) * n^(1/8) + n^(1/2) * n^(1/4) + n^(1/2))) <= O(k^2 * n)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/balanced-k-factor-decomposition.cpp
namespace method3 {
class Solution {
public:
    vector<int> minDifference(int n, int k) {
        vector<int> result, curr;
        function<void (int)> backtracking = [&](int remain) {
            const int start = !empty(curr) ? curr.back() : 1;
            if (size(curr) == k - 1) {
                if (remain >= start) {
                    curr.emplace_back(remain);
                    if (empty(result) || result.back() - result[0] > curr.back() - curr[0]) {
                        result = curr;
                    }
                    // 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                    curr.pop_back();
                }
                return;
            }
            for (int i = 1; i * i <= remain; ++i) {
                if (remain % i) {
                    continue;
                }
                const int j = remain / i;
                if (i >= start) {
                    curr.emplace_back(i);
                    backtracking(j);
                    curr.pop_back();
                }
                if (j == i) {
                    continue;
                }
                if (j >= start) {
                    curr.emplace_back(j);
                    backtracking(i);
                    curr.pop_back();
                }
            }
        };

        backtracking(n);
        return result;
    }
};
}

using Solution = method1::Solution;
