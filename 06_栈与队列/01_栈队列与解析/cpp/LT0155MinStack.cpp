// LeetCode 155 · 最小栈 / Min Stack · Medium
// 配套笔记  ../LT_0155_栈与队列_最小栈.md
// 主栈之外保存每个状态的最小值。
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #96
// https://leetcode.cn/problems/min-stack/
// 主栈与同步最小值栈、单栈保存旧最小值哨兵、单栈记录相对最小值的 64 位差值
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0155.Min%20Stack/README.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 主栈与同步最小值栈
// 栈的 $getMin$ 要与 $push/pop$ 一样 $O(1)$。每次扫描栈底是线性的，调用可达 $3× 10^4$。最小值只在入栈更小元素或弹出当前最小时变化，因此再维护一个同步的最小栈：每次压入 $min(x, \text{当前最小})$，弹出时两栈一起弹。 我们用两个栈来实现，其中 `stk1` 用来存储数据，`stk2` 用来存储当前栈中的最小值。初始时，`stk2` 中存储一个极大值。 - 当我们向栈中压入一个元素 $x$ 时，我们将 $x$ 压入 `stk1`，并将 `min(x, stk2[-1])` 压入 `stk2`。 - 当我们从栈中弹出一个元素时，我们将 `stk1` 和 `stk2` 的栈顶元素都弹出。 - 当我们要获取当前栈中的栈顶元素时，我们只需要返回 `stk1` 的栈顶元素即可。 - 当我们要获取当前栈中的最小值时，我们只需要返回 `stk2` 的栈顶元素即可。
// 每个操作的时间复杂度为 O(1)。整体的空间复杂度为 O(n)，其中 n 为栈中元素的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0155.Min%20Stack/README.md
namespace method1 {
class MinStack {
public:
    MinStack() {
        stk2.push(INT_MAX);
    }

    void push(int val) {
        stk1.push(val);
        stk2.push(min(val, stk2.top()));
    }

    void pop() {
        stk1.pop();
        stk2.pop();
    }

    int top() {
        return stk1.top();
    }

    int getMin() {
        return stk2.top();
    }

private:
    stack<int> stk1;
    stack<int> stk2;
};

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack* obj = new MinStack();
 * obj->push(val);
 * obj->pop();
 * int param_3 = obj->top();
 * int param_4 = obj->getMin();
 */
}

// 解法 2 · 单栈保存旧最小值哨兵
// 当新元素不大于当前最小值时，先压入旧最小值，再压新元素。弹出当前最小值时，随后弹出的哨兵恢复旧最小值。相等时也要记录，才能正确处理重复最小值。
// 四个操作均 O(1)，栈占 O(n)，每次 push 最多写两个值。
// 本版依据题面独立实现
namespace method2 {
class MinStack {
    vector<long long>s;long long low=LLONG_MAX;
public:
    void push(int v){if(v<=low){s.push_back(low);low=v;}s.push_back(v);}
    void pop(){long long v=s.back();s.pop_back();if(v==low){low=s.back();s.pop_back();}}
    int top(){return s.back();}
    int getMin(){return low;}
};
}

// 解法 3 · 单栈记录相对最小值的 64 位差值
// 压入 d=x−旧最小值。d<0 表示 x 刷新最小值；弹出时用 当前最小值−d 还原。32 位极值相减可能溢出，Java/C++ 在相减前先提升为 64 位。
// 每个操作 O(1)，每个元素一个差值，共 O(n) 空间。
// 本版依据题面独立实现
namespace method3 {
class MinStack {
    vector<long long>diff;long long low=0;
public:
    void push(int v){if(diff.empty())low=v;long long d=(long long)v-low;diff.push_back(d);if(d<0)low=v;}
    void pop(){auto d=diff.back();diff.pop_back();if(d<0)low-=d;}
    int top(){return low+max(0LL,diff.back());}
    int getMin(){return low;}
};
}

using MinStack = method1::MinStack;
