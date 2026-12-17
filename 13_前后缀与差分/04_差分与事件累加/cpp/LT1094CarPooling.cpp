// 学习笔记：../LT_1094_前后缀与差分_拼车.md
// LeetCode 1094 · 拼车 / Car Pooling · Medium
// 13_前后缀与差分 / 04_差分与事件累加 · 全局 #367
// https://leetcode.cn/problems/car-pooling/
// 差分数组、小顶堆、扫描线
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 每趟车程只影响上车和下车两个地点的净变化。累加变化量后得到驶离各站时的车内人数。
// 时间 O(n + D)，空间 O(D)，D 为数组长度，至多 1001。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
namespace method1 {
class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        // 1. 站点编号可从 0 开始，末站也要能写入下车事件。
        int d[1001]{};
        for (auto& trip : trips) {
            int x = trip[0], f = trip[1], t = trip[2];
            // 2. 从 f 到 t 前一段均占座。累计同站的多笔变化，直接赋值会覆盖前一笔。
            d[f] += x;
            d[t] -= x;
        }
        // 3. s 是处理完本站所有上下车后的人数。满座仍合法，只有严格超过容量才失败。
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

// 解法 2 · 小顶堆
// 按上车位置处理行程。堆顶是最先到达的下车位置，每次上车前先释放所有到站或过站的座位。
// 时间 O(n log n)，空间 O(n)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
namespace method2 {
class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        // 1. 将行程按上车站从小到大排序，才能确定哪些乘客已经离开。
        sort(trips.begin(), trips.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[1] < b[1];
        });

        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> minHeap; // [end, numPassengers]
        int curPass = 0;

        for (const auto& trip : trips) {
            int numPass = trip[0], start = trip[1], end = trip[2];

            // 2. 同站换乘可以复用座位。用循环处理所有已经到站的行程，不能只弹一次。
            while (!minHeap.empty() && minHeap.top().first <= start) {
                curPass -= minHeap.top().second;
                minHeap.pop();
            }

            // 3. 加上这一批乘客后检查容量。随后把他们的下车站和人数一起入堆。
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

// 解法 3 · 扫描线
// 保留每个位置的上车和下车事件。位置相同时负数排在正数前面，保证先下车再上车。
// 时间 O(n log n)，空间 O(n)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
namespace method3 {
class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        // 1. 每次乘车拆为起点的正事件和终点的负事件，共 2n 项。
        vector<pair<int, int>> points;
        for (const auto& trip : trips) {
            int passengers = trip[0], start = trip[1], end = trip[2];
            points.emplace_back(start, passengers);
            points.emplace_back(end, -passengers);
        }

        // 2. 先比位置，再比变化量。这样同一站先下后上，避免人数暂时虚高。
        sort(points.begin(), points.end(), [](const pair<int, int>& a, const pair<int, int>& b) {
            return a.first == b.first ? a.second < b.second : a.first < b.first;
        });

        int curPass = 0;
        // 3. 两个相邻事件之间人数不变，跳过所有无事件的站点。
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
