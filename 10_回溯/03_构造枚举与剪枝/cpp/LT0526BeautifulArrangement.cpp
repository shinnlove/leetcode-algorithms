// LeetCode 526 · 优美的排列 / Beautiful Arrangement · Medium
// 配套笔记  ../LT_0526_回溯_优美的排列.md
// 手算样例 1（参数列表 → 参考结果）  [2] → 2
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1048
// https://leetcode.cn/problems/beautiful-arrangement/
// 回溯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0526.Beautiful%20Arrangement/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 回溯
// 以 dfs(1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 当前位置i只能选择满足i%v==0或v%i==0的未用数。回溯版本预计算可选值；位掩码DP用已用数字集合表示状态，下一位置由位数确定。 按位置枚举还能放的数字，满足整除条件则继续搜索。
// 回溯保守O(n·n!+n²)时间，预计算匹配表O(n²)、递归O(n)；位掩码DP时间O(n·2^n)、空间O(2^n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0526.Beautiful%20Arrangement/README.md
namespace method1 {
class Solution {
public:
    int n;
    int ans;
    vector<bool> vis;
    unordered_map<int, vector<int>> match;

    int countArrangement(int n) {
        this->n = n;
        this->ans = 0;
        vis.resize(n + 1);
        for (int i = 1; i <= n; ++i)
            for (int j = 1; j <= n; ++j)
                if (i % j == 0 || j % i == 0)
                    match[i].push_back(j);
        dfs(1);
        return ans;
    }

    void dfs(int i) {
        if (i == n + 1) {
            ++ans;
            return;
        }
        for (int j : match[i]) {
            if (!vis[j]) {
                // 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                vis[j] = true;
                dfs(i + 1);
                vis[j] = false;
            }
        }
    }
};
}

// 解法 2 · 状态递推
// 时间 O(n!)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/beautiful-arrangement.cpp
namespace method2 {
// Time:  O(n!)
// Space: O(n)

class Solution {
public:
    int countArrangement(int N) {
        vector<int> arrangement(N);
        iota(arrangement.begin(), arrangement.end(), 1);
        return countArrangementHelper(N, &arrangement);
    }

private:
    int countArrangementHelper(int n, vector<int> *arrangement) {
        // 边界自测  令 n 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if (n <= 0) {
            return 1;
        }
        int count = 0;
        for (int i = 0; i < n; ++i) {
            if ((*arrangement)[i] % n == 0 || n % (*arrangement)[i] == 0) {
                swap((*arrangement)[i], (*arrangement)[n - 1]);
                count += countArrangementHelper(n - 1, arrangement);
                swap((*arrangement)[i], (*arrangement)[n - 1]);
            }
        }
        return count;
    }
};
}

using Solution = method1::Solution;
