// LeetCode 82 · 删除排序链表中的重复元素 II / Remove Duplicates from Sorted List II · Medium
// 配套笔记  ../LT_0082_链表_删除排序链表中的重复元素_II.md
// 整组重复值都要删除。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3,4,4,5]] → [1,2,5]
// 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
// 08_链表 / 01_反转与重连 · 全局 #156
// https://leetcode.cn/problems/remove-duplicates-from-sorted-list-ii/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0082.Remove%20Duplicates%20from%20Sorted%20List%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 用哈希表统计频次，再重建一条只含出现一次的节点，可以得到答案， $n ≤ 300$ 时间也足够。这样做没有利用「已排序、重复必然相邻」，还需要 $O(n)$ 额外空间。 同一值在链表中挤成一段，扫到一段就能决定整段去留。头节点也可能被删除，因此引入哑节点；整段都删时前驱不能跟着前进。为此让 $pre$ 停在上一段保留节点， $cur$ 滑过当前值段：若 $pre.next$ 仍是 $cur$，说明这段只有一个，前驱前进；否则整段丢弃。 我们先创建一个虚拟头节点 $dummy$，令 $dummy.next = head$，然后创建指针 $pre$ 指向 $dummy$，指针 $cur$ 指向 $head$，开始遍历链表。 当 $cur$ 指向的节点值与 $cur.next$ 指向的节点值相同时，我们就让 $cur$ 不断向后移动，直到 $cur$ 指向的节点值与 $cur.next$ 指向的节点值不相同时，停止移动。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0082.Remove%20Duplicates%20from%20Sorted%20List%20II/README.md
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
    ListNode* deleteDuplicates(ListNode* head) {
        // 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        ListNode* dummy = new ListNode(0, head);
        ListNode* pre = dummy;
        ListNode* cur = head;
        while (cur) {
            while (cur->next && cur->next->val == cur->val) {
                cur = cur->next;
            }
            if (pre->next == cur) {
                pre = cur;
            } else {
                pre->next = cur->next;
            }
            cur = cur->next;
        }
        return dummy->next;
    }
};
}

// 解法 2 · 递归
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 注意审题啊，这个distinct的意思并不是去重，而是删除出现次数不止一次的。 去重的可以看这个题：83. Remove Duplicates from Sorted List 使用递归解法，重点在于找出头结点。如果头结点和第二个节点相等，那么需要一直遍历到第一个和head不相等的节点作为新的头结点，再重复这个过程。
// 原链遍历 O(n)，迭代只改 next 为 O(1) 辅助，递归版最坏 O(n) 调用栈。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1-99/82.%20Remove%20Duplicates%20from%20Sorted%20List%20II%20%E5%88%A0%E9%99%A4%E6%8E%92%E5%BA%8F%E9%93%BE%E8%A1%A8%E4%B8%AD%E7%9A%84%E9%87%8D%E5%A4%8D%E5%85%83%E7%B4%A0%20II.md
namespace method2 {
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode(int x) : val(x), next(NULL) {}
 * };
 */
class Solution {
public:
    ListNode* deleteDuplicates(ListNode* head) {
        if (!head || !head->next) {
            return head;
        }
        if (head->val != head->next->val) {
            head->next = deleteDuplicates(head->next);
        } else {
            ListNode* move = head->next;
            while (move && head->val == move->val) {
                move = move->next;
            }
            return deleteDuplicates(move);
        }
        return head;
    }
};
}

// 解法 3 · 哈希计数
// 原链遍历 O(n)，迭代只改 next 为 O(1) 辅助，递归版最坏 O(n) 调用栈。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1-99/82.%20Remove%20Duplicates%20from%20Sorted%20List%20II%20%E5%88%A0%E9%99%A4%E6%8E%92%E5%BA%8F%E9%93%BE%E8%A1%A8%E4%B8%AD%E7%9A%84%E9%87%8D%E5%A4%8D%E5%85%83%E7%B4%A0%20II.md
namespace method3 {
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode(int x) : val(x), next(NULL) {}
 * };
 */
class Solution {
public:
    ListNode* deleteDuplicates(ListNode* head) {
        unordered_map<int, int> m;
        // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        ListNode dummy(0);
        ListNode* dummy_move = &dummy;
        ListNode* move = head;
        while (move) {
            m[move->val]++;
            move = move->next;
        }
        move = head;
        while (move) {
            if (m[move->val] == 1) {
                // 2. 把 dummy_move 的后继改为 move。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                dummy_move->next = move;
                dummy_move = dummy_move->next;
            }
            move = move->next;
        }
        // 3. 把 dummy_move 的后继改为 nullptr。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        dummy_move->next = nullptr;
        return dummy.next;
    }
};
}

using Solution = method1::Solution;
