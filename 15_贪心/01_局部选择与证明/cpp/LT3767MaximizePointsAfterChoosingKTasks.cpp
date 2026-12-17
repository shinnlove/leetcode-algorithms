// LeetCode 3767 · 选择 K 个任务的最大总分数 / Maximize Points After Choosing K Tasks · Medium
// 配套笔记  ../LT_3767_贪心_选择_K_个任务的最大总分数.md
// 手算样例 1（参数列表 → 参考结果）  [[5,2,10],[10,3,8],2] → 22
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1725
// https://leetcode.cn/problems/maximize-points-after-choosing-k-tasks/
// 贪心 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3767.Maximize%20Points%20After%20Choosing%20K%20Tasks/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序
// 至少 $k$ 个任务必须用技巧 $1$，其余可任选。先全部记到技巧 $2$，再按 $technique1-technique2$ 从大到小强制换成技巧 $1$ 共 $k$ 个，之后差额仍为正的也换过去。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是任务的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3767.Maximize%20Points%20After%20Choosing%20K%20Tasks/README.md
namespace method1 {
class Solution {
public:
    long long maxPoints(vector<int>& technique1, vector<int>& technique2, int k) {
        int n = technique1.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);

        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return (technique1[j] - technique2[j]) < (technique1[i] - technique2[i]);
        });

        long long ans = 0;
        for (int x : technique2) {
            // 1. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += x;
        }

        for (int i = 0; i < k; i++) {
            int index = idx[i];
            ans -= technique2[index];
            // 2. 本轮对 ans 的贡献是 technique1[index]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += technique1[index];
        }

        for (int i = k; i < n; i++) {
            int index = idx[i];
            if (technique1[index] >= technique2[index]) {
                ans -= technique2[index];
                ans += technique1[index];
            }
        }

        return ans;
    }
};
}

// 解法 2 · 快速选择, 贪心
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-points-after-choosing-k-tasks.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// quick select, greedy
class Solution {
public:
    long long maxPoints(vector<int>& technique1, vector<int>& technique2, int k) {
        vector<int> idxs(size(technique1));
        iota(begin(idxs), end(idxs), 0);
        nth_element(begin(idxs), begin(idxs) + (k - 1), end(idxs), [&](const auto& a, const auto& b) {
            return technique1[a] - technique2[a] > technique1[b] - technique2[b];
        });
        int64_t result = 0;
        for (int i = 0; i < size(technique1); ++i) {
            result += i < k ? technique1[idxs[i]] : max(technique1[idxs[i]], technique2[idxs[i]]);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
