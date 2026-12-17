// LeetCode 3781 · 二进制交换后的最大分数 / Maximum Score After Binary Swaps · Medium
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
        priority_queue<int> pq;
        for (int i = 0; i < nums.size(); i++) {
            int x = nums[i];
            char c = s[i];
            pq.push(x);
            if (c == '1') {
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                ans += pq.top();
                pq.pop();
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
