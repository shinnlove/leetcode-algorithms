// LeetCode 1691 · 堆叠长方体的最大高度 / Maximum Height by Stacking Cuboids  · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #1047
// https://leetcode.cn/problems/maximum-height-by-stacking-cuboids/
// 排序 + 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1691.Maximum%20Height%20by%20Stacking%20Cuboids/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 动态规划
// 可旋转长方体，堆叠要求三维都不超过下方。把每条棱排序成「长 $≤$ 宽 $≤$ 高」后，合法堆叠高度最大，再对长方体整体排序。 $n$ 很小，用 $f[i]$ 表示以 $i$ 为底的最大高度，枚举可放在其上的 $j$（宽、高也不超过），转移 $f[i]=max f[j]+h_i$。 根据题目描述，长方体 $j$ 能够放在长方体 $i$ 上，当且仅当长方体 $j$ 的“长、宽、高”分别小于等于长方体 $i$ 的“长、宽、高”。 本题允许我们旋转长方体，意味着我们可以选择长方体的任意一边作为长方体的“高”。对于任意一种合法的堆叠，如果我们把里面每个长方体都旋转至“长 <= 宽 <= 高”，堆叠仍然是合法的，并且能够保证堆叠的高度最大化。 因此，我们可以把所有长方体的边长进行排序，使得每个长方体满足“长 <= 宽 <= 高”。然后将每个长方体升序排列。 接下来，我们可以使用动态规划的方法求解本题。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为长方体的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1691.Maximum%20Height%20by%20Stacking%20Cuboids/README.md
namespace method1 {
class Solution {
public:
    int maxHeight(vector<vector<int>>& cuboids) {
        for (auto& c : cuboids) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            sort(c.begin(), c.end());
        }
        sort(cuboids.begin(), cuboids.end());
        int n = cuboids.size();
        vector<int> f(n);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (cuboids[j][1] <= cuboids[i][1] && cuboids[j][2] <= cuboids[i][2]) {
                    f[i] = max(f[i], f[j]);
                }
            }
            f[i] += cuboids[i][2];
        }
        return *max_element(f.begin(), f.end());
    }
};
}

// 解法 2 · 动态规划、排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-height-by-stacking-cuboids.cpp
namespace method2 {
// Time:  O(n^2)
// Space: O(n)

class Solution {
public:
    int maxHeight(vector<vector<int>>& cuboids) {
        for (auto& cuboid : cuboids) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            sort(begin(cuboid), end(cuboid));
        }
        cuboids.push_back({0, 0, 0});
        sort(begin(cuboids), end(cuboids));
        vector<int> dp(size(cuboids));
        for (int i = 1; i < size(cuboids); ++i) {
            for (int j = 0; j < i; ++j) {
                if (cuboids[j][0] <= cuboids[i][0] &&
                    cuboids[j][1] <= cuboids[i][1] &&
                    cuboids[j][2] <= cuboids[i][2]) {
                    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    dp[i] = max(dp[i], dp[j] + cuboids[i][2]);
                }
            }
        }
        return *max_element(cbegin(dp), cend(dp));
    }
};
}

using Solution = method1::Solution;
