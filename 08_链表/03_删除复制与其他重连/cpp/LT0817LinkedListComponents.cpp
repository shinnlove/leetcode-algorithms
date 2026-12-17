// LeetCode 817 · 链表组件 / Linked List Components · Medium
// 配套笔记  ../LT_0817_链表_链表组件.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3],[0,1,3]] → 2
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #1158
// https://leetcode.cn/problems/linked-list-components/
// 哈希表 + 链表一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0817.Linked%20List%20Components/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 链表一次遍历
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 连通分量是 $nums$ 中值在链表上连续出现的极大段。 $n≤ 10^4$，把 $nums$ 放入集合后沿链表扫一遍即可，无需建图。 跳过不在集合中的结点；每遇到一段在集合中的连续结点计为一个分量，并滑过整段。分量个数即为答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0817.Linked%20List%20Components/README.md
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
    int numComponents(ListNode* head, vector<int>& nums) {
        unordered_set<int> s(nums.begin(), nums.end());
        int ans = 0;
        while (head) {
            while (head && !s.count(head->val)) head = head->next;
            ans += head != nullptr;
            while (head && s.count(head->val)) head = head->next;
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/817.%20Linked%20List%20Components%20%E9%93%BE%E8%A1%A8%E7%BB%84%E4%BB%B6.md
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
    int numComponents(ListNode* head, vector<int>& G) {
        set<int> s(G.begin(), G.end());
        ListNode* p = head;
        int res = 0;
        bool isCon = false;
        while (p) {
            if (s.count(p->val)) {
                if (!isCon) {
                    res ++;
                    isCon = true;
                }
            } else {
                isCon = false;
            }
            p = p->next;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
