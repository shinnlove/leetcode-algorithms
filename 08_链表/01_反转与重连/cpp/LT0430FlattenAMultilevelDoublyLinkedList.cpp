// LeetCode 430 · 扁平化多级双向链表 / Flatten a Multilevel Doubly Linked List · Medium
// 08_链表 / 01_反转与重连 · 全局 #483
// https://leetcode.cn/problems/flatten-a-multilevel-doubly-linked-list/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0430.Flatten%20a%20Multilevel%20Doubly%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 深度优先展开子链
// 多层双向链表先沿 $child$ 再沿 $next$ 展开，相当于先序。若先走完 $next$ 再接孩子，孩子会落到整条链的末尾。 递归 $preorder(pre,cur)$：先把当前结点接到前驱后面，保存原来的 $next$，再先展开 $child$，把孩子链的尾结点作为新前驱，最后展开保存的 $next$，并清空 $child$。 哑结点承接头结点，展开后把头结点的 $prev$ 置空。必须先保存 $next$，否则孩子展开时会覆盖后继指针。
// n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0430.Flatten%20a%20Multilevel%20Doubly%20Linked%20List/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* prev;
    Node* next;
    Node* child;
};
*/

class Solution {
public:
    Node* flatten(Node* head) {
        flattenGetTail(head);
        return head;
    }

    Node* flattenGetTail(Node* head) {
        Node* cur = head;
        Node* tail = nullptr;

        while (cur) {
            Node* next = cur->next;
            if (cur->child) {
                Node* child = cur->child;
                Node* childTail = flattenGetTail(cur->child);

                cur->child = nullptr;
                cur->next = child;
                child->prev = cur;
                childTail->next = next;

                if (next)
                    next->prev = childTail;

                tail = childTail;
            } else {
                tail = cur;
            }

            cur = next;
        }

        return tail;
    }
};
}

using Solution = method1::Solution;
