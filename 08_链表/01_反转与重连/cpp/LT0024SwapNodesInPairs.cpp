// LeetCode 24 · 两两交换链表中的节点 / Swap Nodes in Pairs · Medium
// 配套笔记  ../LT_0024_链表_两两交换链表中的节点.md
// K=2 的局部交换特例。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [2,1,4,3]
// 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
// 08_链表 / 01_反转与重连 · 全局 #141
// https://leetcode.cn/problems/swap-nodes-in-pairs/
// 递归、迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0024.Swap%20Nodes%20in%20Pairs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 题目要求不能修改节点内部的值，必须实际交换指针。节点数不超过 $100$，任何正确的指针接法在时间上都可以接受。 一对节点交换完成后，从原来的第三个节点起与原问题同构，且新头一定是原来的第二个节点。若先处理后面再回头改当前这对，便不必在一次操作里同时维护整条链的全部断点。 因此可以递归：先处理 $head.next.next$，再把当前这对反过来接到那段结果上。空表或仅有一个节点无法成对，作为递归出口直接返回。 我们可以通过递归的方式实现两两交换链表中的节点。 递归的终止条件是链表中没有节点，或者链表中只有一个节点，此时无法进行交换，直接返回该节点。 否则，我们递归交换链表 $head.next.next$，记交换后的头节点为 $t$，然后我们记 $head$ 的下一个节点为 $p$，然后令 $p$ 指向 $head$，而 $head$ 指向 $t$，最后返回 $p$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0024.Swap%20Nodes%20in%20Pairs/README.md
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
    ListNode* swapPairs(ListNode* head) {
        if (!head || !head->next) {
            return head;
        }
        ListNode* t = swapPairs(head->next->next);
        ListNode* p = head->next;
        // 把 p 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        p->next = head;
        head->next = t;
        return p;
    }
};
}

// 解法 2 · 迭代
// 方法一的递归深度与节点对数成正比，额外空间为 $O(n)$。同一对内的指针改写可以在循环中完成，从而将额外空间降至 $O(1)$。 为此设置虚拟头钉住链表起点，用指针 $pre$、 $cur$ 每次处理 $pre$ 后面的两个节点，处理完后前进一对。时间复杂度仍为 $O(n)$。 我们设置一个虚拟头节点 $dummy$，初始时指向 $head$，然后设置两个指针 $pre$ 和 $cur$，初始时 $pre$ 指向 $dummy$，而 $cur$ 指向 $head$。 接下来，我们遍历链表，每次需要交换 $pre$ 后面的两个节点，因此我们先判断 $cur$ 和 $cur.next$ 是否为空，若不为空，则进行交换，否则终止循环。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0024.Swap%20Nodes%20in%20Pairs/README.md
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
    ListNode* swapPairs(ListNode* head) {
        // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        ListNode* dummy = new ListNode(0, head);
        ListNode* pre = dummy;
        ListNode* cur = head;
        while (cur && cur->next) {
            ListNode* t = cur->next;
            cur->next = t->next;
            // 2. 把 t 的后继改为 cur。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            t->next = cur;
            pre->next = t;
            pre = cur;
            cur = cur->next;
        }
        return dummy->next;
    }
};
}

using Solution = method1::Solution;
