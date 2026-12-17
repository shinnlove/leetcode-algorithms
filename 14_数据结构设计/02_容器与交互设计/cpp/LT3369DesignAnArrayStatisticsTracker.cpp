// LeetCode 3369 · 设计数组统计跟踪器 / Design an Array Statistics Tracker  · Hard
// 配套笔记  ../LT_3369_数据结构设计_设计数组统计跟踪器.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1859
// https://leetcode.cn/problems/design-an-array-statistics-tracker/
// 队列 + 哈希表 + 有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3369.Design%20an%20Array%20Statistics%20Tracker/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 队列 + 哈希表 + 有序集合
// 需支持入队、删最早元素，以及 $O(log n)$ 查询均值、中位数与众数。操作次数至 $10^5$。 队列保序，总和 $s$ 支撑均值；有序表 $sl$ 按下标取中位数；另一有序表按 $(-cnt,value)$ 取众数。 更新频率时先删旧对再插新对，保证众数集合与计数一致。
// 在 addNumber 方法中，我们将数字添加到队列 q 中，将数字添加到有序集合 sl 中，然后先将数字及其出现次数从有序集合 sl2 中删除，再更新数字的出现次数，最后将数字及其出现次数添加到有序集合 sl2 中，并更新所有数字的和。时间复杂度为 O(log n)。 在 removeFirstAddedNumber 方法中，我们从队列 q 中删除最早添加的数字，从有序集合 sl 中删除数字，然后先将数字及其出现次数从有序集合 sl2 中删除，再更新数字的出现次数，最后将数字及其出现次数添加到有序集合 sl2 中，并更新所有数字的和。时间复杂度为 O(log n)。 在 getMean 方法中，我们返回所有数字的和除以数字的数量，时间复杂度为 O(1)。 在 getMedian 方法中，我们返回有序集合 sl 中的第 len(q) / 2 个数字，时间复杂度为 O(1) 或 O(log n)。 在 getMode 方法中，我们返回有序集合 sl2 中的第一个数字，时间复杂度 O(…
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3369.Design%20an%20Array%20Statistics%20Tracker/README.md
namespace method1 {
class MedianFinder {
public:
    void addNum(int num) {
        if (small.empty() || num <= small.top()) {
            small.push(num);
            ++smallSize;
        } else {
            large.push(num);
            ++largeSize;
        }
        reblance();
    }

    void removeNum(int num) {
        ++delayed[num];
        if (num <= small.top()) {
            --smallSize;
            if (num == small.top()) {
                prune(small);
            }
        } else {
            --largeSize;
            if (num == large.top()) {
                prune(large);
            }
        }
        reblance();
    }

    int findMedian() {
        return smallSize == largeSize ? large.top() : small.top();
    }

private:
    // 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
    priority_queue<int> small;
    priority_queue<int, vector<int>, greater<int>> large;
    unordered_map<int, int> delayed;
    int smallSize = 0;
    int largeSize = 0;

    template <typename T>
    void prune(T& pq) {
        while (!pq.empty() && delayed[pq.top()]) {
            if (--delayed[pq.top()] == 0) {
                delayed.erase(pq.top());
            }
            pq.pop();
        }
    }

    void reblance() {
        if (smallSize > largeSize + 1) {
            large.push(small.top());
            small.pop();
            --smallSize;
            ++largeSize;
            prune(small);
        } else if (smallSize < largeSize) {
            small.push(large.top());
            large.pop();
            ++smallSize;
            --largeSize;
            prune(large);
        }
    }
};

class StatisticsTracker {
private:
    queue<int> q;
    long long s = 0;
    unordered_map<int, int> cnt;
    MedianFinder medianFinder;
    set<pair<int, int>> ts;

public:
    StatisticsTracker() {}

    void addNumber(int number) {
        q.push(number);
        s += number;
        ts.erase({-cnt[number], number});
        cnt[number]++;
        medianFinder.addNum(number);
        ts.insert({-cnt[number], number});
    }

    void removeFirstAddedNumber() {
        int number = q.front();
        q.pop();
        s -= number;
        ts.erase({-cnt[number], number});
        cnt[number]--;
        if (cnt[number] > 0) {
            ts.insert({-cnt[number], number});
        }
        medianFinder.removeNum(number);
    }

    int getMean() {
        return static_cast<int>(s / q.size());
    }

    int getMedian() {
        return medianFinder.findMedian();
    }

    int getMode() {
        return ts.begin()->second;
    }
};
}

using StatisticsTracker = method1::StatisticsTracker;
