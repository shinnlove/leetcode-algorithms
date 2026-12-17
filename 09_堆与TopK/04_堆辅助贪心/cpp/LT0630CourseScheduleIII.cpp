// LeetCode 630 · 课程表 III / Course Schedule III · Hard
// 配套笔记  ../LT_0630_堆与TopK_课程表_III.md
// 手算样例 1（参数列表 → 参考结果）  [[[100,200],[200,1300],[1000,1250],[2000,3200]]] → 3
// 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #979
// https://leetcode.cn/problems/course-schedule-iii/
// 贪心 + 优先队列（大根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0630.Course%20Schedule%20III/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（大根堆）
// 每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 $n≤ 10^4$ 时不可行。 按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数。 我们可以按照课程的结束时间进行升序排序，每次选择结束时间最早的课程进行上课。 如果已选择的课程的总时间 $s$ 超过了当前课程的结束时间 $last$，那么我们就将此前选择的课程中耗时最长的课程去掉，直到能够满足当前课程的结束时间为止。这里我们使用一个优先队列（大根堆） $pq$ 来维护当前已经选择的课程的耗时，每次我们都从优先队列中取出耗时最长的课程进行去除。 最后，优先队列中的元素个数即为我们能够选择的课程数目。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是课程数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0630.Course%20Schedule%20III/README.md
namespace method1 {
class Solution {
public:
    int scheduleCourse(vector<vector<int>>& courses) {
        sort(courses.begin(), courses.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[1] < b[1];
        });
        // 1. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> pq;
        int s = 0;
        for (auto& e : courses) {
            int duration = e[0], last = e[1];
            pq.push(duration);
            // 2. 本轮对 s 的贡献是 duration。手推时保留累加前后的两个值，检查是否多算了一次。
            s += duration;
            while (s > last) {
                s -= pq.top();
                pq.pop();
            }
        }
        return pq.size();
    }
};
}

using Solution = method1::Solution;
