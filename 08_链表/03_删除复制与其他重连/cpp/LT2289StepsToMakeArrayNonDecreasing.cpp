// LeetCode 2289 · 使数组按非递减顺序排列 / Steps to Make Array Non-decreasing · Medium
// 配套笔记  ../LT_2289_链表_使数组按非递减顺序排列.md
// 手算样例 1（参数列表 → 参考结果）  [[5,3,4,4,7,3,6,11,8,5,11]] → 3
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #1663
// https://leetcode.cn/problems/steps-to-make-array-non-decreasing/
// 单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2289.Steps%20to%20Make%20Array%20Non-decreasing/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 每一轮同时删掉所有「左边相邻且严格更大」的元素，问多少轮后数组非递减。 $n ≤ 10^5$，不能真的一轮轮模拟。一个元素被删掉的时刻，取决于它右边连续上升段被左侧更大值「吃掉」需要的步数。 从右往左维护单调栈：栈中是尚未被当前值消灭的下标。弹出时， $dp[i] = max(dp[i]+1, dp[stk.top])$，表示 $i$ 要多一轮才能轮到更远的那个。答案是 $dp$ 的最大值。
// 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2289.Steps%20to%20Make%20Array%20Non-decreasing/README.md
namespace method1 {
class Solution {
public:
    int totalSteps(vector<int>& nums) {
        stack<int> stk;
        int ans = 0, n = nums.size();
        vector<int> dp(n);
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.empty() && nums[i] > nums[stk.top()]) {
                // 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i] = max(dp[i] + 1, dp[stk.top()]);
                ans = max(ans, dp[i]);
                stk.pop();
            }
            stk.push(i);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
