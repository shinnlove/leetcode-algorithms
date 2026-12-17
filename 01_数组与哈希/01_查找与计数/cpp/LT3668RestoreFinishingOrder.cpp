// LeetCode 3668 · 重排完成顺序 / Restore Finishing Order · Easy
// 配套笔记  ../LT_3668_数组与哈希_重排完成顺序.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1,2,5,4],[1,3,4]] → [3,1,4]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1767
// https://leetcode.cn/problems/restore-finishing-order/
// 自定义排序、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3668.Restore%20Finishing%20Order/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/465/a/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 自定义排序
// $friends$ 是 $order$ 的子序列，要按完赛顺序输出这些好友。 $n≤ 100$，可建 ID 到名次的映射再排序。 字典 $d[x]=i$ 记录完赛名次，对 $friends$ 按 $d[x]$ 排序。 映射保证比较只依赖名次而非 ID 大小。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 order 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3668.Restore%20Finishing%20Order/README.md
namespace method1 {
class Solution {
public:
    vector<int> recoverOrder(vector<int>& order, vector<int>& friends) {
        int n = order.size();
        vector<int> d(n + 1);
        for (int i = 0; i < n; ++i) {
            d[order[i]] = i;
        }
        sort(friends.begin(), friends.end(), [&](int a, int b) {
            return d[a] < d[b];
        });
        return friends;
    }
};
}

// 解法 2 · 逐项维护状态
// 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/465/a/README.md
namespace method2 {
class Solution {
public:
    vector<int> recoverOrder(vector<int>& order, vector<int>& friends) {
        int n = order.size();
        vector<int8_t> is_friend(n + 1);
        for (int x : friends) {
            is_friend[x] = true;
        }

        vector<int> ans;
        ans.reserve(friends.size()); // 预分配空间
        for (int x : order) {
            if (is_friend[x]) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希表
// 时间 O(n + min(8, n))，空间 O(min(8, n))
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/restore-finishing-order.cpp
namespace method3 {
// Time:  O(n + min(8, n))
// Space: O(min(8, n))

// hash table
class Solution {
public:
    vector<int> recoverOrder(vector<int>& order, vector<int>& friends) {
        unordered_set<int> lookup(cbegin(friends), cend(friends));
        vector<int> result;
        for (const auto& x : order) {
            if (lookup.count(x)) {
                result.emplace_back(x);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
