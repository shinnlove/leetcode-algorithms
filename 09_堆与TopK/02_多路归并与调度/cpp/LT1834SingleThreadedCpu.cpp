// LeetCode 1834 · 单线程 CPU / Single-Threaded CPU · Medium
// 配套笔记  ../LT_1834_堆与TopK_单线程_CPU.md
// 按到达时间排序，再按耗时和编号选任务。
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,4],[3,2],[4,1]]] → [0,2,3,1]
// 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
// 09_堆与TopK / 02_多路归并与调度 · 全局 #359
// https://leetcode.cn/problems/single-threaded-cpu/
// 排序 + 优先队列（小根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1834.Single-Threaded%20CPU/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 优先队列（小根堆）
// CPU 空闲时在已到达任务中选处理时间最短、下标最小者，求执行顺序。若每次在全部任务中扫描，单次 $O(n)$，总时间 $O(n^2)$。 $n≤ 10^5$，无法通过。 按入队时间排序，用小根堆存放当前已到达任务的 $(processingTime,index)$。时间跳到下一任务或堆顶任务结束，再把新到达者入堆。堆保证每次取出的即调度规则所选任务。 我们先将任务按照 `enqueueTime` 从小到大排序，接下来用一个优先队列（小根堆）维护当前可执行的任务，队列中的元素为 `(processingTime, index)`，即任务的执行时间和任务的编号。另外用一个变量 $t$ 表示当前时间，初始值为 $0$。 接下来我们模拟任务的执行过程。 如果当前队列为空，说明当前没有可执行的任务，我们将 $t$ 更新为下一个任务的 `enqueueTime` 与当前时间 $t$ 中的较大值。
// 时间复杂度 O(n log n)。其中 n 为任务的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1834.Single-Threaded%20CPU/README.md
namespace method1 {
class Solution {
public:
    vector<int> getOrder(vector<vector<int>>& tasks) {
        int n = 0;
        for (auto& task : tasks) task.push_back(n++);
        // 1. 直接重排 tasks 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(tasks.begin(), tasks.end());
        using pii = pair<int, int>;
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> q;
        int i = 0;
        long long t = 0;
        vector<int> ans;
        while (!q.empty() || i < n) {
            // 3. t 是滚动维护的历史最大值。新候选 (long long) tasks[i][0] 不能改进时保留原值。
            if (q.empty()) t = max(t, (long long) tasks[i][0]);
            while (i < n && tasks[i][0] <= t) {
                q.push({tasks[i][1], tasks[i][2]});
                ++i;
            }
            auto [pt, j] = q.top();
            q.pop();
            ans.push_back(j);
            t += pt;
        }
        return ans;
    }
};
}

// 解法 2 · Two Min-Heaps
// A single-threaded CPU processes one task at a time. At any moment, we need to know which tasks are available (enqueue time has passed) and pick the one with the shortest processing time. A min-heap efficiently gives us the task with minimum processing time among available tasks. We use two heaps: one for pending tasks (sorted by enqueue time) and one for available tasks (sorted by processing time, then by index).
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-threaded-cpu.md
namespace method2 {
class Solution {
public:
    vector<int> getOrder(vector<vector<int>>& tasks) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> available;
        priority_queue<array<int, 3>, vector<array<int, 3>>, greater<>> pending;

        int n = tasks.size();
        for (int i = 0; i < n; ++i) {
            pending.push({tasks[i][0], tasks[i][1], i});
        }

        vector<int> res;
        long long time = 0;
        while (!pending.empty() || !available.empty()) {
            while (!pending.empty() && pending.top()[0] <= time) {
                auto [enqueueTime, processTime, index] = pending.top();
                pending.pop();
                available.push({processTime, index});
            }

            if (available.empty()) {
                time = pending.top()[0];
                continue;
            }

            auto [processTime, index] = available.top();
            available.pop();
            time += processTime;
            res.push_back(index);
        }

        return res;
    }
};
}

using Solution = method1::Solution;
