// LeetCode 2534 · 通过门的时间 / Time Taken to Cross the Door · Hard
// 配套笔记  ../LT_2534_栈与队列_通过门的时间.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,1,2,4],[0,1,0,0,1]] → [0,3,1,2,4]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1281
// https://leetcode.cn/problems/time-taken-to-cross-the-door/
// 队列 + 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2534.Time%20Taken%20to%20Cross%20the%20Door/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 队列 + 模拟
// 每秒门只让一人通过；两侧都有人时沿用上一秒的方向，空闲后默认先出。按到达时间模拟即可， $n≤ 10^5$ 时需避免每秒空转过久，但到达时间与 $n$ 同阶，逐秒处理仍是线性。 用两个队列分别收进入与离开的请求。时钟 $t$ 前进时把已到达者入队；两队皆非空则弹出门当前方向 $st$ 的队首，仅一队非空则改 $st$ 为该方向，皆空则把门重置为离开。每人的通过时刻写入答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示数组 arrival 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2534.Time%20Taken%20to%20Cross%20the%20Door/README.md
namespace method1 {
class Solution {
public:
    vector<int> timeTaken(vector<int>& arrival, vector<int>& state) {
        int n = arrival.size();
        queue<int> q[2];
        int t = 0, i = 0, st = 1;
        vector<int> ans(n);

        while (i < n || !q[0].empty() || !q[1].empty()) {
            while (i < n && arrival[i] <= t) {
                q[state[i]].push(i++);
            }

            if (!q[0].empty() && !q[1].empty()) {
                ans[q[st].front()] = t;
                q[st].pop();
            } else if (!q[0].empty() || !q[1].empty()) {
                st = q[0].empty() ? 1 : 0;
                ans[q[st].front()] = t;
                q[st].pop();
            } else {
                st = 1;
            }

            ++t;
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
