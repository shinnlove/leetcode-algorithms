// LeetCode 1290 · 二进制链表转整数 / Convert Binary Number in a Linked List to Integer · Easy
// 配套笔记  ../LT_1290_链表_二进制链表转整数.md
// 遍历链表：链表从高位到低位给出二进制。边走边把已有值左移一位再并上当前位，等价于按位累加。长度不超过 30，不会溢出。不必先收集再换算。
// 手算样例 1（参数列表 → 参考结果）  [[1,0,1]] → 5
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #737
// https://leetcode.cn/problems/convert-binary-number-in-a-linked-list-to-integer/
// 遍历链表、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1290.Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1290.%20Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历链表
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 链表从高位到低位给出二进制。边走边把已有值左移一位再并上当前位，等价于按位累加。长度不超过 $30$，不会溢出。不必先收集再换算。 我们用变量 $ans$ 记录当前的十进制值，初始值为 $0$。 遍历链表，对于每个结点，将 $ans$ 左移一位，然后再或上当前结点的值。遍历结束后， $ans$ 即为十进制值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1290.Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer/README.md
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
    int getDecimalValue(ListNode* head) {
        int ans = 0;
        for (; head; head = head->next) {
            ans = ans << 1 | head->val;
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1290.%20Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer
namespace method2 {
class Solution {
 public:
  int getDecimalValue(ListNode* head) {
    int ans = 0;

    for (; head; head = head->next)
      ans = ans * 2 + head->val;

    return ans;
  }
};
}

using Solution = method1::Solution;
