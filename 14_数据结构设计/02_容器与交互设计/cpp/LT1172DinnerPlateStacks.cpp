// LeetCode 1172 · 餐盘栈 / Dinner Plate Stacks · Hard
// 配套笔记  ../LT_1172_数据结构设计_餐盘栈.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1826
// https://leetcode.cn/problems/dinner-plate-stacks/
// 栈数组 + 有序集合、堆、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1172.Dinner%20Plate%20Stacks/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1172.%20Dinner%20Plate%20Stacks
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈数组 + 有序集合
// `push` 必须落在最左侧未满栈，`pop` 落在最右侧非空栈，另可指定栈弹出。若每次从左扫描未满栈，操作次数大时偏慢。用栈数组存盘子，有序集合存未满下标，则最左未满为集合最小元；弹出后若成为未满则加回，最右空栈则收缩数组，保证 `pop` 对应最后一个非空栈。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为操作次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1172.Dinner%20Plate%20Stacks/README.md
namespace method1 {
class DinnerPlates {
public:
    DinnerPlates(int capacity) {
        this->capacity = capacity;
    }

    void push(int val) {
        if (notFull.empty()) {
            stacks.emplace_back(stack<int>());
            stacks.back().push(val);
            // 边界自测  令 capacity 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (capacity > 1) {
                notFull.insert(stacks.size() - 1);
            }
        } else {
            int index = *notFull.begin();
            stacks[index].push(val);
            if (stacks[index].size() == capacity) {
                notFull.erase(index);
            }
        }
    }

    int pop() {
        return popAtStack(stacks.size() - 1);
    }

    int popAtStack(int index) {
        if (index < 0 || index >= stacks.size() || stacks[index].empty()) {
            return -1;
        }
        int val = stacks[index].top();
        stacks[index].pop();
        if (index == stacks.size() - 1 && stacks[index].empty()) {
            while (!stacks.empty() && stacks.back().empty()) {
                notFull.erase(stacks.size() - 1);
                stacks.pop_back();
            }
        } else {
            notFull.insert(index);
        }
        return val;
    }

private:
    int capacity;
    vector<stack<int>> stacks;
    set<int> notFull;
};

/**
 * Your DinnerPlates object will be instantiated and called as such:
 * DinnerPlates* obj = new DinnerPlates(capacity);
 * obj->push(val);
 * int param_2 = obj->pop();
 * int param_3 = obj->popAtStack(index);
 */
}

// 解法 2 · 堆、栈
// 时间 Constructor: O(1) push(val: int): O(log n) pop(): O(log n) popAtStack(index: int): O(log n)，空间 O(／push()／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1172.%20Dinner%20Plate%20Stacks
namespace method2 {
class DinnerPlates {
 public:
  DinnerPlates(int capacity) : capacity(capacity) {
    minHeap.push(0);
  }

  void push(int val) {
    const int index = minHeap.top();
    // Add a new stack on demand.
    if (index == stacks.size())
      stacks.push_back({});
    // Push the new value.
    stacks[index].push(val);
    // If the stack pushed is full, remove its candidacy from `minHeap`.
    if (stacks[index].size() == capacity) {
      minHeap.pop();
      // If `minHeap` is empty, the next available stack index is |stacks|.
      if (minHeap.empty())
        minHeap.push(stacks.size());
    }
  }

  int pop() {
    // Remove empty stacks from the back.
    while (!stacks.empty() && stacks.back().empty())
      stacks.pop_back();
    if (stacks.empty())
      return -1;
    return popAtStack(stacks.size() - 1);
  }

  int popAtStack(int index) {
    if (index >= stacks.size() || stacks[index].empty())
      return -1;
    // If the stack is going to have space, add its candiday to `minHeap`.
    if (stacks[index].size() == capacity)
      minHeap.push(index);
    const int val = stacks[index].top();
    stacks[index].pop();
    return val;
  }

 private:
  const int capacity;
  vector<stack<int>> stacks;
  // the minimum indices of the stacks to push
  priority_queue<int, vector<int>, greater<>> minHeap;
};
}

using DinnerPlates = method1::DinnerPlates;
