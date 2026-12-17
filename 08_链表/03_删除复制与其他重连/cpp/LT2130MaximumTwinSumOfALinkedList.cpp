// LeetCode 2130 · 链表最大孪生和 / Maximum Twin Sum of a Linked List · Medium
// 配套笔记  ../LT_2130_链表_链表最大孪生和.md
// 反转一半后计算对应节点最大和。
// 手算样例 1（参数列表 → 参考结果）  [[5,4,2,1]] → 6
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #273
// https://leetcode.cn/problems/maximum-twin-sum-of-a-linked-list/
// 模拟、快慢指针 + 反转链表 + 双指针、Convert To Array
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-twin-sum-of-a-linked-list.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 孪生结点是与对称下标配对的两个值，需要最大和。链表不能按下标随机访问，若反复走链表定位配对，时间为二次。 将值收入数组后，下标 $i$ 与 $n-1-i$ 可直接相加， $n$ 为偶数且至多 $10^5$，线性额外空间可接受。 遍历存入数组，再对前一半下标取 $s[i]+s[-(i+1)]$ 的最大值。 我们可以将链表中的节点值依次存入数组中，然后使用双指针分别指向数组的开头和结尾，计算每对孪生节点的孪生和，取最大值即为答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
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
    int pairSum(ListNode* head) {
        vector<int> s;
        for (; head != nullptr; head = head->next) s.push_back(head->val);
        int ans = 0, n = s.size();
        // ans 是滚动维护的历史最大值。新候选 s[i] + s[n - i - 1] 不能改进时保留原值。
        for (int i = 0; i < (n >> 1); ++i) ans = max(ans, s[i] + s[n - i - 1]);
        return ans;
    }
};
}

// 解法 2 · 快慢指针 + 反转链表 + 双指针
// 方法一使用了 $O(n)$ 数组。若要求常数空间，则需在链表上完成配对。 快慢指针找到中点后切断，反转后半段，再与前半段同步前进，孪生和即为对应结点值之和。 反转在原地完成，空间降为 $O(1)$。
// 时间复杂度 O(n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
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
    int pairSum(ListNode* head) {
        ListNode* slow = head;
        ListNode* fast = head->next;
        while (fast && fast->next) {
            slow = slow->next;
            // 1. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
            fast = fast->next->next;
        }
        ListNode* pa = head;
        ListNode* q = slow->next;
        // 2. 把 slow 的后继改为 nullptr。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        slow->next = nullptr;
        ListNode* pb = reverse(q);
        int ans = 0;
        while (pa) {
            // 3. ans 是滚动维护的历史最大值。新候选 pa->val + pb->val 不能改进时保留原值。
            ans = max(ans, pa->val + pb->val);
            pa = pa->next;
            pb = pb->next;
        }
        return ans;
    }

    ListNode* reverse(ListNode* head) {
        ListNode* dummy = new ListNode();
        ListNode* curr = head;
        while (curr) {
            ListNode* next = curr->next;
            curr->next = dummy->next;
            dummy->next = curr;
            curr = next;
        }
        return dummy->next;
    }
};
}

// 解法 3 · 转存数组后排序
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// A twin sum pairs the `i`-th node from the start with the `i`-th node from the end. Since linked lists do not support random access, we first convert the list into an array. With an array, we can use two pointers starting at opposite ends to easily compute each twin sum and track the maximum.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-twin-sum-of-a-linked-list.md
namespace method3 {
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
    int pairSum(ListNode* head) {
        vector<int> arr;
        ListNode* cur = head;

        while (cur) {
            arr.push_back(cur->val);
            cur = cur->next;
        }

        int i = 0, j = arr.size() - 1, res = 0;
        while (i < j) {
            // res 是滚动维护的历史最大值。新候选 arr[i] + arr[j] 不能改进时保留原值。
            res = max(res, arr[i] + arr[j]);
            i++;
            j--;
        }

        return res;
    }
};
}

using Solution = method1::Solution;
