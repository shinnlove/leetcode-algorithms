// LeetCode 3066 · 超过阈值的最少操作数 II / Minimum Operations to Exceed Threshold Value II · Medium
// 配套笔记  ../LT_3066_堆与TopK_超过阈值的最少操作数_II.md
// 手算样例 1（参数列表 → 参考结果）  [[2,11,10,1,3],10] → 2
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1253
// https://leetcode.cn/problems/minimum-operations-to-exceed-threshold-value-ii/
// 优先队列（小根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3066.Minimum%20Operations%20to%20Exceed%20Threshold%20Value%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（小根堆）
// 每次取最小的两个数 $x ≤ y$，放入 $2x+y$，直到最小值 $≥ k$。 $n ≤ 2 × 10^5$，不能每次线性找最小。 操作总是消耗当前最小的两个，用小根堆即可按定义模拟。 堆化后循环弹出两个、压入 $2x+y$，直到堆顶达到 $k$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3066.Minimum%20Operations%20to%20Exceed%20Threshold%20Value%20II/README.md
namespace method1 {
class Solution {
public:
    int minOperations(vector<int>& nums, int k) {
        using ll = long long;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<ll, vector<ll>, greater<ll>> pq;
        for (int x : nums) {
            pq.push(x);
        }
        int ans = 0;
        for (; pq.size() > 1 && pq.top() < k; ++ans) {
            ll x = pq.top();
            pq.pop();
            ll y = pq.top();
            pq.pop();
            pq.push(x * 2 + y);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
