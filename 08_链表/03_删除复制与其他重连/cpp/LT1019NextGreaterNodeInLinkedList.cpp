// LeetCode 1019 · 链表中的下一个更大节点 / Next Greater Node In Linked List · Medium
// 配套笔记  ../LT_1019_链表_链表中的下一个更大节点.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,5]] → [5,5,0]
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #1191
// https://leetcode.cn/problems/next-greater-node-in-linked-list/
// 单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1019.Next%20Greater%20Node%20In%20Linked%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 对每个节点向右扫描第一个更大值需要 $O(n^2)$， $n≤ 10^4$ 偏紧。所求正是「右侧下一个更大元素」，与数组上的经典问题相同。 从右往左维护单调递减栈：栈里是尚未找到更小左邻的候选，当前值会弹出所有不大于它的栈顶，此时栈顶（若存在）就是下一个更大值。 为此先把链表展成数组，再逆序扫一遍填答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1019.Next%20Greater%20Node%20In%20Linked%20List/README.md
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
    vector<int> nextLargerNodes(ListNode* head) {
        vector<int> nums;
        for (; head; head = head->next) {
            nums.push_back(head->val);
        }
        stack<int> stk;
        int n = nums.size();
        vector<int> ans(n);
        for (int i = n - 1; ~i; --i) {
            while (!stk.empty() && stk.top() <= nums[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                ans[i] = stk.top();
            }
            stk.push(nums[i]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
