// LeetCode 621 · 任务调度器 / Task Scheduler · Medium
// 配套笔记  ../LT_0621_堆与TopK_任务调度器.md
// 相同任务有冷却，区分数学计数与实际时间线。
// 手算样例 1（参数列表 → 参考结果）  [["A","A","A","B","B","B"],2] → 8
// 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
// 09_堆与TopK / 02_多路归并与调度 · 全局 #216
// https://leetcode.cn/problems/task-scheduler/
// 贪心 + 构造、Max-堆、贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 构造
// 相同任务之间至少间隔 $n$，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。 次数最多的任务决定「框架」： $(x-1)$ 个完整间隔加上最后一批 $s$ 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 $max(m, (x-1)(n+1)+s)$。 不妨设 $m$ 是任务的个数，统计每种任务出现的次数，记录在数组 `cnt` 中。 假设出现次数最多的任务为 `A`，出现次数为 $x$，则至少需要 $(x-1)×(n+1) + 1$ 个时间单位才能安排完所有任务。如果出现次数最多的任务有 $s$ 个，则需要再加上出现次数最多的任务的个数。 答案是 $max ((x-1) ×(n+1)+s, m)$。
// 时间复杂度 O(m+／\Sigma／)。其中 ／\Sigma／ 是任务的种类数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md
namespace method1 {
class Solution {
public:
    int leastInterval(vector<char>& tasks, int n) {
        vector<int> cnt(26);
        int x = 0;
        for (char c : tasks) {
            c -= 'A';
            // cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c];
            x = max(x, cnt[c]);
        }
        int s = 0;
        for (int v : cnt) {
            s += v == x;
        }
        return max((int) tasks.size(), (x - 1) * (n + 1) + s);
    }
};
}

// 解法 2 · Max-堆
// We always want to run the task that still has the most remaining occurrences, because those are the hardest to fit into the schedule (they need more slots with cooldown gaps). So we: - Keep a max-heap of tasks by their remaining count (most frequent on top). - At each time unit, we take the most frequent available task and run it. - After running a task, it goes into a cooldown queue with the time when it will be available …
// 时间: O(m) 空间: O(1) since we have at most 26 different characters.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
namespace method2 {
class Solution {
public:
    int leastInterval(vector<char>& tasks, int n) {
        vector<int> count(26, 0);
        for (char task : tasks) {
            // 1. count 以 task - 'A' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[task - 'A']++;
        }

        // 2. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> maxHeap;
        for (int cnt : count) {
            if (cnt > 0) {
                maxHeap.push(cnt);
            }
        }

        int time = 0;
        queue<pair<int, int>> q;
        while (!maxHeap.empty() || !q.empty()) {
            time++;

            if (maxHeap.empty()) {
                time = q.front().second;
            } else {
                int cnt = maxHeap.top() - 1;
                maxHeap.pop();
                if (cnt > 0) {
                    q.push({cnt, time + n});
                }
            }

            if (!q.empty() && q.front().second == time) {
                maxHeap.push(q.front().first);
                q.pop();
            }
        }

        return time;
    }
};
}

// 解法 3 · 贪心
// Instead of simulating the whole schedule, we can think in terms of slots: - Let `maxf` be the maximum frequency of any task (e.g., if `A` appears 5 times, `B` 3 times, then `maxf = 5`). - Imagine placing all copies of the most frequent task in a row: `A _ _ A _ _ A _ _ A _ _ A` - There are `maxf - 1` gaps between these most frequent tasks. - Each gap must be at least size `n` to satisfy the cooldown. - So initial idle slots…
// 时间: O(m) 空间: O(1) since we have at most 26 different characters.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
namespace method3 {
class Solution {
public:
    int leastInterval(vector<char>& tasks, int n) {
        vector<int> count(26, 0);
        for (char task : tasks) {
            // 1. count 以 task - 'A' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[task - 'A']++;
        }

        // 2. 先确定 count 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(count.begin(), count.end());
        int maxf = count[25];
        int idle = (maxf - 1) * n;

        for (int i = 24; i >= 0; i--) {
            idle -= min(maxf - 1, count[i]);
        }
        return max(0, idle) + tasks.size();
    }
};
}

using Solution = method1::Solution;
