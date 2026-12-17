// LeetCode 2398 · 预算内的最多机器人数目 / Maximum Number of Robots Within Budget · Hard
// 06_栈与队列 / 02_单调栈与队列 · 全局 #1858
// https://leetcode.cn/problems/maximum-number-of-robots-within-budget/
// 双指针 + 单调队列
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2398.Maximum%20Number%20of%20Robots%20Within%20Budget/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针 + 单调队列
// 连续一段机器人的花费是窗口最大充电时间加上长度乘运行费用和。 $n ≤ 5 × 10^4$，枚举窗口并求最大会超时。费用随窗口变长而增加，左端只需右移。 右指针扩张时用单调队列维护充电时间最大值，并用和 $s$ 维护运行费用。超预算则弹出过期下标并右移左端。窗口长度的最大值即答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是题目中机器人的数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2398.Maximum%20Number%20of%20Robots%20Within%20Budget/README.md
namespace method1 {
class Solution {
public:
    int maximumRobots(vector<int>& chargeTimes, vector<int>& runningCosts, long long budget) {
        deque<int> q;
        long long s = 0;
        int ans = 0;
        int n = chargeTimes.size();
        for (int l = 0, r = 0; r < n; ++r) {
            s += runningCosts[r];
            while (q.size() && chargeTimes[q.back()] <= chargeTimes[r]) {
                q.pop_back();
            }
            q.push_back(r);
            while (q.size() && (r - l + 1) * s + chargeTimes[q.front()] > budget) {
                if (q.front() == l) {
                    q.pop_front();
                }
                s -= runningCosts[l++];
            }
            ans = max(ans, r - l + 1);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
