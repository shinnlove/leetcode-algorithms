// LeetCode 1782 · 统计点对的数目 / Count Pairs Of Nodes · Hard
// 04_二分查找 / 01_有序查找与边界 · 全局 #1959
// https://leetcode.cn/problems/count-pairs-of-nodes/
// 哈希表 + 排序 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1782.Count%20Pairs%20Of%20Nodes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序 + 二分查找
// 点对 $(a,b)$ 的「关联边数」为 $\deg(a)+\deg(b)$ 减去 $a,b$ 之间的重边。询问多， $n$ 中等，不能对每个询问枚举全部点对。 度数排序后，对每个 $a$ 二分有多少 $b$ 满足 $\deg(a)+\deg(b)>q$。再减去那些「度数和够大但去掉重边后不够」的点对。
// 时间复杂度 O(q(n log n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是点数和边数，而 q 是查询数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1782.Count%20Pairs%20Of%20Nodes/README.md
namespace method1 {
class Solution {
public:
    vector<int> countPairs(int n, vector<vector<int>>& edges, vector<int>& queries) {
        vector<int> cnt(n);
        unordered_map<int, int> g;
        for (auto& e : edges) {
            int a = e[0] - 1, b = e[1] - 1;
            ++cnt[a];
            ++cnt[b];
            int k = min(a, b) * n + max(a, b);
            ++g[k];
        }
        vector<int> s = cnt;
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(s.begin(), s.end());
        vector<int> ans(queries.size());
        for (int i = 0; i < queries.size(); ++i) {
            int t = queries[i];
            for (int j = 0; j < n; ++j) {
                int x = s[j];
                // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                int k = upper_bound(s.begin() + j + 1, s.end(), t - x) - s.begin();
                ans[i] += n - k;
            }
            for (auto& [k, v] : g) {
                int a = k / n, b = k % n;
                if (cnt[a] + cnt[b] > t && cnt[a] + cnt[b] - v <= t) {
                    --ans[i];
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · pure 计数 solution
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n + e + q)，空间 O(n + e)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-pairs-of-nodes.cpp
namespace method2 {
// Time:  O(n + e + q)
// Space: O(n + e)

// pure counting solution
class Solution {
public:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };

public:
    vector<int> countPairs(int n, vector<vector<int>>& edges, vector<int>& queries) {
        vector<int> degree(n + 1);
        unordered_map<pair<int, int>, int, PairHash<int>> shared;
        for (const auto& edge : edges) {
            ++degree[edge[0]];
            ++degree[edge[1]];
            ++shared[pair(min(edge[0], edge[1]), max(edge[0], edge[1]))];
        }
        vector<int> cnt(2 * (*max_element(cbegin(degree) + 1, cend(degree)) + 1));
        unordered_map<int, int> count;
        for (int i = 1; i < size(degree); ++i) {
            ++count[degree[i]];
        }
        for (const auto& [i, count1] : count) {
            for (const auto& [j, count2] : count) {
                if (i < j) {
                    cnt[i + j] += count1 * count2;
                } else if (i == j) {
                    cnt[i + j] += count1 * (count1 - 1) / 2;
                }
            }
        }
        for (const auto& [pair, shared_degree] : shared) {
            const auto& [i, j] = pair;
            --cnt[degree[i] + degree[j]];
            ++cnt[degree[i] + degree[j] - shared_degree];
        }
        for (int i = size(cnt) - 2; i >= 0; --i) {
            cnt[i] += cnt[i + 1];
        }
        vector<int> result;
        for (const auto& q : queries) {
            result.emplace_back(q + 1 < size(cnt) ? cnt[q + 1] : 0);
        }
        return result;
    }
};
}

// 解法 3 · 双指针 solution
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(nlogn + q * (n + e))，空间 O(n + e)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-pairs-of-nodes.cpp
namespace method3 {
class Solution {
public:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };

public:
    vector<int> countPairs(int n, vector<vector<int>>& edges, vector<int>& queries) {
        vector<int> degree(n + 1);
        unordered_map<pair<int, int>, int, PairHash<int>> shared;
        for (const auto& edge : edges) {
            ++degree[edge[0]];
            ++degree[edge[1]];
            ++shared[pair(min(edge[0], edge[1]), max(edge[0], edge[1]))];
        }
        vector<int> sorted_degree(degree);
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(sorted_degree), end(sorted_degree));
        vector<int> result;
        for (const auto& q : queries) {
            int left = 1, right = n;
            int cnt = 0;
            while (left <= right) {
                if (q < sorted_degree[left] + sorted_degree[right]) {
                    cnt += right - left;
                    --right;
                } else {
                    ++left;
                }
            }
            for (const auto& [pair, shared_degree] : shared) {
                const auto& [i, j] = pair;
                if (degree[i] + degree[j] - shared_degree <= q && q < degree[i] + degree[j]) {
                    --cnt;
                }
            }
            result.emplace_back(cnt);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
