// LeetCode 143 · 重排链表 / Reorder List · Medium
// 08_链表 / 01_反转与重连 · 全局 #188
// https://leetcode.cn/problems/reorder-list/
// 快慢指针 + 反转链表 + 合并链表、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0143.Reorder%20List/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 快慢指针 + 反转链表 + 合并链表
// 要把链表重排成 $L_0\to L_n\to L_1\to L_{n-1}…$。放进数组按下标重接是 $O(n)$ 空间。 $n≤ 5× 10^4$。 后半段需要倒序穿插到前半段：快慢指针找到中点并断开，反转后半，再与前半交替合并。三次线性扫描，原地完成。 我们先用快慢指针找到链表的中点，然后将链表的后半部分反转，最后将左右两个链表合并。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0143.Reorder%20List/README.md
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
    void reorderList(ListNode* head) {
        ListNode* fast = head;
        ListNode* slow = head;
        while (fast->next && fast->next->next) {
            slow = slow->next;
            fast = fast->next->next;
        }

        ListNode* cur = slow->next;
        slow->next = nullptr;

        ListNode* pre = nullptr;
        while (cur) {
            ListNode* t = cur->next;
            cur->next = pre;
            pre = cur;
            cur = t;
        }
        cur = head;

        while (pre) {
            ListNode* t = pre->next;
            pre->next = cur->next;
            cur->next = pre;
            cur = pre->next;
            pre = t;
        }
    }
};
}

// 解法 2 · 枚举所有候选
// To reorder the linked list in the pattern: L0 → Ln → L1 → L(n−1) → L2 → ... A straightforward approach is to store all nodes in an array. Once stored, we can easily access nodes from both the start and end using two pointers. By alternately linking nodes from the front (index `i`) and back (index `j`), we can reshape the list in the required order.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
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
    void reorderList(ListNode* head) {
        if (!head) return;

        vector<ListNode*> nodes;
        ListNode* cur = head;
        while (cur) {
            nodes.push_back(cur);
            cur = cur->next;
        }

        int i = 0, j = nodes.size() - 1;
        while (i < j) {
            nodes[i]->next = nodes[j];
            i++;
            if (i >= j) break;
            nodes[j]->next = nodes[i];
            j--;
        }

        nodes[i]->next = nullptr;
    }
};
}

// 解法 3 · 递归
// This recursive approach reorders the list by pairing nodes from the front and back during the recursion unwind phase. The idea is: - Move to the end of the list using recursion. - On the way back up (unwinding), connect the current node from the end (`cur`) to the corresponding node from the front (`root`). - Advance the front pointer (`root`) step-by-step as recursion unwinds. - Stop when the pointers meet or cross. Recurs…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
namespace method3 {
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
    void reorderList(ListNode* head) {
        head = rec(head, head->next);
    }

private:
    ListNode* rec(ListNode* root, ListNode* cur) {
        if (cur == nullptr) {
            return root;
        }

        root = rec(root, cur->next);
        if (root == nullptr) {
            return nullptr;
        }

        ListNode* tmp = nullptr;
        if (root == cur || root->next == cur) {
            cur->next = nullptr;
        } else {
            tmp = root->next;
            root->next = cur;
            cur->next = tmp;
        }

        return tmp;
    }
};
}

using Solution = method1::Solution;
