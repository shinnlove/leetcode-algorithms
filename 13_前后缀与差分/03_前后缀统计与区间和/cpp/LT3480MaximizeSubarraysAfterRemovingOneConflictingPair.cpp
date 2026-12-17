// LeetCode 3480 · 删除一个冲突对后最大子数组数目 / Maximize Subarrays After Removing One Conflicting Pair · Hard
// 配套笔记  ../LT_3480_前后缀与差分_删除一个冲突对后最大子数组数目.md
// 手算样例 1（参数列表 → 参考结果）  [4,[[2,3],[1,4]]] → 9
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1459
// https://leetcode.cn/problems/maximize-subarrays-after-removing-one-conflicting-pair/
// 枚举 + 维护最小与次小值、优化前
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3480.Maximize%20Subarrays%20After%20Removing%20One%20Conflicting%20Pair/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/440/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 维护最小与次小值
// 合法子数组不能同时包含任一冲突对的两端。删掉恰好一对后，合法子数组尽量多。 $n$ 与冲突数需线性处理。 不删时，左端 $a$ 的右端不能碰到「 $a$ 及其右侧出现过的最小冲突右端 $b_1$」。贡献为 $b_1-a$。 若删掉造成 $b_1$ 的那对，右端放到次小 $b_2$，多出 $b_2-b_1$。按 $b_1$ 累加这些增量，加上不删时的总和，再取最大增量。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是冲突对的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3480.Maximize%20Subarrays%20After%20Removing%20One%20Conflicting%20Pair/README.md
namespace method1 {
class Solution {
public:
    long long maxSubarrays(int n, vector<vector<int>>& conflictingPairs) {
        vector<vector<int>> g(n + 1);
        for (auto& pair : conflictingPairs) {
            int a = pair[0], b = pair[1];
            if (a > b) {
                swap(a, b);
            }
            g[a].push_back(b);
        }

        vector<long long> cnt(n + 2, 0);
        long long ans = 0, add = 0;
        int b1 = n + 1, b2 = n + 1;

        for (int a = n; a > 0; --a) {
            for (int b : g[a]) {
                if (b < b1) {
                    b2 = b1;
                    b1 = b;
                } else if (b < b2) {
                    b2 = b;
                }
            }
            // 1. 本轮对 ans 的贡献是 b1 - a。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += b1 - a;
            cnt[b1] += b2 - b1;
            // 2. add 是滚动维护的历史最大值。新候选 cnt[b1] 不能改进时保留原值。
            add = max(add, cnt[b1]);
        }

        // 3. 本轮对 ans 的贡献是 add。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += add;
        return ans;
    }
};
}

// 解法 2 · 优化前
// 时间复杂度：O(nlog n)。瓶颈在排序上。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/440/d/README.md
namespace method2 {
class Solution {
public:
    long long maxSubarrays(int n, vector<vector<int>>& conflictingPairs) {
        vector<vector<int>> groups(n + 1);
        for (auto& p : conflictingPairs) {
            int a = p[0], b = p[1];
            if (a > b) {
                swap(a, b);
            }
            groups[a].push_back(b);
        }

        long long ans = 0;
        vector<long long> extra(n + 2);
        vector<int> b = {n + 1, n + 1}; 

        for (int i = n; i > 0; i--) {
            // 维护最小 b 和次小 b
            b.insert(b.end(), groups[i].begin(), groups[i].end());
            // 1. 直接重排 b 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            ranges::sort(b);
            b.resize(2);

            // 2. 本轮对 ans 的贡献是 b[0] - i。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += b[0] - i;
            extra[b[0]] += b[1] - b[0];
        }

        return ans + ranges::max(extra);
    }
};
}

using Solution = method1::Solution;
