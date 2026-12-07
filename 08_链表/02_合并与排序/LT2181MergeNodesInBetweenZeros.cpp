// LeetCode 2181 · 合并零之间的节点 / Merge Nodes in Between Zeros · Medium
// 08_链表 / 02_合并与排序 · 全局 #1933
// https://leetcode.cn/problems/merge-nodes-in-between-zeros/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2181.Merge%20Nodes%20in%20Between%20Zeros/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 相邻 $0$ 之间的结点值和要合并成一个新结点。链表只前向遍历一次即可完成。 用哑结点与尾指针，在两个 $0$ 之间累加 $s$，遇到 $0$ 就接上值为 $s$ 的新结点并清零。 返回哑结点之后的链表。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2181.Merge%20Nodes%20in%20Between%20Zeros/README.md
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
    ListNode* mergeNodes(ListNode* head) {
        ListNode* dummy = new ListNode();
        ListNode* tail = dummy;
        int s = 0;
        for (ListNode* cur = head->next; cur; cur = cur->next) {
            if (cur->val) {
                s += cur->val;
            } else {
                tail->next = new ListNode(s);
                tail = tail->next;
                s = 0;
            }
        }
        return dummy->next;
    }
};
}

// 解法 2 · 迭代
// 代码使用递归调用。 完整实现位于本题的 C++ 文件。返回处 `return next` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2181.%20Merge%20Nodes%20in%20Between%20Zeros
namespace method2 {
class Solution {
 public:
  ListNode* mergeNodes(ListNode* head) {
    if (head == nullptr)
      return nullptr;
    if (!head->next->val) {
      ListNode* node = new ListNode(head->val);
      node->next = mergeNodes(head->next->next);
      return node;
    }

    ListNode* next = mergeNodes(head->next);
    next->val += head->val;
    return next;
  }
};
}

using Solution = method1::Solution;
