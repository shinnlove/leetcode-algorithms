// LeetCode 950 · 按递增顺序显示卡牌 / Reveal Cards In Increasing Order · Medium
// 配套笔记  ../LT_0950_栈与队列_按递增顺序显示卡牌.md
// 手算样例 1（参数列表 → 参考结果）  [[17,13,11,2,3,5,7]] → [2,13,3,11,5,17,7]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1260
// https://leetcode.cn/problems/reveal-cards-in-increasing-order/
// 队列模拟、模拟 Using 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0950.Reveal%20Cards%20In%20Increasing%20Order/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reveal-cards-in-increasing-order.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 队列模拟
// 揭示过程是“取出队首、把新队首放到队尾”。正向模拟需要知道初始排列，而目标是递增揭示。把过程反过来：对已排序的牌从大到小，先把当前队尾转到队首（若队列非空），再把该牌插入队首，即得到初始牌序。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 deck 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0950.Reveal%20Cards%20In%20Increasing%20Order/README.md
namespace method1 {
class Solution {
public:
    vector<int> deckRevealedIncreasing(vector<int>& deck) {
        sort(deck.rbegin(), deck.rend());
        deque<int> q;
        for (int v : deck) {
            if (!q.empty()) {
                q.push_front(q.back());
                q.pop_back();
            }
            q.push_front(v);
        }
        return vector<int>(q.begin(), q.end());
    }
};
}

// 解法 2 · 模拟 Using 双指针
// Instead of using a queue or deque, we can simulate the assignment directly on the result array. We track which positions are still empty and use a skip flag to alternate between placing a card and skipping a position (mirroring the reveal process). This approach uses constant extra space beyond the result array.
// 时间: O(n log n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reveal-cards-in-increasing-order.md
namespace method2 {
class Solution {
public:
    vector<int> deckRevealedIncreasing(vector<int>& deck) {
        int n = deck.size();
        vector<int> res(n, 0);
        bool skip = false;
        int deckIndex = 0, i = 0;

        // 先把 deck 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(deck.begin(), deck.end());

        while (deckIndex < n) {
            if (res[i] == 0) {
                if (!skip) {
                    res[i] = deck[deckIndex++];
                }
                skip = !skip;
            }
            i = (i + 1) % n;
        }

        return res;
    }
};
}

// 解法 3 · 模拟 Using Queue - I
// The reveal process takes the top card, then moves the next card to the bottom. To arrange cards so they reveal in increasing order, we simulate this process in reverse by tracking positions. We use a queue of indices representing available positions. As we assign sorted values in order, each assignment follows the reveal pattern: take the front index, then rotate the next index to the back.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reveal-cards-in-increasing-order.md
namespace method3 {
class Solution {
public:
    vector<int> deckRevealedIncreasing(vector<int>& deck) {
        // 直接重排 deck 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(deck.begin(), deck.end());
        int n = deck.size();
        vector<int> res(n);
        queue<int> q;

        for (int i = 0; i < n; i++) {
            q.push(i);
        }

        for (int num : deck) {
            int i = q.front();
            q.pop();
            res[i] = num;
            if (!q.empty()) {
                q.push(q.front());
                q.pop();
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
