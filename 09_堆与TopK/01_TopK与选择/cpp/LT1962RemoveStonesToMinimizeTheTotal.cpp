// LeetCode 1962 · 移除石子使总数最小 / Remove Stones to Minimize the Total · Medium
// 09_堆与TopK / 01_TopK与选择 · 全局 #1563
// https://leetcode.cn/problems/remove-stones-to-minimize-the-total/
// 贪心 + 优先队列（大根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（大根堆）
// 每次把某一堆减半向下取整，要让剩余总和最小，应总是操作当前最大堆。 $k$ 次选择用大根堆维护。 堆内存堆石数的相反数，每次把堆顶替换为减半后的值。 $k$ 次后求和取负。
// 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 piles 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md
namespace method1 {
class Solution {
public:
    int minStoneSum(vector<int>& piles, int k) {
        priority_queue<int> pq;
        for (int x : piles) {
            pq.push(x);
        }
        while (k--) {
            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
            int x = pq.top();
            pq.pop();
            pq.push(x - x / 2);
        }
        int ans = 0;
        while (!pq.empty()) {
            ans += pq.top();
            pq.pop();
        }
        return ans;
    }
};
}

// 解法 2 · 堆
// 完整实现位于本题的 C++ 文件。返回处 `return accumulate(cbegin(piles), cend(piles), 0)` 给出了这一版最终取值的位置。
// 时间 O(n + klogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/remove-stones-to-minimize-the-total.cpp
namespace method2 {
// Time:  O(n + klogn)
// Space: O(1)

class Solution {
public:
    int minStoneSum(vector<int>& piles, int k) {
        make_heap(begin(piles), end(piles));
        while (--k >= 0) {
            int x = piles.front();
            pop_heap(begin(piles), end(piles)); piles.pop_back();
            piles.emplace_back((x + 1) / 2);
            push_heap(begin(piles), end(piles));
        }
        return accumulate(cbegin(piles), cend(piles), 0);
    }
};
}

using Solution = method1::Solution;
