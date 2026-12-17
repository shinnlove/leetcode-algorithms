// LeetCode 2807 · 在链表中插入最大公约数 / Insert Greatest Common Divisors in Linked List · Medium
// 配套笔记  ../LT_2807_链表_在链表中插入最大公约数.md
// 手算样例 1（参数列表 → 参考结果）  [[18,6,10,3]] → [18,6,6,2,10,1,3]
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #1876
// https://leetcode.cn/problems/insert-greatest-common-divisors-in-linked-list/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2807.Insert%20Greatest%20Common%20Divisors%20in%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 只需在每对相邻结点之间插入它们的最大公约数，一次顺序扫描即可完成。用 $pre$、 $cur$ 指向相邻结点，插入新结点后把 $pre$ 移到原 $cur$，继续直到链表结束。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 是链表的长度，而 M 是链表中结点的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2807.Insert%20Greatest%20Common%20Divisors%20in%20Linked%20List/README.md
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
    ListNode* insertGreatestCommonDivisors(ListNode* head) {
        ListNode* pre = head;
        for (ListNode* cur = head->next; cur; cur = cur->next) {
            int x = gcd(pre->val, cur->val);
            pre->next = new ListNode(x, cur);
            pre = cur;
        }
        return head;
    }
};
}

using Solution = method1::Solution;
