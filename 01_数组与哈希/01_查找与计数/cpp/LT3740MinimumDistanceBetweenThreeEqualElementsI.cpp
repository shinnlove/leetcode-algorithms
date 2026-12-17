// LeetCode 3740 · 三个相等元素之间的最小距离 I / Minimum Distance Between Three Equal Elements I · Easy
// 配套笔记  ../LT_3740_数组与哈希_三个相等元素之间的最小距离_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,1,1,3]] → 6
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1835
// https://leetcode.cn/problems/minimum-distance-between-three-equal-elements-i/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3740.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 三元组距离在下标有序时等于 $2(k-i)$，因此同一值的最优三元组必是下标列表中相邻的三个。按值收集下标后，对每条长度至少为 $3$ 的列表滑动窗口即可； $n≤ 100$ 足够。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3740.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20I/README.md
namespace method1 {
class Solution {
public:
    int minimumDistance(vector<int>& nums) {
        int n = nums.size();
        unordered_map<int, vector<int>> g;
        for (int i = 0; i < n; ++i) {
            g[nums[i]].push_back(i);
        }
        const int inf = 1 << 30;
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = inf;
        for (auto& [_, ls] : g) {
            int m = ls.size();
            for (int h = 0; h < m - 2; ++h) {
                int i = ls[h];
                int k = ls[h + 2];
                int t = (k - i) * 2;
                // 2. ans 是滚动维护的历史最小值。新候选 t 不能改进时保留原值。
                ans = min(ans, t);
            }
        }
        return ans == inf ? -1 : ans;
    }
};
}

// 解法 2 · 哈希表, 滑动窗口
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-distance-between-three-equal-elements-i.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// hash table, sliding window
class Solution {
public:
    int minimumDistance(vector<int>& nums) {
        static const int INF = numeric_limits<int>::max();

        int result = INF;
        unordered_map<int, vector<int>> lookup;
        for (int i = 0; i < size(nums); ++i) {
            lookup[nums[i]].emplace_back(i);
            if (size(lookup[nums[i]]) < 3) {
                continue;
            }
            result = min(result, 2 * (i - lookup[nums[i]][size(lookup[nums[i]]) - 3]));  // k, j, i = lookup[x][:-3], (i-j)+(j-k)+(i-k) = 2*(i-k)
        }
        return result != INF ? result : -1;
    }
};
}

using Solution = method1::Solution;
