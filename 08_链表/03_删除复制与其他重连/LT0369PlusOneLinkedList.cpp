// LeetCode 369 · 给单链表加一 / Plus One Linked List · Medium
// 08_链表 / 03_删除复制与其他重连 · 全局 #1452
// https://leetcode.cn/problems/plus-one-linked-list/
// 链表遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0369.Plus%20One%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 链表遍历
// 链表表示的非负整数加一。转成数组再重建需 $O(n)$ 额外空间。进位只影响末尾连续的 $9$。 设哑结点以免最高位进位丢头。一次扫描记下最后一个非 $9$，将其加一，其后一律置 $0$。若哑结点变为 $1$ 则它就是新头。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0369.Plus%20One%20Linked%20List/README.md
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
    ListNode* plusOne(ListNode* head) {
        ListNode* dummy = new ListNode(0, head);
        ListNode* target = dummy;
        for (; head; head = head->next) {
            if (head->val != 9) {
                target = head;
            }
        }
        target->val++;
        for (target = target->next; target; target = target->next) {
            target->val = 0;
        }
        return dummy->val ? dummy : dummy->next;
    }
};
}

// 解法 2 · 迭代
// 代码使用乘除取位、递归调用。 完整实现位于本题的 C++ 文件。返回处 `return sum / 10` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/369.%20Plus%20One%20Linked%20List
namespace method2 {
class Solution {
 public:
  ListNode* plusOne(ListNode* head) {
    if (head == nullptr)
      return new ListNode(1);
    if (addOne(head) == 1)
      return new ListNode(1, head);
    return head;
  }

 private:
  int addOne(ListNode* node) {
    const int carry = node->next ? addOne(node->next) : 1;
    const int sum = node->val + carry;
    node->val = sum % 10;
    return sum / 10;
  }
};
}

// 解法 3 · 代码中的巧妙之处：
// 1. `while (!st.empty() || adder != 0 || carry > 0) `含义： 1. 栈中的元素没遍历完，或者 `adder` 不为 0，那么就继续遍历； 1. 如果栈遍历完了，但是最后留下的进位 `carry != 0`，那么需要把进位也保留到结果中。 2. 取栈顶元素的时候，如果栈已经遍历完了（即 $st.empty()$ ），则认为当前的加数是 $0$ 。 3. 逆序拼接链表的方法：先定义了一个哑结点`dummy` ，然后每次把新构建的链表结点放到 `dummy` 和 `dummy->next` 之间，最后返回结果是 `dummy->next` 。 Java 语言的代码如下：
// 时间复杂度：O(max(N))，N 是链表的长度； 空间复杂度：O(1)，只使用了常数的空间。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/300-399/369.%20Plus%20One%20Linked%20List%20%E7%BB%99%E5%8D%95%E9%93%BE%E8%A1%A8%E5%8A%A0%E4%B8%80.md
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
    ListNode* plusOne(ListNode* head) {
        stack<int> st;
        while (head) {
            st.push(head->val);
            head = head->next;
        }
        int carry = 0;
        ListNode* dummy = new ListNode(0);
        int adder = 1;
        while (!st.empty() || adder != 0 || carry > 0) {
            int digit = 0;
            if (!st.empty()) {
                digit = st.top();
                st.pop();
            }
            int sum = digit + adder + carry;
            carry = sum >= 10 ? 1 : 0;
            sum = sum >= 10 ? sum - 10 : sum;
            ListNode* cur = new ListNode(sum);
            cur->next = dummy->next;
            dummy->next = cur;
            adder = 0;
        }
        return dummy->next;
    }
};
}

using Solution = method1::Solution;
