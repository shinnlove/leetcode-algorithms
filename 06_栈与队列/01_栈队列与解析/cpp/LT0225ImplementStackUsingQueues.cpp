// LeetCode 225 · 用队列实现栈 / Implement Stack using Queues · Easy
// 配套笔记  ../LT_0225_栈与队列_用队列实现栈.md
// 队列轮转把新元素放到可先出的位置。
// 手算样例 1（参数列表 → 参考结果）  [["MyStack","push","push","top","pop","empty"],[[],[1],[2],[],[],[]]] → [null,null,null,2,2,false]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #364
// https://leetcode.cn/problems/implement-stack-using-queues/
// 两个队列
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0225.Implement%20Stack%20using%20Queues/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两个队列
// 队列只能在队尾入、队头出，栈却要后入先出。若在入栈时就把新元素转到队头，则出栈与读顶都可直接取队首。 为此用 $q_2$ 先收下新元素，再把 $q_1$ 全部接到其后并交换，使 $q_1$ 队首始终为栈顶。 我们使用两个队列 $q_1$ 和 $q_2$，其中 $q_1$ 用于存储栈中的元素，而 $q_2$ 用于辅助实现栈的操作。
// - push 操作：将元素压入 q_2，然后将 q_1 中的元素依次弹出并压入 q_2，最后交换 q_1 和 q_2 的引用。时间复杂度 O(n)。 - pop 操作：直接弹出 q_1 的队首元素。时间复杂度 O(1)。 - top 操作：直接返回 q_1 的队首元素。时间复杂度 O(1)。 - empty 操作：判断 q_1 是否为空。时间复杂度 O(1)。 空间复杂度 O(n)。其中 n 是栈中元素的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0225.Implement%20Stack%20using%20Queues/README.md
namespace method1 {
class MyStack {
public:
    MyStack() {
    }

    void push(int x) {
        q2.push(x);
        while (!q1.empty()) {
            q2.push(q1.front());
            q1.pop();
        }
        swap(q1, q2);
    }

    int pop() {
        int x = q1.front();
        q1.pop();
        return x;
    }

    int top() {
        return q1.front();
    }

    bool empty() {
        return q1.empty();
    }

private:
    queue<int> q1;
    queue<int> q2;
};

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack* obj = new MyStack();
 * obj->push(x);
 * int param_2 = obj->pop();
 * int param_3 = obj->top();
 * bool param_4 = obj->empty();
 */
}

using MyStack = method1::MyStack;
