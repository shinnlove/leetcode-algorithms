// LeetCode 1721 · 交换链表中的节点 / Swapping Nodes in a Linked List · Medium
// 配套笔记  ../LT_1721_链表_交换链表中的节点.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],2] → [1,4,3,2,5]
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #543
// https://leetcode.cn/problems/swapping-nodes-in-a-linked-list/
// 快慢指针、递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1721.Swapping%20Nodes%20in%20a%20Linked%20List/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swapping-nodes-in-a-linked-list.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 快慢指针
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 要交换正数第 $k$ 个与倒数第 $k$ 个结点的值。先量出长度再二次遍历可行，但可以一次走完。 快指针先走 $k-1$ 步定位第 $k$ 个结点 $p$；再与慢指针同步前进，快指针到末尾时慢指针恰为倒数第 $k$ 个。 交换两结点的值后返回头指针。 我们可以先用快指针 $fast$ 找到链表的第 $k$ 个节点，用指针 $p$ 指向它。然后我们再用慢指针 $slow$ 从链表的头节点出发，快慢指针同时向后移动，当快指针到达链表的最后一个节点时，慢指针 $slow$ 恰好指向倒数第 $k$ 个节点，用指针 $q$ 指向它。此时，我们只需要交换 $p$ 和 $q$ 的值即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1721.Swapping%20Nodes%20in%20a%20Linked%20List/README.md
namespace method1 {
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* swapNodes(ListNode* head, int k) {
        ListNode* fast = head;
        while (--k) {
            fast = fast->next;
        }
        ListNode* slow = head;
        ListNode* p = fast;
        while (fast->next) {
            fast = fast->next;
            slow = slow->next;
        }
        ListNode* q = slow;
        swap(p->val, q->val);
        return head;
    }
};
}

// 解法 2 · 递归
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// Recursion naturally gives us access to positions from both ends. As we recurse, we can count from the start (using a variable incremented before the recursive call) to find the `k`-th node from the beginning. The recursive call returns a count from the end, allowing us to identify the `k`-th node from the end. Once both nodes are found, we swap their values.
// 时间: O(n) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swapping-nodes-in-a-linked-list.md
namespace method2 {
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* swapNodes(ListNode* head, int k) {
        ListNode* left = nullptr;
        ListNode* right = nullptr;
        int startIdx = 0;

        dfs(head, k, startIdx, left, right);

        if (left && right) {
            swap(left->val, right->val);
        }

        return head;
    }

private:
    int dfs(ListNode* node, int k, int& startIdx, ListNode*& left, ListNode*& right) {
        if (!node) {
            return 0;
        }

        startIdx++;
        if (startIdx == k) {
            left = node;
        }

        int endIdx = dfs(node->next, k, startIdx, left, right) + 1;
        if (endIdx == k) {
            right = node;
        }

        return endIdx;
    }
};
}

using Solution = method1::Solution;
