// LeetCode 3814 · 预算下的最大总容量 / Maximum Capacity Within Budget · Medium
// 配套笔记  ../LT_3814_高级查询数据结构_预算下的最大总容量.md
// 手算样例 1（参数列表 → 参考结果）  [[4,8,5,3],[1,5,2,7],8] → 8
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1608
// https://leetcode.cn/problems/maximum-capacity-within-budget/
// 排序 + 有序集合、优化前：二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3814.Maximum%20Capacity%20Within%20Budget/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/485/b/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 有序集合
// 至多买两台，总成本严格小于 $budget$，求容量和最大。 $n ≤ 10^5$，枚举全部配对过慢。 单价不低于预算的机器永远无法单独购买，可先丢掉。单台最优即剩余中的最大容量。 两台时，将机器按成本排序后，对每个较便宜的 $i$，能与之配对的是成本小于 $budget-cost_i$ 的机器。该右边界随 $i$ 增大而左移。 用有序集合按容量维护当前可行的右侧机器，去掉自身后取最大容量相加。双指针收缩右端，保证对数更新。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为机器的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3814.Maximum%20Capacity%20Within%20Budget/README.md
namespace method1 {
class Solution {
public:
    int maxCapacity(vector<int>& costs, vector<int>& capacity, int budget) {
        vector<pair<int, int>> arr;
        for (int k = 0; k < costs.size(); k++) {
            int a = costs[k], b = capacity[k];
            if (a < budget) {
                arr.emplace_back(a, b);
            }
        }
        if (arr.empty()) {
            return 0;
        }
        // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        multiset<pair<int, int>> remain;
        for (int i = 0; i < arr.size(); i++) {
            remain.insert({arr[i].second, i});
        }
        // 2. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int i = 0, j = arr.size() - 1;
        int ans = prev(remain.end())->first;
        while (i < j) {
            remain.erase(remain.find({arr[i].second, i}));
            while (i < j && arr[i].first + arr[j].first >= budget) {
                remain.erase(remain.find({arr[j].second, j}));
                j--;
            }
            if (!remain.empty()) {
                ans = max(ans, arr[i].second + prev(remain.end())->first);
            }
            i++;
        }
        return ans;
    }
};
}

// 解法 2 · 优化前：二分查找
// 考虑枚举其中一台机器 $i$，那么另一台机器的价格必须严格小于 $budget - costs[i]$。 如果把机器按照价格从小到大排序，那么价格小于 $budget - costs[i]$ 的机器在数组中是连续的，方便处理。我们可以在 $[0,i-1]$ 中二分查找最后一台价格小于 $budget - costs[i]$ 的机器 $j$。在 $[0,i-1]$ 中二分是为了避免选同一台机器。关于二分查找的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 然而，最后一台机器 $j$ 的容量并不是最大的，我们要计算 $[0,j]$ 中的最大容量。 这启发我们维护一个关于机器容量的前缀最大值数组 $preMax$。 具体地，定义 $preMax[j+1]$ 表示 $[0,j]$ 中的最大容量。$preMax[0]=0$ 当作哨兵。
// 时间复杂度：O(nlog n)，其中 n 是 costs 的长度。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/485/b/README.md
namespace method2 {
class Solution {
public:
    int maxCapacity(vector<int>& costs, vector<int>& capacity, int budget) {
        // 把 costs[i] 和 capacity[i] 绑在一起排序
        vector<pair<int, int>> a;
        for (int i = 0; i < costs.size(); i++) {
            if (costs[i] < budget) { // 太贵的机器直接忽略
                a.emplace_back(costs[i], capacity[i]);
            }
        }
        // 先使 a 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(a, {}, &pair<int, int>::first); // 按照价格从小到大排序

        vector<int> pre_max(a.size() + 1);
        int ans = 0;
        for (int i = 0; i < a.size(); i++) {
            auto& [cost, cap] = a[i];
            // 二分第一台价格 >= budget-cost 的机器，下标减一，就是最后一台价格 < budget-cost 的机器
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(a.begin(), a.begin() + i, pair(budget - cost, 0)) - a.begin();
            ans = max(ans, cap + pre_max[j]); // j=0 的情况对应单选一台机器
            pre_max[i + 1] = max(pre_max[i], cap);
        }
        return ans;
    }
};
}

// 解法 3 · 哈希表, 前缀和
// 时间 O(n + b)，空间 O(b)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-capacity-within-budget.cpp
namespace method3 {
// Time:  O(n + b)
// Space: O(b)

// hash table, prefix sum
class Solution {
public:
    int maxCapacity(vector<int>& costs, vector<int>& capacity, int budget) {
        const auto& mid = (budget - 1) / 2;
        vector<int> lookup(budget);
        for (int i = 0; i < size(costs); ++i) {
            if (costs[i] >= budget) {
                continue;
            }
            lookup[costs[i]] = max(lookup[costs[i]], capacity[i]);
        }
        for (int i = 0; i + 1 <= mid; ++i) {
            lookup[i + 1] = max(lookup[i + 1], lookup[i]);
        }
        int result = 0, mx = 0;
        for (int i = 0; i < size(costs); ++i) {
            if (costs[i] > mid) {
                continue;
            }
            // result 是滚动维护的历史最大值。新候选 mx + capacity[i] 不能改进时保留原值。
            result = max(result, mx + capacity[i]);
            mx = max(mx, capacity[i]);
        }
        for (int i = mid + 1; i <= budget - 1; ++i) {
            result = max(result, lookup[i] + lookup[(budget - 1) - i]);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
