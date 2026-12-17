// LeetCode 1429 · 第一个唯一数字 / First Unique Number · Medium
// 配套笔记  ../LT_1429_数据结构设计_第一个唯一数字.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1235
// https://leetcode.cn/problems/first-unique-number/
// 哈希表 + 双端队列、Queue and 哈希表 of Unique-Status、LinkedHashSet for Queue, and 哈希表 of Unique-Statuses
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1429.First%20Unique%20Number/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-number.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 双端队列
// 需要在多次 `add` 后仍能 $O(1)$ 回答「最早出现且只出现一次的数」。仅用计数器无法保留出现顺序，仅用队列则删除中间重复元素不便。 计数器记录频次，`OrderedDict` 按首次成为唯一的顺序保存当前频次为 $1$ 的键。`add` 时若频次变为 $1$ 则插入，变为 $2$ 则删除；`showFirstUnique` 取字典的第一个键。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1429.First%20Unique%20Number/README.md
namespace method1 {
class FirstUnique {
public:
    FirstUnique(vector<int>& nums) {
        for (int& v : nums) {
            ++cnt[v];
            q.push_back(v);
        }
    }

    int showFirstUnique() {
        while (q.size() && cnt[q.front()] != 1) q.pop_front();
        return q.size() ? q.front() : -1;
    }

    void add(int value) {
        ++cnt[value];
        q.push_back(value);
    }

private:
    unordered_map<int, int> cnt;
    deque<int> q;
};

/**
 * Your FirstUnique object will be instantiated and called as such:
 * FirstUnique* obj = new FirstUnique(nums);
 * int param_1 = obj->showFirstUnique();
 * obj->add(value);
 */
}

// 解法 2 · Queue and 哈希表 of Unique-Status
// We can speed up uniqueness checks by maintaining a hash map that tracks whether each number is unique. The queue preserves insertion order. When showing the first unique, we pop non-unique elements from the front of the queue until we find a unique one or the queue is empty.
// 时间: 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-number.md
namespace method2 {
class FirstUnique {
private:
    queue<int> q;
    unordered_map<int, bool> isUnique;

public:
    FirstUnique(vector<int>& nums) {
        for (int num : nums) {
            this->add(num);
        }
    }

    int showFirstUnique() {
        while (!q.empty() && !isUnique[q.front()]) {
            q.pop();
        }

        if (!q.empty()) {
            return q.front();
        }

        return -1;
    }

    void add(int value) {
        if (isUnique.find(value) == isUnique.end()) {
            isUnique[value] = true;
            q.push(value);
        } else {
            isUnique[value] = false;
        }
    }
};
}

// 解法 3 · LinkedHashSet for Queue, and 哈希表 of Unique-Statuses
// Instead of lazily removing non-unique elements during `showFirstUnique()`, we can eagerly remove them when they become non-unique. Using a LinkedHashSet (or OrderedDict) allows O(1) removal by value while preserving insertion order. This makes `showFirstUnique()` a true O(1) operation.
// 时间: 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-number.md
namespace method3 {
class FirstUnique {
private:
    std::list<int> setQueue;
    std::unordered_map<int, std::list<int>::iterator> queuePosition;
    std::unordered_map<int, bool> isUnique;

public:
    FirstUnique(vector<int>& nums) {
        for (int num : nums) {
            this->add(num);
        }
    }

    int showFirstUnique() {
        // If the queue contains values, we need to get the first one from it.
        // We can do this by making an iterator, and getting its first item.
        if (!setQueue.empty()) {
            return setQueue.front();
        }
        return -1;
    }

    void add(int value) {
        // Case 1: This value is not yet in the data structure.
        // It should be ADDED.
        if (isUnique.find(value) == isUnique.end()) {
            isUnique[value] = true;
            setQueue.push_back(value);
            queuePosition[value] = std::prev(setQueue.end());
        // Case 2: This value has been seen once, so is now becoming
        // non-unique. It should be REMOVED.
        } else if (isUnique[value]) {
            isUnique[value] = false;
            setQueue.erase(queuePosition[value]);
            queuePosition.erase(value);
        }
    }
};
}

using FirstUnique = method1::FirstUnique;
