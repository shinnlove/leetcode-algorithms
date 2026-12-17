// LeetCode 3781 · 二进制交换后的最大分数 / Maximum Score After Binary Swaps · Medium
// 配套笔记  ../LT_3781_堆与TopK_二进制交换后的最大分数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,5,2,3],"01010"] → 7
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1726
// https://leetcode.cn/problems/maximum-score-after-binary-swaps/
// 优先队列（大根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（大根堆）
// `1` 只能与左边的 `0` 交换，因而每个 `1` 可以取到它出现时堆中尚未被取走的最大值。从左到右把 $nums[i]$ 放入大根堆，遇到 `1` 就取出当前堆顶加入答案。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md
namespace method1 {
class Solution {
public:
    long long maximumScore(vector<int>& nums, string s) {
        long long ans = 0;
        // 1. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> pq;
        for (int i = 0; i < nums.size(); i++) {
            int x = nums[i];
            char c = s[i];
            pq.push(x);
            if (c == '1') {
                // 2. 本轮对 ans 的贡献是 pq.top()。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += pq.top();
                pq.pop();
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
