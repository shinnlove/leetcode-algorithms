// LeetCode 1488 · 避免洪水泛滥 / Avoid Flood in The City · Medium
// 配套笔记  ../LT_1488_二分查找_避免洪水泛滥.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [-1,-1,-1,-1]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #664
// https://leetcode.cn/problems/avoid-flood-in-the-city/
// 贪心 + 二分查找、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1488.Avoid%20Flood%20in%20The%20City/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/194/c/1488.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 二分查找
// $n≤ 10^5$，同一湖泊第二次下雨前必须抽干，否则洪水。晴天应留给「最近将再次下雨且尚未抽干」的湖，且抽干日必须在上次下雨之后。 有序集合保存晴天下标，哈希表记下每湖上次下雨日。再次下雨时在晴天中二分出第一次晚于该日的空档；没有则失败。未使用的晴天填 $1$。 我们将所有晴天都存入 $sunny$ 数组或者有序集合中，使用哈希表 $rainy$ 记录每个湖泊最近一次下雨的日期。初始化答案数组 $ans$ 每个元素为 $-1$。 接下来，我们遍历 $rains$ 数组。对于每个下雨的日期 $i$，如果 $rainy[rains[i]]$ 存在，说明该湖泊在之前下过雨，那么我们需要找到 $sunny$ 数组中第一个大于 $rainy[rains[i]]$ 的日期，将其替换为下雨的日期，否则说明无法阻止洪水，返回空数组。对于没下雨的日期 $i$，我们将 $i$ 存入 $sunny$ 数组中，并且将 $ans[i]$ 置为 $1$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为 rains 数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1488.Avoid%20Flood%20in%20The%20City/README.md
namespace method1 {
class Solution {
public:
    vector<int> avoidFlood(vector<int>& rains) {
        int n = rains.size();
        vector<int> ans(n, -1);
        set<int> sunny;
        unordered_map<int, int> rainy;
        for (int i = 0; i < n; ++i) {
            int v = rains[i];
            if (v) {
                if (rainy.count(v)) {
                    // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                    auto it = sunny.upper_bound(rainy[v]);
                    if (it == sunny.end()) {
                        return {};
                    }
                    ans[*it] = v;
                    sunny.erase(it);
                }
                rainy[v] = i;
            } else {
                sunny.insert(i);
                ans[i] = 1;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $rains$ 的长度。 - 空间复杂度：$O(n)$。 删除 $i$ 时，用并查集把 $i$ 指向 $i+1$（或者 $\text{find}(i+1)$）。 例如删除 $2$，那么并查集中 $2\to 3$。 然后删除 $3$，那么并查集中 $2\to 3\to 4$。 查找 $≥ 2$ 的最小的未被删除的天，顺着并查集中的 $2$，可以找到 $4$，即为 $≥ 2$ 的最小的未被删除的天。 对于 $rains[i]>0$ 的天，直接把 $i$ 删除。 注：关于并查集的完整模板，见 数据结构题单。
// 有序集合保存空闲日，增删或查找后继每次 O(log n)。总 O(n log n)，辅助 O(n)。基于分块有序容器的实际代价依赖其实现。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/194/c/1488.md
namespace method2 {
class Solution {
    vector<int> fa;

    int find(int x) {
        if (fa[x] != x) {
            // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            fa[x] = find(fa[x]);
        }
        return fa[x];
    }

public:
    vector<int> avoidFlood(vector<int>& rains) {
        int n = rains.size();
        fa.resize(n + 1);
        ranges::iota(fa, 0); // 并查集初始化

        vector<int> ans(n, -1);
        unordered_map<int, int> full_day; // lake -> 装满日
        for (int i = 0; i < n; i++) {
            int lake = rains[i];
            if (lake == 0) {
                ans[i] = 1; // 先随便选一个湖抽干
                continue;
            }
            if (full_day.count(lake)) {
                int j = full_day[lake];
                // 必须在 j 之后，i 之前把 lake 抽干
                // 选一个最早的未被使用的抽水日，如果选晚的，可能会导致其他湖没有可用的抽水日
                int dry_day = find(j + 1);
                if (dry_day >= i) {
                    return {}; // 无法阻止洪水
                }
                ans[dry_day] = lake;
                fa[dry_day] = find(dry_day + 1); // 删除 dry_day
            }
            fa[i] = i + 1; // 删除 i
            full_day[lake] = i; // 插入或更新装满日
        }
        return ans;
    }
};
}

// 解法 3 · 堆、哈希计数
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/avoid-flood-in-the-city.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    vector<int> avoidFlood(vector<int>& rains) {
        unordered_map<int, vector<int>> lookup;
        for (int i = rains.size() - 1; i >= 0; --i) {
            lookup[rains[i]].emplace_back(i);
        }
        vector<int> result;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> min_heap;
        for (int i = 0; i < rains.size(); ++i) {
            if (rains[i]) {
                if (lookup[rains[i]].size() >= 2) {
                    lookup[rains[i]].pop_back();
                    min_heap.emplace(lookup[rains[i]].back());
                }
                result.emplace_back(-1);
            } else if (!min_heap.empty()) {
                int j = min_heap.top(); min_heap.pop();
                if (j < i) {
                    return {};
                }
                result.emplace_back(rains[j]);
            } else {
                result.emplace_back(1);
            }
        }
        return min_heap.empty() ? result : vector<int>();
    }
};
}

using Solution = method1::Solution;
