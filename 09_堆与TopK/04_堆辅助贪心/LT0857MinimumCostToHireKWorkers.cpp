// LeetCode 857 · 雇佣 K 名工人的最低成本 / Minimum Cost to Hire K Workers · Hard
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #882
// https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/
// 贪心 + 优先队列（大根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（大根堆）
// 工资须按同一比率发放且每人不少于期望，选 $k$ 人使总工资最小。比率由团中 $wage/quality$ 的最大值决定。 $n≤ 10^4$，枚举子集不可行。 按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 $k$。每次恰好 $k$ 人时用「当前比率 $×$ 质量之和」更新答案。 我们假设选取了某一个工资组，总工作质量为 $tot$，总支付金额为 `c`。每个工人的工作质量为 $q_i$，工资为 $w_i$。那么，对于此工资组的每个工人，均满足 $c× \frac{q_i}{tot} ≥ w_i$。即 $c≥ tot× \frac{w_i}{q_i}$。 在总工作质量 $tot$ 固定的情况下，支付的金额取决于权重 $\frac{w_i}{q_i}$ 的最大值。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是工人数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md
namespace method1 {
class Solution {
public:
    double mincostToHireWorkers(vector<int>& quality, vector<int>& wage, int k) {
        int n = quality.size();
        vector<pair<double, int>> t(n);
        for (int i = 0; i < n; ++i) {
            t[i] = {(double) wage[i] / quality[i], quality[i]};
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(t.begin(), t.end());
        priority_queue<int> pq;
        double ans = 1e18;
        int tot = 0;
        for (auto& [x, q] : t) {
            tot += q;
            pq.push(q);
            if (pq.size() == k) {
                ans = min(ans, tot * x);
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                tot -= pq.top();
                pq.pop();
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
