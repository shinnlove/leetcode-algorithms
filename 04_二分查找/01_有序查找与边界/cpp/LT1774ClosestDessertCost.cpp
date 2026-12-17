// LeetCode 1774 · 最接近目标价格的甜点成本 / Closest Dessert Cost · Medium
// 配套笔记  ../LT_1774_二分查找_最接近目标价格的甜点成本.md
// 手算样例 1（参数列表 → 参考结果）  [[1,7],[3,4],10] → 10
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1799
// https://leetcode.cn/problems/closest-dessert-cost/
// 枚举子集和 + 排序 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1774.Closest%20Dessert%20Cost/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举子集和 + 排序 + 二分查找
// 基料必选一种，每种配料 $0/1/2$ 份，成本和尽量接近 $target$。配料种数很小，可枚举配料子集和。 把配料复制一份后 DFS 得到所有可达和并排序。枚举基料与一半子集和，在另一半里二分最接近 $target$ 的补齐，并列时取较小成本。
// 时间复杂度 O(n 2^m log {2^m})。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1774.Closest%20Dessert%20Cost/README.md
namespace method1 {
class Solution {
public:
    // 1. 给 inf 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    const int inf = INT_MAX;
    int closestCost(vector<int>& baseCosts, vector<int>& toppingCosts, int target) {
        vector<int> arr;
        function<void(int, int)> dfs = [&](int i, int t) {
            if (i >= toppingCosts.size()) {
                arr.push_back(t);
                return;
            }
            dfs(i + 1, t);
            dfs(i + 1, t + toppingCosts[i]);
        };
        dfs(0, 0);
        // 2. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        sort(arr.begin(), arr.end());
        int d = inf, ans = inf;
        for (int x : baseCosts) {
            for (int y : arr) {
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                int i = lower_bound(arr.begin(), arr.end(), target - x - y) - arr.begin();
                for (int j = i - 1; j < i + 1; ++j) {
                    if (j >= 0 && j < arr.size()) {
                        int t = abs(x + y + arr[j] - target);
                        if (d > t || (d == t && ans > x + y + arr[j])) {
                            d = t;
                            ans = x + y + arr[j];
                        }
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(m * max(max_base, target + max_topping / 2)) ~= O(m * t)，空间 O(max(max_base, target + max_topping / 2)) ~= O(t)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-dessert-cost.cpp
namespace method2 {
// Time:  O(m * max(max_base, target + max_topping / 2)) ~= O(m * t)
// Space: O(max(max_base, target + max_topping / 2)) ~= O(t)

class Solution {
public:
    int closestCost(vector<int>& baseCosts, vector<int>& toppingCosts, int target) {
        static const int MAX_COUNT = 2;

        const auto max_base = *max_element(cbegin(baseCosts), cend(baseCosts));
        const auto max_topping = *max_element(cbegin(toppingCosts), cend(toppingCosts));
        vector<bool> dp(max(max_base, target + max_topping / 2) + 1);
        for (const auto& b : baseCosts) {
            dp[b] = true;
        }
        for (const auto& t : toppingCosts) {
            for (int count = 0; count < MAX_COUNT; ++count) {
                for (int i = size(dp) - 1 - t; i >= 1; --i) {
                    if (dp[i]) {
                        dp[i + t] = true;
                    }
                }
            }
        }
        int result = numeric_limits<int>::max();
        for (int i = 1; i <= size(dp) - 1; ++i) {
            if (!dp[i]) {
                continue;
            }
            if (abs(i - target) < abs(result - target)) {
                result = i;
            }
            // 边界自测  令 i 恰好等于 target，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (i >= target) {
                break;
            }
        }
        return result;
    }
};
}

// 解法 3 · 哈希集合、回溯
// 时间 O(n * 3^m)，空间 O(m * t)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-dessert-cost.cpp
namespace method3 {
class Solution {
public:
    int closestCost(vector<int>& baseCosts, vector<int>& toppingCosts, int target) {
        unordered_map<int, unordered_set<int>> lookup;
        int result = numeric_limits<int>::max();
        for (const auto& b : baseCosts) {
            backtracking(toppingCosts, 0, b, target, &lookup, &result);
        }
        return result;
    }

private:
    void backtracking(const vector<int>& toppingCosts,
                      int i, int cost, int target,
                      unordered_map<int, unordered_set<int>> *lookup,
                      int *result) {

        static const int max_top = 2;
        if (lookup->count(i) && (*lookup)[i].count(cost)) {
            return;
        }
        (*lookup)[i].emplace(cost);
        if (cost >= target || i == size(toppingCosts)) {
            if (pair(abs(cost - target), cost) < pair(abs(*result - target), *result)) {
                *result = cost;
            }
            return;
        }
        for (int j = 0; j <= max_top; ++j) {
            backtracking(toppingCosts, i + 1, cost + j * toppingCosts[i], target, lookup, result);
        }
    }
};
}

using Solution = method1::Solution;
