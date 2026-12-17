// LeetCode 1882 · 使用服务器处理任务 / Process Tasks Using Servers · Medium
// 配套笔记  ../LT_1882_堆与TopK_使用服务器处理任务.md
// 手算样例 1（参数列表 → 参考结果）  [[3,3,2],[1,2,3,2,1,2]] → [2,2,0,2,1,2]
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1656
// https://leetcode.cn/problems/process-tasks-using-servers/
// 优先队列（小根堆）、枚举所有候选 (模拟)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1882.Process%20Tasks%20Using%20Servers/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/process-tasks-using-servers.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（小根堆）
// 任务按时间 $0,1,2,\ldots$ 到达，空闲时选权重最小、下标最小的服务器；若都忙则等最早空闲者。每次线性找服务器为 $O(n)$，任务数达 $10^5$ 不可行。 空闲堆存 $(\text{权重},\text{下标})$，忙碌堆存 $(\text{空闲时刻},\text{权重},\text{下标})$。到第 $j$ 个任务时先把已完成的搬回空闲堆；若仍无空闲，则从忙碌堆取出最早结束者并接上该任务。同一台服务器被连续占用时，空闲时刻是任务时长之和，最大约为 $4× 10^{10}$，因此该字段用 $64$ 位整数。
// 时间复杂度 O((n + m) log n)。其中 n 为服务器的数量， m 为任务的数量。空间复杂度 O(n)。其中 n 和 m 分别为服务器和任务的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1882.Process%20Tasks%20Using%20Servers/README.md
namespace method1 {
class Solution {
public:
    vector<int> assignTasks(vector<int>& servers, vector<int>& tasks) {
        using pii = pair<int, int>;
        using arr3 = array<long long, 3>;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> idle;
        priority_queue<arr3, vector<arr3>, greater<arr3>> busy;
        for (int i = 0; i < servers.size(); ++i) {
            idle.push({servers[i], i});
        }
        int m = tasks.size();
        vector<int> ans(m);
        for (int j = 0; j < m; ++j) {
            int t = tasks[j];
            while (!busy.empty() && busy.top()[0] <= j) {
                auto [_, s, i] = busy.top();
                busy.pop();
                idle.push({(int) s, (int) i});
            }

            if (!idle.empty()) {
                auto [s, i] = idle.top();
                idle.pop();
                ans[j] = i;
                busy.push({(long long) j + t, s, i});
            } else {
                auto [w, s, i] = busy.top();
                busy.pop();
                ans[j] = (int) i;
                busy.push({w + t, s, i});
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选 (模拟)
// We simulate the process step by step. For each task, we advance `time` to when the task becomes available, mark all servers that have finished as available, then pick the best available server (lowest weight, then lowest index). If no server is free, we wait until the earliest one finishes. This direct simulation is easy to understand but slow due to repeated linear scans.
// 时间: O(m * n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/process-tasks-using-servers.md
namespace method2 {
class Solution {
public:
    vector<int> assignTasks(vector<int>& servers, vector<int>& tasks) {
        int n = servers.size(), m = tasks.size();
        vector<bool> available(n, true);
        vector<int> finishTime(n, 0), res(m);
        int time = 0;

        for (int t = 0; t < m; t++) {
            // time 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            time = max(time, t);

            for (int i = 0; i < n; i++) {
                if (finishTime[i] <= time) {
                    available[i] = true;
                }
            }

            if (!any_of(available.begin(), available.end(), [](bool v) { return v; })) {
                time = *min_element(finishTime.begin(), finishTime.end());
                for (int i = 0; i < n; i++) {
                    if (finishTime[i] <= time) {
                        available[i] = true;
                    }
                }
            }

            int minIdx = -1;
            for (int i = 0; i < n; i++) {
                if (available[i] && (minIdx == -1 || servers[i] < servers[minIdx] ||
                    (servers[i] == servers[minIdx] && i < minIdx))) {
                    minIdx = i;
                }
            }

            res[t] = minIdx;
            available[minIdx] = false;
            finishTime[minIdx] = time + tasks[t];
        }
        return res;
    }
};
}

// 解法 3 · 堆
// 时间 O(n + mlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/process-tasks-using-servers.cpp
namespace method3 {
// Time:  O(n + mlogn)
// Space: O(n)

class Solution {
public:
    vector<int> assignTasks(vector<int>& servers, vector<int>& tasks) {
        vector<pair<int, int>> idle;
        for (int i = 0; i < size(servers); ++i) {
            idle.emplace_back(servers[i], i);
        }
        make_heap(begin(idle), end(idle), greater<>());
        vector<tuple<int, int, int>> working;

        vector<int> result;
        for (int i = 0, t = 0; i < size(tasks); ++i) {
            t = !empty(idle) ? max(t, i) : get<0>(working.front());
            while (!empty(working) && get<0>(working.front()) <= t) {
                const auto [_, w, idx] = working.front(); pop_heap(begin(working), end(working), greater<>()); working.pop_back();
                idle.emplace_back(w, idx); push_heap(begin(idle), end(idle), greater<>());
            }
            const auto [w, idx] = idle.front(); pop_heap(begin(idle), end(idle), greater<>()); idle.pop_back();
            working.emplace_back(t + tasks[i], w, idx); push_heap(begin(working), end(working), greater<>());
            result.emplace_back(idx);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
