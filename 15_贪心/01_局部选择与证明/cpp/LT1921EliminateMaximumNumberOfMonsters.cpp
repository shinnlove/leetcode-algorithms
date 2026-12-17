// LeetCode 1921 · 消灭怪物的最大数量 / Eliminate Maximum Number of Monsters · Medium
// 配套笔记  ../LT_1921_贪心_消灭怪物的最大数量.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,4],[1,1,1]] → 3
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1437
// https://leetcode.cn/problems/eliminate-maximum-number-of-monsters/
// 排序 + 贪心、Min-堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1921.Eliminate%20Maximum%20Number%20of%20Monsters/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eliminate-maximum-number-of-monsters.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 武器每分钟只能消灭一只，若按到达时间任意穿插，需要比较的顺序很多。每只怪物的最晚击杀时刻由距离与速度唯一确定。 第 $i$ 分钟开始时已用掉 $i$ 次射击，因此应按最晚可击杀时间升序消灭：若排序后第 $i$ 只的时限小于 $i$，则无法再多杀。 $⌊(d-1)/s⌋$ 给出「到达前最后一分钟」，排序后扫描即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1921.Eliminate%20Maximum%20Number%20of%20Monsters/README.md
namespace method1 {
class Solution {
public:
    int eliminateMaximum(vector<int>& dist, vector<int>& speed) {
        int n = dist.size();
        vector<int> times;
        for (int i = 0; i < n; ++i) {
            times.push_back((dist[i] - 1) / speed[i]);
        }
        // 先确定 times 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(times.begin(), times.end());
        for (int i = 0; i < n; ++i) {
            if (times[i] < i) {
                return i;
            }
        }
        return n;
    }
};
}

// 解法 2 · Min-堆
// Instead of sorting all arrival times upfront, we can use a min-heap to extract the minimum arrival time on demand. This still achieves the same goal of processing monsters in order of how soon they reach the city. We pop from the heap one at a time and check if the monster arrives before the current minute.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eliminate-maximum-number-of-monsters.md
namespace method2 {
class Solution {
public:
    int eliminateMaximum(vector<int>& dist, vector<int>& speed) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<double, vector<double>, greater<double>> minHeap;
        for (int i = 0; i < dist.size(); i++) {
            minHeap.push((double)dist[i] / speed[i]);
        }

        int res = 0;
        while (!minHeap.empty()) {
            if (res >= minHeap.top()) {
                return res;
            }
            minHeap.pop();
            res++;
        }

        return res;
    }
};
}

using Solution = method1::Solution;
