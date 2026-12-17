// LeetCode 2462 · 雇佣 K 位工人的总代价 / Total Cost to Hire K Workers · Medium
// 配套笔记  ../LT_2462_堆与TopK_雇佣_K_位工人的总代价.md
// 手算样例 1（参数列表 → 参考结果）  [[17,12,10,2,7,2,11,20,8],3,4] → 11
// 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
// 09_堆与TopK / 02_多路归并与调度 · 全局 #1016
// https://leetcode.cn/problems/total-cost-to-hire-k-workers/
// 优先队列（小根堆）、堆, 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2462.Total%20Cost%20to%20Hire%20K%20Workers/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-cost-to-hire-k-workers.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（小根堆）
// 每次从两端各 $candidates$ 人中选最便宜者，共 $k$ 次， $n ≤ 10^5$。若两端覆盖整段，直接取全局最小的 $k$ 个。 否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。 我们首先判断 $candidates × 2$ 是否大于等于 $n$，如果是，我们直接返回前 $k$ 个最小的工人的代价之和。 否则，我们使用一个小根堆 $pq$ 来维护前 $candidates$ 个工人和后 $candidates$ 个工人的代价。 我们首先将前 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中，然后将后 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中。用两个指针 $l$ 和 $r$ 分别指向前后待选工人的下标，初始时 $l = candidates$, $r = n - candidates - 1$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 costs 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2462.Total%20Cost%20to%20Hire%20K%20Workers/README.md
namespace method1 {
class Solution {
public:
    long long totalCost(vector<int>& costs, int k, int candidates) {
        int n = costs.size();
        if (candidates * 2 > n) {
            // 1. 直接重排 costs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(costs.begin(), costs.end());
            return accumulate(costs.begin(), costs.begin() + k, 0LL);
        }
        using pii = pair<int, int>;
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> pq;
        for (int i = 0; i < candidates; ++i) {
            pq.emplace(costs[i], i);
            pq.emplace(costs[n - i - 1], n - i - 1);
        }
        long long ans = 0;
        int l = candidates, r = n - candidates - 1;
        while (k--) {
            auto [cost, i] = pq.top();
            pq.pop();
            // 3. 本轮对 ans 的贡献是 cost。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cost;
            if (l > r) {
                continue;
            }
            if (i < l) {
                pq.emplace(costs[l], l++);
            } else {
                pq.emplace(costs[r], r--);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 堆, 双指针
// 时间 O(c + klogc)，空间 O(c)；时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-cost-to-hire-k-workers.cpp
namespace method2 {
// Time:  O(c + klogc)
// Space: O(c)

// heap, two pointers
class Solution {
public:
    long long totalCost(vector<int>& costs, int k, int candidates) {
        int left = candidates;
        int right = max(static_cast<int>(size(costs)) - candidates, candidates) - 1;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> min_heap1(cbegin(costs), cbegin(costs) + left);
        priority_queue<int, vector<int>, greater<int>> min_heap2(cbegin(costs) + right + 1, cend(costs));
        int64_t result = 0;
        while (k--) {
            if (empty(min_heap2) || (!empty(min_heap1) && min_heap1.top() <= min_heap2.top())) {
                result += min_heap1.top(); min_heap1.pop();
                if (left <= right) {
                    min_heap1.emplace(costs[left++]);
                }
            } else {
                result += min_heap2.top(); min_heap2.pop();
                if (left <= right) {
                    min_heap2.emplace(costs[right--]);
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
