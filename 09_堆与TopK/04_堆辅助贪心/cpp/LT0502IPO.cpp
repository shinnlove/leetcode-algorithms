// LeetCode 502 · IPO / IPO · Hard
// 配套笔记  ../LT_0502_堆与TopK_IPO.md
// 按资本解锁项目，再贪心选最大利润。
// 手算样例 1（参数列表 → 参考结果）  [2,0,[1,2,3],[0,1,1]] → 4
// 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #257
// https://leetcode.cn/problems/ipo/
// 贪心 + 优先队列（双堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0502.IPO/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（双堆）
// 每次在资本允许的项目中选利润最大者，共做 $k$ 次。若每次扫描全部项目， $O(kn)$ 在 $n,k ≤ 10^5$ 下偏慢。 资本门槛只升不降，因此可先按启动资本建小根堆；当前资本够格的项目再进入按利润排序的大根堆。每次从大根堆取出最大利润并更新资本。两个堆保证「刚解锁」与「最优可选」都是堆顶操作，总复杂度受排序与堆操作支配。 将每个项目放入优先队列 $q_1$ 中，按照启动资本从小到大排序。如果堆顶元素启动资本不超过当前已有的资金，则循环弹出，放入另一个优先队列 $q_2$ 中，按照纯利润从大到小排序。取出当前利润最大的项目，将其纯利润加入到当前资金中，重复上述操作 $k$ 次。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为项目数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0502.IPO/README.md
namespace method1 {
using pii = pair<int, int>;

class Solution {
public:
    int findMaximizedCapital(int k, int w, vector<int>& profits, vector<int>& capital) {
        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> q1;
        int n = profits.size();
        for (int i = 0; i < n; ++i) {
            q1.push({capital[i], profits[i]});
        }
        // 2. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> q2;
        while (k--) {
            while (!q1.empty() && q1.top().first <= w) {
                q2.push(q1.top().second);
                q1.pop();
            }
            if (q2.empty()) {
                break;
            }
            w += q2.top();
            q2.pop();
        }
        return w;
    }
};
}

// 解法 2 · 排序 + Max-堆
// Instead of using a min-heap for capital, we can simply sort the projects by their capital requirements upfront. A pointer then tracks which projects have become affordable. As capital grows, we advance this pointer and push newly affordable project profits into a max-heap. This avoids repeated heap operations on the capital side and is often faster in practice due to better cache performance from the sorted array traversal.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ipo.md
namespace method2 {
class Solution {
public:
    int findMaximizedCapital(int k, int w, vector<int>& profits, vector<int>& capital) {
        int n = profits.size();
        vector<int> indices(n);
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        sort(indices.begin(), indices.end(), [&](int a, int b) {
            return capital[a] < capital[b];
        });

        // 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> maxProfit;
        int idx = 0;
        for (int i = 0; i < k; i++) {
            while (idx < n && capital[indices[idx]] <= w) {
                maxProfit.push(profits[indices[idx]]);
                idx++;
            }
            if (maxProfit.empty()) {
                break;
            }
            w += maxProfit.top();
            maxProfit.pop();
        }

        return w;
    }
};
}

using Solution = method1::Solution;
