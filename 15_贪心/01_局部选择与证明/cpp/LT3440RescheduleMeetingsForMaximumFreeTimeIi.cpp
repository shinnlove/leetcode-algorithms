// LeetCode 3440 · 重新安排会议得到最多空余时间 II / Reschedule Meetings for Maximum Free Time II · Medium
// 配套笔记  ../LT_3440_贪心_重新安排会议得到最多空余时间_II.md
// 手算样例 1（参数列表 → 参考结果）  [5,[1,3],[2,5]] → 2
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1333
// https://leetcode.cn/problems/reschedule-meetings-for-maximum-free-time-ii/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3440.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 与 I 不同，这里只能移动一个会议，且必须放进某段已有空闲（不能与其它会议重叠）。 $n≤ 10^5$，需线性处理。 若会议 $i$ 只在原地左右平移，空闲为 $r_i-l_i-w_i$。若它能整段搬进左侧或右侧的某段空闲，则原来占据的 $[l_i,r_i]$ 整段空出。 预处理 $pre[i]$、 $suf[i]$ 为左右两侧的最大空闲。枚举被搬走的会议 $i$，能搬则答案取 $r_i-l_i$，否则取 $r_i-l_i-w_i$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为会议的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3440.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20II/README.md
namespace method1 {
class Solution {
public:
    int maxFreeTime(int eventTime, vector<int>& startTime, vector<int>& endTime) {
        int n = startTime.size();
        vector<int> pre(n), suf(n);

        pre[0] = startTime[0];
        suf[n - 1] = eventTime - endTime[n - 1];

        for (int i = 1; i < n; ++i) {
            pre[i] = max(pre[i - 1], startTime[i] - endTime[i - 1]);
        }

        for (int i = n - 2; i >= 0; --i) {
            suf[i] = max(suf[i + 1], startTime[i + 1] - endTime[i]);
        }

        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int l = (i == 0) ? 0 : endTime[i - 1];
            int r = (i == n - 1) ? eventTime : startTime[i + 1];
            int w = endTime[i] - startTime[i];
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, r - l - w);

            if (i > 0 && pre[i - 1] >= w) {
                ans = max(ans, r - l);
            } else if (i + 1 < n && suf[i + 1] >= w) {
                ans = max(ans, r - l);
            }
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
