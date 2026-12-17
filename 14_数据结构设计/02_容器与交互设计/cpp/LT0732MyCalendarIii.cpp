// LeetCode 732 · 我的日程安排表 III / My Calendar III · Hard
// 配套笔记  ../LT_0732_数据结构设计_我的日程安排表_III.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1912
// https://leetcode.cn/problems/my-calendar-iii/
// 线段树、有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0732.My%20Calendar%20III/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/732.%20My%20Calendar%20III
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 线段树
// 每次预订后要返回当前最大重叠次数，调用不超过 $400$。差分扫描也能做，但每次仍需扫完全部关键点。 与「我的日程 II」相同，这是区间加一后的全局最大覆盖。动态开点线段树维护区间最大值，预订即修改，再查询整段即可。 节点存最大值与懒加标记，值域仍是 $10^9$。单次 $O(log n)$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示日程安排的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0732.My%20Calendar%20III/README.md
namespace method1 {
class Node {
public:
    Node* left;
    Node* right;
    int l;
    int r;
    int mid;
    int v;
    int add;

    Node(int l, int r) {
        this->l = l;
        this->r = r;
        this->mid = (l + r) >> 1;
        this->left = this->right = nullptr;
        v = add = 0;
    }
};

class SegmentTree {
private:
    Node* root;

public:
    SegmentTree() {
        root = new Node(1, 1e9 + 1);
    }

    void modify(int l, int r, int v) {
        modify(l, r, v, root);
    }

    void modify(int l, int r, int v, Node* node) {
        if (l > r) {
            return;
        }
        if (node->l >= l && node->r <= r) {
            node->v += v;
            node->add += v;
            return;
        }
        pushdown(node);
        if (l <= node->mid) {
            modify(l, r, v, node->left);
        }
        if (r > node->mid) {
            modify(l, r, v, node->right);
        }
        pushup(node);
    }

    int query(int l, int r) {
        return query(l, r, root);
    }

    int query(int l, int r, Node* node) {
        if (l > r) {
            return 0;
        }
        if (node->l >= l && node->r <= r) return node->v;
        pushdown(node);
        int v = 0;
        if (l <= node->mid) {
            // 1. v 是滚动维护的历史最大值。新候选 query(l, r, node->left) 不能改进时保留原值。
            v = max(v, query(l, r, node->left));
        }
        if (r > node->mid) {
            // 2. v 是滚动维护的历史最大值。新候选 query(l, r, node->right) 不能改进时保留原值。
            v = max(v, query(l, r, node->right));
        }
        return v;
    }

    void pushup(Node* node) {
        node->v = max(node->left->v, node->right->v);
    }

    void pushdown(Node* node) {
        if (!node->left) {
            node->left = new Node(node->l, node->mid);
        }
        if (!node->right) {
            node->right = new Node(node->mid + 1, node->r);
        }
        if (node->add) {
            Node* left = node->left;
            Node* right = node->right;
            left->v += node->add;
            right->v += node->add;
            left->add += node->add;
            right->add += node->add;
            node->add = 0;
        }
    }
};

class MyCalendarThree {
public:
    SegmentTree* tree;

    MyCalendarThree() {
        tree = new SegmentTree();
    }

    int book(int start, int end) {
        tree->modify(start + 1, end, 1);
        return tree->query(1, 1e9 + 1);
    }
};

/**
 * Your MyCalendarThree object will be instantiated and called as such:
 * MyCalendarThree* obj = new MyCalendarThree();
 * int param_1 = obj->book(start,end);
 */
}

// 解法 2 · 有序集合
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/732.%20My%20Calendar%20III
namespace method2 {
class MyCalendarThree {
 public:
  int book(int start, int end) {
    ++line[start];
    --line[end];

    int ans = 0;
    int activeEvents = 0;

    for (const auto& [_, count] : line) {
      activeEvents += count;
      // ans 是滚动维护的历史最大值。新候选 activeEvents 不能改进时保留原值。
      ans = max(ans, activeEvents);
    }

    return ans;
  }

 private:
  map<int, int> line;
};
}

using MyCalendarThree = method1::MyCalendarThree;
