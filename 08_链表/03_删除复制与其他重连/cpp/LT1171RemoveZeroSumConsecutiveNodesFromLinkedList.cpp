// LeetCode 1171 · 从链表中删去总和值为零的连续节点 / Remove Zero Sum Consecutive Nodes from Linked List · Medium
// 配套笔记  ../LT_1171_链表_从链表中删去总和值为零的连续节点.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,-3,3,1]] → [3,1]
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #1081
// https://leetcode.cn/problems/remove-zero-sum-consecutive-nodes-from-linked-list/
// 前缀和 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1171.Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 哈希表
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 连续结点和为 $0$ 当且仅当两处前缀和相等。若每次找到一段就删再重扫，最坏多次遍历。先扫一遍，哈希表记下每个前缀和最后出现的结点；再扫一遍，把 $cur.next$ 接到该前缀和最后结点的后继，中间段落被一次性跳过。哑结点处理从头开始的零和段。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1171.Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List/README.md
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
    ListNode* removeZeroSumSublists(ListNode* head) {
        // 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        ListNode* dummy = new ListNode(0, head);
        unordered_map<int, ListNode*> last;
        ListNode* cur = dummy;
        int s = 0;
        while (cur) {
            s += cur->val;
            last[s] = cur;
            cur = cur->next;
        }
        s = 0;
        cur = dummy;
        while (cur) {
            s += cur->val;
            cur->next = last[s]->next;
            cur = cur->next;
        }
        return dummy->next;
    }
};
}

// 解法 2 · 前缀和
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1171.%20Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List
namespace method2 {
class Solution {
 public:
  ListNode* removeZeroSumSublists(ListNode* head) {
    // 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
    ListNode dummy(0, head);
    int prefix = 0;
    unordered_map<int, ListNode*> prefixToNode;
    prefixToNode[0] = &dummy;

    for (; head; head = head->next) {
      prefix += head->val;
      prefixToNode[prefix] = head;
    }

    prefix = 0;

    for (head = &dummy; head; head = head->next) {
      prefix += head->val;
      head->next = prefixToNode[prefix]->next;
    }

    return dummy.next;
  }
};
}

using Solution = method1::Solution;
