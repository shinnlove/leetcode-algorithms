// LeetCode 2816 · 翻倍以链表形式表示的数字 / Double a Number Represented as a Linked List · Medium
// 08_链表 / 01_反转与重连 · 全局 #1302
// https://leetcode.cn/problems/double-a-number-represented-as-a-linked-list/
// 翻转链表 + 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2816.Double%20a%20Number%20Represented%20as%20a%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 翻转链表 + 模拟
// 链表从高位指向低位，直接自左向右倍乘不便处理进位。先将链表翻转使低位在前，按乘法模拟进位，再翻转回去。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2816.Double%20a%20Number%20Represented%20as%20a%20Linked%20List/README.md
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
    ListNode* doubleIt(ListNode* head) {
        head = reverse(head);
        ListNode* dummy = new ListNode();
        ListNode* cur = dummy;
        int mul = 2, carry = 0;
        while (head) {
            int x = head->val * mul + carry;
            carry = x / 10;
            cur->next = new ListNode(x % 10);
            cur = cur->next;
            head = head->next;
        }
        if (carry) {
            cur->next = new ListNode(carry);
        }
        return reverse(dummy->next);
    }

    ListNode* reverse(ListNode* head) {
        ListNode* dummy = new ListNode();
        ListNode* cur = head;
        while (cur) {
            ListNode* next = cur->next;
            cur->next = dummy->next;
            dummy->next = cur;
            cur = next;
        }
        return dummy->next;
    }
};
}

// 解法 2 · 链表
// 与首解相比，省去反转顺序、递归调用。 完整实现位于本题的 C++ 文件。返回处 `return head` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/double-a-number-represented-as-a-linked-list.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// linked list
class Solution {
public:
    ListNode* doubleIt(ListNode* head) {
        if (head->val >= 5) {
            head = new ListNode(0, head);
        }
        for (auto curr = head; curr; curr = curr->next) {
            curr->val = (curr->val * 2) % 10;
            if (curr->next && curr->next->val >= 5) {
                ++curr->val;
            }
        }
        return head;
    }
};
}

using Solution = method1::Solution;
