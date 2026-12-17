// LeetCode 445 · 两数相加 II / Add Two Numbers II · Medium
// 配套笔记  ../LT_0445_链表_两数相加_II.md
// 双栈与头插构造：高位在前不能直接从表头相加。两栈让低位先弹出，逐位处理进位，新结果节点头插到答案链；无需反转或修改输入链表。
// 手算样例 1（参数列表 → 参考结果）  [[7,2,4,3],[5,6,4]] → [7,8,0,7]
// 自测  将其中一条链缩短到一个节点，确认它先结束时，余下节点接在哪里。
// 08_链表 / 02_合并与排序 · 全局 #625
// https://leetcode.cn/problems/add-two-numbers-ii/
// 翻转
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0445.Add%20Two%20Numbers%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 翻转
// 链表高位在前，不能像「两数相加」那样直接从头部进位。先反转再加需要再反转回来，改指针较多。 把两条链的值依次压栈，从栈顶（低位）弹出相加，新结点头插到答案前面，进位留到下一轮。栈空仍有进位则再插一位。 栈把低位变成先处理的一端，头插自动得到高位在前的结果，无需三次反转链表。
// 时间复杂度 O(max(m, n))，空间复杂度 O(m + n)。其中 m 和 n 分别为两个链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0445.Add%20Two%20Numbers%20II/README.md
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
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        stack<int> s1;
        stack<int> s2;
        for (; l1; l1 = l1->next) s1.push(l1->val);
        for (; l2; l2 = l2->next) s2.push(l2->val);
        // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        ListNode* dummy = new ListNode();
        int carry = 0;
        while (!s1.empty() || !s2.empty() || carry) {
            int s = carry;
            if (!s1.empty()) {
                // 2. 本轮对 s 的贡献是 s1.top()。手推时保留累加前后的两个值，检查是否多算了一次。
                s += s1.top();
                s1.pop();
            }
            if (!s2.empty()) {
                // 3. 本轮对 s 的贡献是 s2.top()。手推时保留累加前后的两个值，检查是否多算了一次。
                s += s2.top();
                s2.pop();
            }
            // ListNode* node = new ListNode(s % 10, dummy->next);
            // dummy->next = node;
            dummy->next = new ListNode(s % 10, dummy->next);
            carry = s / 10;
        }
        return dummy->next;
    }
};
}

// 解法 2 · Reverse List
// When adding two numbers, we naturally start from the least significant digit. The problem gives us numbers stored with the most significant digit first, so reversing both lists makes the addition straightforward. After reversing, we can walk through both lists simultaneously, adding corresponding digits along with any carry. We build the result by prepending each new digit to our answer, which naturally produces the correct…
// 时间: O(m + n) 空间: O(max(m, n)) for the output list.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-two-numbers-ii.md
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
    ListNode* reverseList(ListNode* head) {
        ListNode* prev = nullptr;
        ListNode* curr = head;
        while (curr) {
            ListNode* temp = curr->next;
            // 1. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
            curr->next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }

public:
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        l1 = reverseList(l1);
        l2 = reverseList(l2);
        ListNode* head = nullptr;
        int carry = 0;

        while (l1 || l2 || carry) {
            int v1 = l1 ? l1->val : 0;
            int v2 = l2 ? l2->val : 0;
            int total = v1 + v2 + carry;
            carry = total / 10;
            ListNode* node = new ListNode(total % 10);
            // 2. 把 node 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            node->next = head;
            head = node;
            l1 = l1 ? l1->next : nullptr;
            l2 = l2 ? l2->next : nullptr;
        }

        return head;
    }
};
}

using Solution = method1::Solution;
