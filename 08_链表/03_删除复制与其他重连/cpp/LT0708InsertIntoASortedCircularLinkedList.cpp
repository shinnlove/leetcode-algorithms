// LeetCode 708 · 循环有序列表的插入 / Insert into a Sorted Circular Linked List · Medium
// 配套笔记  ../LT_0708_链表_循环有序列表的插入.md
// 循环链表插入边界：普通升序边可插入夹在两端的值；从最大到最小的断点可插入新最大或新最小。整圈未匹配时所有值可能相等，任选边插入即可。
// 手算样例 1（参数列表 → 参考结果）  [[3,4,1],2] → [3,4,1,2]
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #669
// https://leetcode.cn/problems/insert-into-a-sorted-circular-linked-list/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0708.Insert%20into%20a%20Sorted%20Circular%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 识别有序段和环绕点
// 在非降序的循环链表中插入一个值。节点数可达 $5 × 10^4$，需要在一圈内找到插入缝隙。空表时新节点自环即可。 有序环上存在唯一的「下降沿」：从最大值连回最小值。插入点要么落在某一段升序中间，要么恰好越过这条下降沿（新值不小于最大值或不大于最小值）。 为此用相邻指针 $prev$、 $curr$ 绕环一周，满足上述两种条件之一便停下；若全程单调则插在起点前，循环自然落到最后一对。接上新节点后返回原头。
// 沿环最多走 n 步，时间 O(n)，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0708.Insert%20into%20a%20Sorted%20Circular%20Linked%20List/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* next;

    Node() {}

    Node(int _val) {
        val = _val;
        next = NULL;
    }

    Node(int _val, Node* _next) {
        val = _val;
        next = _next;
    }
};
*/

class Solution {
public:
    Node* insert(Node* head, int insertVal) {
        Node* node = new Node(insertVal);
        if (!head) {
            // 1. 把 node 的后继改为 node。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            node->next = node;
            return node;
        }
        Node *prev = head, *curr = head->next;
        while (curr != head) {
            if ((prev->val <= insertVal && insertVal <= curr->val) || (prev->val > curr->val && (insertVal >= prev->val || insertVal <= curr->val))) break;
            prev = curr;
            curr = curr->next;
        }
        // 2. 把 prev 的后继改为 node。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        prev->next = node;
        node->next = curr;
        return head;
    }
};
}


using Solution = method1::Solution;
