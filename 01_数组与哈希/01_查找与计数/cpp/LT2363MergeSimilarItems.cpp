// LeetCode 2363 · 合并相似的物品 / Merge Similar Items · Easy
// 配套笔记  ../LT_2363_数组与哈希_合并相似的物品.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1],[4,5],[3,8]],[[3,1],[1,5]]] → [[1,6],[3,9],[4,5]]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1992
// https://leetcode.cn/problems/merge-similar-items/
// 哈希表或数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2363.Merge%20Similar%20Items/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表或数组
// 两份清单按价值合并重量。价值范围与长度均不超过 $1000$，哈希累计后排序即可。 遍历两份 $(value,weight)$ 累加到计数器，再按价值升序输出键值对。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是 items1 和 items2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2363.Merge%20Similar%20Items/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> mergeSimilarItems(vector<vector<int>>& items1, vector<vector<int>>& items2) {
        int cnt[1010]{};
        for (auto& x : items1) {
            cnt[x[0]] += x[1];
        }
        for (auto& x : items2) {
            cnt[x[0]] += x[1];
        }
        vector<vector<int>> ans;
        for (int i = 0; i < 1010; ++i) {
            if (cnt[i]) {
                ans.push_back({i, cnt[i]});
            }
        }
        return ans;
    }
};
}

// 解法 2 · 频数表, 排序
// 时间 O((m + n) * log(m + n))，空间 O(m + n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/merge-similar-items.cpp
namespace method2 {
// Time:  O((m + n) * log(m + n))
// Space: O(m + n)

// freq table, sort
class Solution {
public:
    vector<vector<int>> mergeSimilarItems(vector<vector<int>>& items1, vector<vector<int>>& items2) {
        unordered_map<int, int> cnt;
        for (const auto& x : items1) {
            cnt[x[0]] += x[1];
        }
        for (const auto& x : items2) {
            cnt[x[0]] += x[1];
        }
        vector<vector<int>> result;
        for (const auto& [k, v] : cnt) {
            result.push_back({k, v});
        }
        sort(begin(result), end(result));
        return result;
    }
};
}

using Solution = method1::Solution;
