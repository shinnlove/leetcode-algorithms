// LeetCode 232 · 用栈实现队列 / Implement Queue using Stacks · Easy
// 配套笔记  ../LT_0232_栈与队列_用栈实现队列.md
// 输入栈转输出栈实现摊还 O(1)。
// 手算样例 1（参数列表 → 参考结果）  [["MyQueue","push","push","peek","pop","empty"],[[],[1],[2],[],[],[]]] → [null,null,null,1,1,false]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #278
// https://leetcode.cn/problems/implement-queue-using-stacks/
// 双栈、Using Two Stacks (枚举所有候选)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0232.Implement%20Queue%20using%20Stacks/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/implement-queue-using-stacks.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双栈
// 栈是后入先出，队列要先入先出，单个栈无法同时满足两端。用两个栈：入队只进 $stk1$，出队从 $stk2$ 取。 $stk2$ 为空时把 $stk1$ 全部倒过去，顺序即变为队头在顶。每个元素至多搬运一次，出队均摊常数。 我们使用两个栈，其中栈 $stk1$用于入队，另一个栈 $stk2$ 用于出队。
// 入队时，直接将元素入栈 stk1。时间复杂度 O(1)。 出队时，先判断栈 stk2 是否为空，如果为空，则将栈 stk1 中的元素全部出栈并入栈 stk2，然后再从栈 stk2 中出栈一个元素。如果栈 stk2 不为空，则直接从栈 stk2 中出栈一个元素。均摊时间复杂度 O(1)。 获取队首元素时，先判断栈 stk2 是否为空，如果为空，则将栈 stk1 中的元素全部出栈并入栈 stk2，然后再从栈 stk2 中获取栈顶元素。如果栈 stk2 不为空，则直接从栈 stk2 中获取栈顶元素。均摊时间复杂度 O(1)。 判断队列是否为空时，只要判断两个栈是否都为空即可。时间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0232.Implement%20Queue%20using%20Stacks/README.md
namespace method1 {
class MyQueue {
public:
    MyQueue() {
    }

    void push(int x) {
        stk1.push(x);
    }

    int pop() {
        move();
        int ans = stk2.top();
        stk2.pop();
        return ans;
    }

    int peek() {
        move();
        return stk2.top();
    }

    bool empty() {
        return stk1.empty() && stk2.empty();
    }

private:
    stack<int> stk1;
    stack<int> stk2;

    void move() {
        if (stk2.empty()) {
            while (!stk1.empty()) {
                stk2.push(stk1.top());
                stk1.pop();
            }
        }
    }
};

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue* obj = new MyQueue();
 * obj->push(x);
 * int param_2 = obj->pop();
 * int param_3 = obj->peek();
 * bool param_4 = obj->empty();
 */
}

// 解法 2 · Using 双栈解析 (枚举所有候选)
// A stack is LIFO (last in, first out) while a queue is FIFO (first in, first out). To simulate a queue, we need to reverse the order of elements. By transferring all elements except the bottom one to a second stack, popping the bottom, and transferring back, we can access the first element. This approach is simple but inefficient since every pop/peek requires moving all elements twice.
// 时间: 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/implement-queue-using-stacks.md
namespace method2 {
class MyQueue {
private:
    stack<int> stack1;
    stack<int> stack2;

public:
    MyQueue() {}

    void push(int x) {
        stack1.push(x);
    }

    int pop() {
        while (stack1.size() > 1) {
            stack2.push(stack1.top());
            stack1.pop();
        }
        int res = stack1.top();
        stack1.pop();
        while (!stack2.empty()) {
            stack1.push(stack2.top());
            stack2.pop();
        }
        return res;
    }

    int peek() {
        while (stack1.size() > 1) {
            stack2.push(stack1.top());
            stack1.pop();
        }
        int res = stack1.top();
        while (!stack2.empty()) {
            stack1.push(stack2.top());
            stack2.pop();
        }
        return res;
    }

    bool empty() {
        return stack1.empty();
    }
};
}

using MyQueue = method1::MyQueue;
