// LeetCode 2070 · 每一个查询的最大美丽值 / Most Beautiful Item for Each Query · Medium
// 配套笔记  ../LT_2070_高级查询数据结构_每一个查询的最大美丽值.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,2],[2,4],[5,6],[3,5]],[1,2,3,4,5,6]] → [2,4,5,5,6,6]
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1538
// https://leetcode.cn/problems/most-beautiful-item-for-each-query/
// 排序 + 离线查询、排序 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 离线查询
// 每个查询要价格 $≤ q$ 的最大美丽值。 $n,m ≤ 10^5$，在线对每个 $q$ 扫描物品不可行。离线后查询与物品都按价格升序，指针只向前。 扫到价格不超过当前 $q$ 的物品时更新美丽最大值，写入对应下标。排序决定复杂度。
// 时间复杂度 O(n log n + m log m)，空间复杂度 O(log n + m)。其中 n 和 m 分别为物品数组和查询数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
namespace method1 {
class Solution {
public:
    vector<int> maximumBeauty(vector<vector<int>>& items, vector<int>& queries) {
        // 1. 直接重排 items 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(items.begin(), items.end());
        int n = items.size();
        int m = queries.size();
        vector<int> idx(m);
        iota(idx.begin(), idx.end(), 0);
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return queries[i] < queries[j];
        });
        int mx = 0, i = 0;
        vector<int> ans(m);
        for (int j : idx) {
            while (i < n && items[i][0] <= queries[j]) {
                // 2. mx 是滚动维护的历史最大值。新候选 items[i][1] 不能改进时保留原值。
                mx = max(mx, items[i][1]);
                ++i;
            }
            ans[j] = mx;
        }
        return ans;
    }
};
}

// 解法 2 · 排序 + 二分查找
// 方法一打乱查询顺序。若需在线回答，可在物品按价格排序后预处理「不超过该价的最大美丽」，再对每个 $q$ 二分。 `mx` 数组单调，`bisect_right` 找到最后一个可买下标。
// 时间复杂度 O((m + n) log n)，空间复杂度 O(n)。其中 n 和 m 分别为物品数组和查询数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
namespace method2 {
class Solution {
public:
    vector<int> maximumBeauty(vector<vector<int>>& items, vector<int>& queries) {
        // 先使 items 有序，后面的二分才能根据中点判断整侧元素。
        sort(items.begin(), items.end());
        int n = items.size();
        int m = queries.size();
        vector<int> prices(n, items[0][0]);
        for (int i = 1; i < n; ++i) {
            prices[i] = items[i][0];
            items[i][1] = max(items[i - 1][1], items[i][1]);
        }
        vector<int> ans;
        for (int q : queries) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            int j = upper_bound(prices.begin(), prices.end(), q) - prices.begin() - 1;
            ans.push_back(j < 0 ? 0 : items[j][1]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
