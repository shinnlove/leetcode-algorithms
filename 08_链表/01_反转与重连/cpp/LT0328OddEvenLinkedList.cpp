// LeetCode 328 · 奇偶链表 / Odd Even Linked List · Medium
// 配套笔记  ../LT_0328_链表_奇偶链表.md
// 奇偶按节点位置从 1 起算。保存偶链头供结尾拼接，更新两个尾指针时保持组内相对顺序。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → [1,3,5,2,4]
// 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
// 08_链表 / 01_反转与重连 · 全局 #163
// https://leetcode.cn/problems/odd-even-linked-list/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0328.Odd%20Even%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 按原相对顺序把奇下标结点接到偶下标结点之前。额外数组重串即可，但题目希望 $O(1)$ 空间。 用 $a$、 $b$ 分别钉住奇、偶链尾， $c$ 记下偶链头。反复把 $b$ 的后继接到 $a$ 后、再把新的后继接到 $b$ 后，直到偶链耗尽。最后 $a.next=c$ 接回偶链。 我们可以用两个指针 $a$ 和 $b$ 分别表示奇数节点和偶数节点的尾节点。初始时，指针 $a$ 指向链表的头节点 $head$，指针 $b$ 指向链表的第二个节点 $head.next$。另外，我们用一个指针 $c$ 指向偶数节点的头节点 $head.next$，即指针 $b$ 的初始位置。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度，需要遍历链表一次。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0328.Odd%20Even%20Linked%20List/README.md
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
    ListNode* oddEvenList(ListNode* head) {
        if (!head) {
            return nullptr;
        }
        ListNode* a = head;
        ListNode *b = head->next, *c = b;
        while (b && b->next) {
            a->next = b->next;
            a = a->next;
            b->next = a->next;
            b = b->next;
        }
        // 把 a 的后继改为 c。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        a->next = c;
        return head;
    }
};
}

using Solution = method1::Solution;
