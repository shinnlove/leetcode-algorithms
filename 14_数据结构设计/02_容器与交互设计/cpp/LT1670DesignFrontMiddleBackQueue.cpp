// LeetCode 1670 · 设计前中后队列 / Design Front Middle Back Queue · Medium
// 配套笔记  ../LT_1670_数据结构设计_设计前中后队列.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1546
// https://leetcode.cn/problems/design-front-middle-back-queue/
// 两个双端队列
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1670.Design%20Front%20Middle%20Back%20Queue/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两个双端队列
// 需要 $O(1)$ 在队首、队中、队尾插入删除，单列表定位中点是线性的。拆成两个双端队列，前半 $q_1$、后半 $q_2$，并保持 $q_2$ 比 $q_1$ 长至多 $1$。 插删落在对应半边后调用 $rebalance$ 挪一个元素。中点在等长时是 $q_1$ 尾，否则是 $q_2$ 头。
// 以上操作的时间复杂度均为 O(1)，空间复杂度 O(n)。其中 n 是队列中的元素数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1670.Design%20Front%20Middle%20Back%20Queue/README.md
namespace method1 {
class FrontMiddleBackQueue {
public:
    FrontMiddleBackQueue() {
    }

    void pushFront(int val) {
        q1.push_front(val);
        rebalance();
    }

    void pushMiddle(int val) {
        q1.push_back(val);
        rebalance();
    }

    void pushBack(int val) {
        q2.push_back(val);
        rebalance();
    }

    int popFront() {
        if (q1.empty() && q2.empty()) return -1;
        int val = 0;
        if (q1.size()) {
            val = q1.front();
            q1.pop_front();
        } else {
            val = q2.front();
            q2.pop_front();
        }
        rebalance();
        return val;
    }

    int popMiddle() {
        if (q1.empty() && q2.empty()) return -1;
        int val = 0;
        if (q1.size() == q2.size()) {
            val = q1.back();
            q1.pop_back();
        } else {
            val = q2.front();
            q2.pop_front();
        }
        rebalance();
        return val;
    }

    int popBack() {
        if (q2.empty()) return -1;
        int val = q2.back();
        q2.pop_back();
        rebalance();
        return val;
    }

private:
    deque<int> q1;
    deque<int> q2;

    void rebalance() {
        if (q1.size() > q2.size()) {
            q2.push_front(q1.back());
            q1.pop_back();
        }
        if (q2.size() > q1.size() + 1) {
            q1.push_back(q2.front());
            q2.pop_front();
        }
    }
};

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue* obj = new FrontMiddleBackQueue();
 * obj->pushFront(val);
 * obj->pushMiddle(val);
 * obj->pushBack(val);
 * int param_4 = obj->popFront();
 * int param_5 = obj->popMiddle();
 * int param_6 = obj->popBack();
 */
}

using FrontMiddleBackQueue = method1::FrontMiddleBackQueue;
