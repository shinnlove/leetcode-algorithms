// LeetCode 2074 · 反转偶数长度组的节点 / Reverse Nodes in Even Length Groups · Medium
// 配套笔记  ../LT_2074_链表_反转偶数长度组的节点.md
// 手算样例 1（参数列表 → 参考结果）  [[5,2,6,3,9,1,7,3,8,4]] → [5,6,2,3,9,1,4,8,3,7]
// 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
// 08_链表 / 01_反转与重连 · 全局 #1588
// https://leetcode.cn/problems/reverse-nodes-in-even-length-groups/
// 逐项迭代
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2074.%20Reverse%20Nodes%20in%20Even%20Length%20Groups
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2074.%20Reverse%20Nodes%20in%20Even%20Length%20Groups
namespace method1 {
class Solution {
 public:
  ListNode* reverseEvenLengthGroups(ListNode* head) {
    // prev -> (head -> ... -> tail) -> next -> ...
    ListNode dummy(0, head);
    // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
    ListNode* prev = &dummy;
    ListNode* tail = head;
    ListNode* next = head->next;
    int groupLength = 1;

    while (true) {
      if (groupLength % 2 == 1) {
        // 2. 把 prev 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        prev->next = head;
        prev = tail;
      } else {
        // 3. 把 tail 的后继改为 nullptr。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        tail->next = nullptr;
        prev->next = reverse(head);
        // Prev -> (tail -> ... -> head) -> next -> ...
        head->next = next;
        prev = head;
      }
      if (next == nullptr)
        break;
      head = next;
      const auto [theTail, theLength] = getTailAndLength(head, groupLength + 1);
      tail = theTail;
      next = tail->next;
      groupLength = theLength;
    }

    return dummy.next;
  }

 private:
  pair<ListNode*, int> getTailAndLength(ListNode* head, int groupLength) {
    int length = 1;
    ListNode* tail = head;
    while (length < groupLength && tail->next) {
      tail = tail->next;
      ++length;
    }
    return {tail, length};
  }

  ListNode* reverse(ListNode* head) {
    ListNode* prev = nullptr;
    while (head != nullptr) {
      ListNode* next = head->next;
      head->next = prev;
      prev = head;
      head = next;
    }
    return prev;
  }
};
}

using Solution = method1::Solution;
