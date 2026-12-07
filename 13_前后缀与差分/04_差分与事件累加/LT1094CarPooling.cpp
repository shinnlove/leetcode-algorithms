// LeetCode 1094 · 拼车 / Car Pooling · Medium
// 13_前后缀与差分 / 04_差分与事件累加 · 全局 #367
// https://leetcode.cn/problems/car-pooling/
// 差分数组、Min-堆、Line Sweep - I
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 每个行程在 $[from,to)$ 上增加乘客，判断全程是否都不超过容量。站点坐标 $≤ 1000$，适合差分数组而不是按时间排序扫描。 在起点加人数、终点减人数，再对差分数组求前缀和，检查每个位置是否 $≤ capacity$。 数组开到最大终点即可，空位点前缀不变。 我们可以利用差分数组的思想，将每个行程的乘客数加到起点，减去终点，最后我们只需要判断差分数组的前缀和是否都不大于车的最大载客量即可。
// 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 是行程数，而 M 是行程中最大的终点，本题中 M ≤ 1000。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
namespace method1 {
class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        int d[1001]{};
        for (auto& trip : trips) {
            int x = trip[0], f = trip[1], t = trip[2];
            d[f] += x;
            d[t] -= x;
        }
        int s = 0;
        for (int x : d) {
            s += x;
            if (s > capacity) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · Min-堆
// When we process trips in order of pickup time, we only care about trips whose passengers are still in the car. A min-heap ordered by drop-off time lets us efficiently remove all trips whose passengers have already been dropped off before the current pickup. This way, we maintain a running count of current passengers.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
namespace method2 {
class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(trips.begin(), trips.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[1] < b[1];
        });

        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> minHeap; // [end, numPassengers]
        int curPass = 0;

        for (const auto& trip : trips) {
            int numPass = trip[0], start = trip[1], end = trip[2];

            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
            while (!minHeap.empty() && minHeap.top().first <= start) {
                curPass -= minHeap.top().second;
                minHeap.pop();
            }

            curPass += numPass;
            if (curPass > capacity) {
                return false;
            }

            minHeap.emplace(end, numPass);
        }

        return true;
    }
};
}

// 解法 3 · Line Sweep - I
// Think of each trip as two events: passengers getting on at the start and passengers getting off at the end. By treating pickups as positive changes and drop-offs as negative changes, we can process all events in sorted order. At any point, if the cumulative passenger count exceeds capacity, the answer is false.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
namespace method3 {
class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        vector<pair<int, int>> points;
        for (const auto& trip : trips) {
            int passengers = trip[0], start = trip[1], end = trip[2];
            points.emplace_back(start, passengers);
            points.emplace_back(end, -passengers);
        }

        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(points.begin(), points.end(), [](const pair<int, int>& a, const pair<int, int>& b) {
            return a.first == b.first ? a.second < b.second : a.first < b.first;
        });

        int curPass = 0;
        for (const auto& point : points) {
            curPass += point.second;
            if (curPass > capacity) {
                return false;
            }
        }

        return true;
    }
};
}

using Solution = method1::Solution;
