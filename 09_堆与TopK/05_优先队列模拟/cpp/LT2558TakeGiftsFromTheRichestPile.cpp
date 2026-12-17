// LeetCode 2558 · 从数量最多的堆取走礼物 / Take Gifts From the Richest Pile · Easy
// 配套笔记  ../LT_2558_堆与TopK_从数量最多的堆取走礼物.md
// 手算样例 1（参数列表 → 参考结果）  [[25,64,9,4,100],4] → 29
// 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
// 09_堆与TopK / 05_优先队列模拟 · 全局 #1012
// https://leetcode.cn/problems/take-gifts-from-the-richest-pile/
// 优先队列（大根堆）、模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2558.Take%20Gifts%20From%20the%20Richest%20Pile/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（大根堆）
// 每次把当前最多的一堆礼物改成 $⌊\sqrt{\,·\,}⌋$，共 $k$ 次，求剩余总和。每次扫描找最大堆， $k,n≤ 10^3$ 尚可，但堆能直接给出当前最大。 大根堆弹出堆顶、压回其平方根（向下取整），重复 $k$ 次后再求和。Python 用相反数模拟。 我们将数组 $gifts$ 转存到大根堆中，然后循环 $k$ 次，每次取出堆顶元素，将堆顶元素开根号的结果再放入堆中。 最后累加堆中所有元素之和作为答案。
// 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 gifts 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2558.Take%20Gifts%20From%20the%20Richest%20Pile/README.md
namespace method1 {
class Solution {
public:
    long long pickGifts(vector<int>& gifts, int k) {
        make_heap(gifts.begin(), gifts.end());
        while (k--) {
            pop_heap(gifts.begin(), gifts.end());
            gifts.back() = sqrt(gifts.back());
            push_heap(gifts.begin(), gifts.end());
        }
        return accumulate(gifts.begin(), gifts.end(), 0LL);
    }
};
}

// 解法 2 · 模拟
// The most straightforward approach simulates the process exactly as described. Each second, we find the pile with the most gifts, take gifts from it, and leave behind the floor of its square root. After `k` seconds, we sum up all remaining gifts. Finding the maximum each time requires scanning all piles.
// 时间: O(n * k) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md
namespace method2 {
class Solution {
public:
    long long pickGifts(vector<int>& gifts, int k) {
        for (int t = 0; t < k; t++) {
            int maxIdx = 0;
            for (int i = 1; i < gifts.size(); i++) {
                if (gifts[i] > gifts[maxIdx]) {
                    maxIdx = i;
                }
            }
            gifts[maxIdx] = floor(sqrt(gifts[maxIdx]));
        }

        long long sum = 0;
        for (int g : gifts) sum += g;
        return sum;
    }
};
}

// 解法 3 · Max-堆
// Finding the maximum element repeatedly is expensive with a linear scan. A max-heap keeps the largest element at the top, allowing O(log `n`) extraction and insertion. Each second, we pop the maximum, compute its square root, and push the result back. This is much faster when `k` is large relative to `n`.
// 时间: 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md
namespace method3 {
class Solution {
public:
    long long pickGifts(vector<int>& gifts, int k) {
        priority_queue<int> pq(gifts.begin(), gifts.end());

        for (int t = 0; t < k; t++) {
            int n = pq.top(); pq.pop();
            pq.push((int)floor(sqrt(n)));
        }

        long long sum = 0;
        while (!pq.empty()) {
            sum += pq.top(); pq.pop();
        }
        return sum;
    }
};
}

using Solution = method1::Solution;
