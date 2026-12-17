// LeetCode 1569 · 将子数组重新排列得到同一个二叉搜索树的方案数 / Number of Ways to Reorder Array to Get Same BST · Hard
// 配套笔记  ../LT_1569_二叉树与多叉树_将子数组重新排列得到同一个二叉搜索树的方案数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → 1
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1983
// https://leetcode.cn/problems/number-of-ways-to-reorder-array-to-get-same-bst/
// 组合计数 + 递归、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1569.Number%20of%20Ways%20to%20Reorder%20Array%20to%20Get%20Same%20BST/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/204/d/1569.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 组合计数 + 递归
// 以 dfs(left) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 统计能建出与 $nums$ 相同 BST 的重排个数（不含原序列本身）。 $n≤ 1000$，枚举排列不可行。BST 的根必须是序列首位，左右子树元素集合由大小关系唯一确定，内部次序可递归计数。 左右子树的相对顺序可任意交错，方案数为 $C_{m+n}^{m}$ 乘上两侧各自的方案数。预处理组合数后递归求解，最后减一去掉原序列。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1569.Number%20of%20Ways%20to%20Reorder%20Array%20to%20Get%20Same%20BST/README.md
namespace method1 {
class Solution {
public:
    int numOfWays(vector<int>& nums) {
        int n = nums.size();
        const int mod = 1e9 + 7;
        int c[n][n];
        memset(c, 0, sizeof(c));
        c[0][0] = 1;
        for (int i = 1; i < n; ++i) {
            c[i][0] = 1;
            for (int j = 1; j <= i; ++j) {
                c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % mod;
            }
        }
        function<int(vector<int>)> dfs = [&](vector<int> nums) -> int {
            if (nums.size() < 2) {
                return 1;
            }
            vector<int> left, right;
            for (int& x : nums) {
                if (x < nums[0]) {
                    left.push_back(x);
                } else if (x > nums[0]) {
                    right.push_back(x);
                }
            }
            int m = left.size(), n = right.size();
            int a = dfs(left), b = dfs(right);
            return c[m + n][m] * 1ll * a % mod * b % mod;
        };
        return (dfs(nums) - 1 + mod) % mod;
    }
};
}

// 解法 2 · 状态递推
// 前置题目：1916. 统计为蚁群构筑房间的不同顺序，我的题解。 本题要计算 $nums$ 的合法排列个数。根据 1916 题的结论，求出每棵子树的大小 $size[i]$，那么答案为 $$ \dfrac{n!}{\prod\limits_{i=0}^{n-1} size[i]} - 1 $$ 减一是因为本题必须重排 $nums$，不能不变。 如何求出每棵子树的大小？ 为方便描述，下文用节点值作为节点的编号。设节点 $x$ 的左儿子是节点 $\ell$。考察满足 $\ell<v<x$ 的节点 $v$： - 由于 $v<x$，所以 $v$ 在 $x$ 的左子树中。 - 由于 $v>\ell$，所以 $v$ 在 $\ell$ 的右子树中。 因此，$\ell$ 的右子树恰好包含了 $(\ell,x)$ 中的每个整数（注意本题 $nums$ 是排列）。 $nums$ 是插入节点的顺序，父节点一定出现在子节点的前面。
// 时间复杂度：O(n+log M)，其中 n 是 nums 的长度，M=10^9+7。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/204/d/1569.md
namespace method2 {
class Solution {
    static constexpr int MOD = 1'000'000'007;

    long long qpow(long long x, int n) {
        long long res = 1;
        for (; n; n /= 2) {
            if (n % 2) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
        }
        return res;
    }

public:
    int numOfWays(vector<int>& nums) {
        // 0 和 n+1 作为哨兵节点
        int n = nums.size();
        vector<int> prev(n + 2); // 双向链表的前驱
        vector<int> next(n + 2); // 双向链表的后继
        vector<int> size(n + 2); // 子树大小（节点个数）
        for (int i = 0; i < n + 2; i++) {
            prev[i] = i - 1;
            next[i] = i + 1;
        }
        long long fac = 1, prod = 1; // 分子分母

        // 自底向上，计算每棵子树的大小
        for (int i = n - 1; i >= 0; i--) {
            fac = fac * (i + 1) % MOD;

            int x = nums[i];
            size[x] = 1;

            // x 左右两侧最近的未被删除节点，即为 x 的左右儿子
            int left = prev[x];
            if (size[left] > 0) {
                // 加上左子树的大小
                size[x] += size[left];
                // 删除 left：在 left 的前一个节点与 x 之间建立双向链接
                int pl = prev[left];
                prev[x] = pl;
                next[pl] = x;
            }

            int right = next[x];
            if (size[right] > 0) {
                // 加上右子树的大小
                size[x] += size[right];
                // 删除 right：在 right 的下一个节点与 x 之间建立双向链接
                int nr = next[right];
                prev[nr] = x;
                next[x] = nr;
            }

            prod = prod * size[x] % MOD;
        }

        return (fac * qpow(prod, MOD - 2) - 1 + MOD) % MOD; // +MOD 保证结果非负
    }
};
}

// 解法 3 · 动态规划、栈
// 时间 O(n^2)，空间 O(n^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-ways-to-reorder-array-to-get-same-bst.cpp
namespace method3 {
// Time:  O(n^2)
// Space: O(n^2)

static vector<vector<int>> dp;

class Solution {
public:
    int numOfWays(vector<int>& nums) {
        static const int MAX_N = 1000;
        if (dp.empty()) {
            dp = vector<vector<int>>(MAX_N, vector<int>(MAX_N));
            for (int i = 0; i < dp.size(); ++i) {
                dp[i][0] = 1;
                for (int j = 1; j <= i; ++j) {
                    dp[i][j] = (dp[i - 1][j - 1] + dp[i - 1][j]) % MOD;
                }
            }
        }

        return ((iter_dfs(nums) - 1) % MOD + MOD) % MOD;
    }

private:
    int iter_dfs(const vector<int>& nums) {
        using RET = int;
        RET result = 0;
        vector<tuple<int, shared_ptr<vector<int>>, shared_ptr<RET>, shared_ptr<RET>, RET *>> stk;
        stk.emplace_back(1, make_shared<vector<int>>(cbegin(nums), cend(nums)), nullptr, nullptr, &result);
        while (!stk.empty()) {
            auto [step, nums, ret1, ret2, ret] = stk.back(); stk.pop_back();
            if (step == 1) {
                if (nums->size() <= 2) {
                    *ret = 1;
                    continue;
                }
                auto left = make_shared<vector<int>>(), right = make_shared<vector<int>>();
                for (int i = 1; i < nums->size(); ++i) {
                    if ((*nums)[i] < (*nums)[0]) {
                        left->emplace_back((*nums)[i]);
                    } else {
                        right->emplace_back((*nums)[i]);
                    }
                }
                auto ret1 = make_shared<RET>(), ret2 = make_shared<RET>();
                *ret = dp[left->size() + right->size()][left->size()];
                stk.emplace_back(2, nullptr, ret1, ret2, ret);
                stk.emplace_back(1, right, nullptr, nullptr, ret2.get());
                stk.emplace_back(1, left, nullptr, nullptr, ret1.get());
            } else if (step == 2) {
                *ret = int64_t(*ret) * (*ret1) % MOD;
                *ret = int64_t(*ret) * (*ret2) % MOD;
            }
        }
        return result;
    }

    static const int MOD = 1e9 + 7;
};
}

using Solution = method1::Solution;
