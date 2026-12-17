// LeetCode 2073 · 买票需要的时间 / Time Needed to Buy Tickets · Easy
// 配套笔记  ../LT_2073_栈与队列_买票需要的时间.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,2],2] → 6
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #754
// https://leetcode.cn/problems/time-needed-to-buy-tickets/
// 一次遍历、Queue
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2073.Time%20Needed%20to%20Buy%20Tickets/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-buy-tickets.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 队列循环购票，直接模拟最坏 $O(\sum tickets)$。观察第 $k$ 人买完时：其前面的人至多买 $tickets[k]$ 张，后面的人至多买 $tickets[k]-1$ 张。 对每个人取上述上界与自身需求的较小值再求和，一次遍历即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为队伍的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2073.Time%20Needed%20to%20Buy%20Tickets/README.md
namespace method1 {
class Solution {
public:
    int timeRequiredToBuy(vector<int>& tickets, int k) {
        int ans = 0;
        for (int i = 0; i < tickets.size(); ++i) {
            ans += min(tickets[i], i <= k ? tickets[k] : tickets[k] - 1);
        }
        return ans;
    }
};
}

// 解法 2 · Queue
// We can simulate the ticket buying process exactly as described. People stand in a queue, and each person buys one ticket at a time before going to the back of the line. We continue this process until the person at position `k` has bought all their tickets. Using a queue data structure naturally models this behavior. We track each person's index and decrement their remaining tickets each time they reach the front. When someo…
// 时间: O(n * m) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-buy-tickets.md
namespace method2 {
class Solution {
public:
    int timeRequiredToBuy(vector<int>& tickets, int k) {
        int n = tickets.size();
        queue<int> q;

        for (int i = 0; i < n; i++) {
            q.push(i);
        }

        int time = 0;
        while (!q.empty()) {
            time++;
            int cur = q.front();
            q.pop();
            tickets[cur]--;
            if (tickets[cur] == 0) {
                if (cur == k) {
                    return time;
                }
            } else {
                q.push(cur);
            }
        }
        return time;
    }
};
}

using Solution = method1::Solution;
