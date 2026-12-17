// LeetCode 622 · 设计循环队列 / Design Circular Queue · Medium
// 配套笔记  ../LT_0622_数据结构设计_设计循环队列.md
// 环形数组用头指针和长度区分空满。
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #424
// https://leetcode.cn/problems/design-circular-queue/
// 数组模拟、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0622.Design%20Circular%20Queue/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-circular-queue.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组模拟
// 循环队列要在定长数组上 $O(1)$ 入队出队，并区分空与满。只用头尾指针时，二者相等会歧义。 另存 $size$：队头为 $front$，队尾写在 $(front+size)\bmod k$。空满直接看 $size$ 与容量，取尾用 $(front+size-1)\bmod k$。 我们可以使用一个长度为 $k$ 的数组 $q$ 来模拟循环队列，用一个指针 $front$ 记录队首元素的位置，初始时队列为空，而 $front$ 为 $0$。另外，我们用一个变量 $size$ 记录队列中元素的个数，初始时 $size$ 为 $0$。 调用 `enQueue` 方法时，我们首先检查队列是否已满，即 $size = k$，如果满了则直接返回 $false$。否则，我们将元素插入到 $(front + size) \bmod k$ 的位置，然后 $size = size + 1$，表示队列中元素的个数增加了 $1$。最后返回 $true$。
// 时间复杂度方面，以上操作的时间复杂度均为 O(1)。空间复杂度为 O(k)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0622.Design%20Circular%20Queue/README.md
namespace method1 {
class MyCircularQueue {
private:
    int front;
    int size;
    int capacity;
    vector<int> q;

public:
    MyCircularQueue(int k) {
        capacity = k;
        q = vector<int>(k);
        front = size = 0;
    }

    bool enQueue(int value) {
        if (isFull()) return false;
        int idx = (front + size) % capacity;
        q[idx] = value;
        ++size;
        return true;
    }

    bool deQueue() {
        if (isEmpty()) return false;
        front = (front + 1) % capacity;
        --size;
        return true;
    }

    int Front() {
        if (isEmpty()) return -1;
        return q[front];
    }

    int Rear() {
        if (isEmpty()) return -1;
        int idx = (front + size - 1) % capacity;
        return q[idx];
    }

    bool isEmpty() {
        return size == 0;
    }

    bool isFull() {
        return size == capacity;
    }
};

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue* obj = new MyCircularQueue(k);
 * bool param_1 = obj->enQueue(value);
 * bool param_2 = obj->deQueue();
 * int param_3 = obj->Front();
 * int param_4 = obj->Rear();
 * bool param_5 = obj->isEmpty();
 * bool param_6 = obj->isFull();
 */
}

// 解法 2 · 枚举所有候选
// The simplest approach is to use a dynamic array and treat it like a regular queue. We add elements to the back and remove from the front. While this works, removing from the front requires shifting all remaining elements, making it inefficient. We check the array size against the capacity to determine if the queue is full.
// 时间: 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-circular-queue.md
namespace method2 {
class MyCircularQueue {
private:
    vector<int> queue;
    int capacity;

public:
    MyCircularQueue(int k) {
        capacity = k;
    }

    bool enQueue(int value) {
        if (queue.size() == capacity) {
            return false;
        }
        queue.push_back(value);
        return true;
    }

    bool deQueue() {
        if (queue.empty()) {
            return false;
        }
        queue.erase(queue.begin());
        return true;
    }

    int Front() {
        return queue.empty() ? -1 : queue.front();
    }

    int Rear() {
        return queue.empty() ? -1 : queue.back();
    }

    bool isEmpty() {
        return queue.empty();
    }

    bool isFull() {
        return queue.size() == capacity;
    }
};
}

using MyCircularQueue = method1::MyCircularQueue;
