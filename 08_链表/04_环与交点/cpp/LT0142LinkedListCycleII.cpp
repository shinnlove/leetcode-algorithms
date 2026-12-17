// LeetCode 142 · 环形链表 II / Linked List Cycle II · Medium
// 配套笔记  ../LT_0142_链表_环形链表_II.md
// 相遇后从头和相遇点同步走到环入口。
// 手算样例 1（参数列表 → 参考结果）  [[3,2,0,-4],1] → {"unparsed":"tail connects to node index 1"}
// 自测  两个节点的值相等不能证明引用相同。请用节点身份判断何时真正相遇。
// 08_链表 / 04_环与交点 · 全局 #140
// https://leetcode.cn/problems/linked-list-cycle-ii/
// 快慢指针、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0142.Linked%20List%20Cycle%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/linked-list-cycle-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 快慢指针
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 不但要判断有环，还要返回入环节点。哈希表记下首次出现的节点即可，但进阶要 $O(1)$ 空间。 $n≤ 10^4$。 快慢指针相遇后，一个指针回到头、另一个留在相遇点，两者同速前进，相遇处即入口：头到入口的距离等于相遇点再走回入口的距离。 我们先利用快慢指针判断链表是否有环，如果有环的话，快慢指针一定会相遇，且相遇的节点一定在环中。 如果没有环，快指针会先到达链表尾部，直接返回 `null` 即可。 如果有环，我们再定义一个答案指针 $ans$ 指向链表头部，然后让 $ans$ 和慢指针一起向前走，每次走一步，直到 $ans$ 和慢指针相遇，相遇的节点即为环的入口节点。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表中节点的数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0142.Linked%20List%20Cycle%20II/README.md
namespace method1 {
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
    ListNode* detectCycle(ListNode* head) {
        ListNode* fast = head;
        ListNode* slow = head;
        while (fast && fast->next) {
            slow = slow->next;
            // 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
            fast = fast->next->next;
            if (slow == fast) {
                ListNode* ans = head;
                while (ans != slow) {
                    ans = ans->next;
                    slow = slow->next;
                }
                return ans;
            }
        }
        return nullptr;
    }
};
}

// 解法 2 · 哈希集合
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// If we visit the same node twice, that node must be the start of the cycle. We can track all visited nodes in a set. The first node we encounter that's already in the set is the cycle's entry point. If we reach the end of the list without revisiting any node, there's no cycle.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/linked-list-cycle-ii.md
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
    ListNode* detectCycle(ListNode* head) {
        unordered_set<ListNode*> seen;
        ListNode* cur = head;
        while (cur) {
            if (seen.find(cur) != seen.end()) {
                return cur;
            }
            seen.insert(cur);
            cur = cur->next;
        }
        return nullptr;
    }
};
}

using Solution = method1::Solution;
