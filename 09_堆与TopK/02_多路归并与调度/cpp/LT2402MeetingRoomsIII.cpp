// LeetCode 2402 · 会议室 III / Meeting Rooms III · Hard
// 配套笔记  ../LT_2402_堆与TopK_会议室_III.md
// 空闲会议室堆与忙碌结束时间堆协作。
// 手算样例 1（参数列表 → 参考结果）  [2,[[0,10],[1,5],[2,7],[3,4]]] → 0
// 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
// 09_堆与TopK / 02_多路归并与调度 · 全局 #336
// https://leetcode.cn/problems/meeting-rooms-iii/
// 优先队列（小根堆）、排序 + 枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2402.Meeting%20Rooms%20III/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/meeting-rooms-iii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（小根堆）
// $n ≤ 100$、 $m ≤ 10^5$，若每次为会议线性扫描全部会议室找最早空闲者，时间为 $O(mn)$，在上限附近偏紧。会议开始时间互不相同，必须按时间顺序分配。 空闲会议室只需按编号取最小者，占用中的会议室则按结束时间出队。用两个堆分别维护这两类：会议按开始时间排序后，先把已结束的房间归还空闲堆；有空闲则取编号最小者，否则取出最早结束的那间并顺延时长。顺延后的结束时刻等于上一场结束时刻加上会议时长，连续占用可以超过 $2^{31}$，因此该时刻用 $64$ 位整数。 我们定义两个优先队列，分别表示空闲会议室、使用中的会议室。其中：空闲会议室 $idle$ 依据下标排序；而使用中的会议室 $busy$ 依据结束时间、下标排序。
// 时间复杂度 O(m (log m + log n))，空间复杂度 O(n + m)。其中 n 和 m 分别为会议室数量和会议数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2402.Meeting%20Rooms%20III/README.md
namespace method1 {
class Solution {
public:
    int mostBooked(int n, vector<vector<int>>& meetings) {
        // 1. 直接重排 meetings 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(meetings.begin(), meetings.end());
        using pli = pair<long long, int>;
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pli, vector<pli>, greater<pli>> busy;
        priority_queue<int, vector<int>, greater<int>> idle;
        for (int i = 0; i < n; ++i) {
            idle.push(i);
        }
        vector<int> cnt(n);
        for (auto& v : meetings) {
            int s = v[0], e = v[1];
            while (!busy.empty() && busy.top().first <= s) {
                idle.push(busy.top().second);
                busy.pop();
            }
            int i = 0;
            if (!idle.empty()) {
                i = idle.top();
                idle.pop();
                busy.push({e, i});
            } else {
                auto x = busy.top();
                busy.pop();
                i = x.second;
                busy.push({x.first + e - s, i});
            }
            // 3. cnt 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[i];
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (cnt[ans] < cnt[i]) {
                ans = i;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序 + 枚举所有候选
// Meetings must be processed in order of their start times. For each meeting, we check rooms in order from `0` to `n - 1`. If a room is free by the meeting's start time, we assign the meeting there. Otherwise, we find the room that becomes free earliest and delay the meeting until that room is available. We track how many meetings each room hosts and return the room with the most meetings, breaking ties by smallest room number.
// 时间: O(mlog m + n * m) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/meeting-rooms-iii.md
namespace method2 {
class Solution {
public:
    int mostBooked(int n, vector<vector<int>>& meetings) {
        // 1. 直接重排 meetings 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(meetings.begin(), meetings.end());
        vector<long> rooms(n, 0); // end times of meetings in rooms
        vector<int> meetingCount(n, 0);

        for (const auto& meeting : meetings) {
            int start = meeting[0], end = meeting[1];
            int minRoom = 0;
            bool found = false;

            for (int i = 0; i < n; i++) {
                if (rooms[i] <= start) {
                    // 2. meetingCount 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    meetingCount[i]++;
                    rooms[i] = end;
                    found = true;
                    break;
                }
                if (rooms[minRoom] > rooms[i]) {
                    minRoom = i;
                }
            }

            if (found) continue;
            // 3. meetingCount 以 minRoom 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            meetingCount[minRoom]++;
            rooms[minRoom] += end - start;
        }

        int maxIndex = 0;
        for (int i = 1; i < n; i++) {
            if (meetingCount[i] > meetingCount[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
};
}

using Solution = method1::Solution;
