// LeetCode 1478 · 安排邮筒 / Allocate Mailboxes · Hard
// 配套笔记  ../LT_1478_动态规划_安排邮筒.md
// 手算样例 1（参数列表 → 参考结果）  [[1,4,8,10,20],3] → 5
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1264
// https://leetcode.cn/problems/allocate-mailboxes/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1478.Allocate%20Mailboxes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// $n≤ 100$ 个房子、 $k$ 个邮筒。一段连续房子放一个邮筒时，最优位置是中位数，代价为两端向内收缩的递推 $g[i][j]=g[i+1][j-1]+houses[j]-houses[i]$（先排序）。 $f[i][j]$ 为前 $i+1$ 栋安排 $j$ 个邮筒的最小代价，枚举上一个邮筒的分界 $p$，加上 $g[p+1][i]$。
// 时间复杂度 O(n^2k)，空间复杂度 O(n^2)。其中 n 为房子的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1478.Allocate%20Mailboxes/README.md
namespace method1 {
class Solution {
public:
    int minDistance(vector<int>& houses, int k) {
        int n = houses.size();
        // 1. 直接重排 houses 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(houses.begin(), houses.end());
        int g[n][n];
        memset(g, 0, sizeof(g));
        for (int i = n - 2; ~i; --i) {
            // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                g[i][j] = g[i + 1][j - 1] + houses[j] - houses[i];
            }
        }
        // 3. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n][k + 1];
        memset(f, 0x3f, sizeof(f));
        for (int i = 0; i < n; ++i) {
            f[i][1] = g[0][i];
            for (int j = 1; j <= k && j <= i + 1; ++j) {
                for (int p = 0; p < i; ++p) {
                    f[i][j] = min(f[i][j], f[p][j - 1] + g[p + 1][i]);
                }
            }
        }
        return f[n - 1][k];
    }
};
}

// 解法 2 · 动态规划、排序、前缀和
// 时间 O(m * n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/allocate-mailboxes.cpp
namespace method2 {
// Time:  O(m * n^2)
// Space: O(n)

class Solution {
public:
    int minDistance(vector<int>& houses, int k) {
        sort(begin(houses), end(houses));
        vector<int> prefix(houses.size() + 1);
        for (int i = 0; i < houses.size(); ++i) {
            prefix[i + 1] = prefix[i] + houses[i];
        }
        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(houses.size());
        for (int j = 0; j < houses.size(); ++j) {
            dp[j] = cost(prefix, 0, j);
        }
        for (int m = 1; m < k; ++m) {
            for (int j = houses.size() - 1; j >= 0; --j) {
                for (int i = m; i <= j; ++i) {
                    // 2. 写入 dp[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[j] = min(dp[j], dp[i - 1] + cost(prefix, i, j));
                }
            }
        }
        return dp.back();
    }

private:
    int cost(const vector<int>& prefix, int i, int j) {
        return (prefix[j + 1] - prefix[(i + j + 1) / 2]) -
               (prefix[(i + j) / 2 + 1] - prefix[i]);
    }
};
}

using Solution = method1::Solution;
