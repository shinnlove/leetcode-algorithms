// LeetCode 2551 · 将珠子放入背包中 / Put Marbles in Bags · Hard
// 配套笔记  ../LT_2551_堆与TopK_将珠子放入背包中.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,5,1],2] → 4
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #611
// https://leetcode.cn/problems/put-marbles-in-bags/
// 问题转化 + 排序、动态规划 (自顶向下)、堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2551.Put%20Marbles%20in%20Bags/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 问题转化 + 排序
// 把大理石按顺序分成 $k$ 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 $w_i+w_{i+1}$ 上加一次。 因此切点互不影响。把所有相邻和排序，最大的 $k-1$ 个之和减去最小的 $k-1$ 个之和即为两端固定贡献抵消后的差值。 我们可以将问题转化为：将数组 `weights` 分成 $k$ 个连续的子数组，也就是说，我们要找到 $k-1$ 个分割点，每个分割点的价格是分割点左右两个元素的和，求最大的 $k-1$ 个分割点的价格之和与最小的 $k-1$ 个分割点的价格之和的差值，即为答案。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 weights 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2551.Put%20Marbles%20in%20Bags/README.md
namespace method1 {
class Solution {
public:
    long long putMarbles(vector<int>& weights, int k) {
        int n = weights.size();
        vector<int> arr(n - 1);
        for (int i = 0; i < n - 1; ++i) {
            arr[i] = weights[i] + weights[i + 1];
        }
        // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        long long ans = 0;
        for (int i = 0; i < k - 1; ++i) {
            ans -= arr[i];
            // 2. 本轮对 ans 的贡献是 arr[n - 2 - i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += arr[n - 2 - i];
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// 以 dfs(0, k - 1, weights, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// We need to partition marbles into k bags and find the difference between maximum and minimum possible scores. Each bag's cost is the sum of its first and last marble weights. Using memoization, we can explore all possible partition points. At each position, we decide whether to make a cut (starting a new bag) or continue the current bag, tracking both max and min scores simultaneously.
// 时间: O(n * k) 空间: O(n * k)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
namespace method2 {
class Solution {
public:
    unordered_map<string, pair<long long, long long>> cache;

    long long putMarbles(vector<int>& weights, int k) {
        int n = weights.size();
        auto ans = dfs(0, k - 1, weights, n);
        return ans.first - ans.second;
    }

    pair<long long, long long> dfs(int i, int k, vector<int>& weights, int n) {
        string key = to_string(i) + "," + to_string(k);
        if (cache.count(key)) return cache[key];
        if (k == 0) return {0LL, 0LL};
        if (i == n - 1 || n - i - 1 < k) {
            return {-1000000000000000LL, 1000000000000000LL};
        }

        pair<long long, long long> res = {0LL, 1000000000000000LL};

        auto cur = dfs(i + 1, k - 1, weights, n);
        res.first = max(res.first, (long long)weights[i] + weights[i + 1] + cur.first);
        res.second = min(res.second, (long long)weights[i] + weights[i + 1] + cur.second);

        cur = dfs(i + 1, k, weights, n);
        res.first = max(res.first, cur.first);
        res.second = min(res.second, cur.second);

        return cache[key] = res;
    }
};
}

// 解法 3 · 堆
// Instead of sorting all adjacent pair sums, we can use two heaps to efficiently track just the k-1 largest and k-1 smallest values. A min-heap keeps the k-1 largest sums (evicting smaller ones), while a max-heap keeps the k-1 smallest sums (evicting larger ones). This is more efficient when k is small relative to n.
// 时间: O(n log k) 空间: O(k)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
namespace method3 {
class Solution {
public:
    long long putMarbles(vector<int>& weights, int k) {
        if (k == 1) return 0LL;

        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> minHeap;
        priority_queue<int> maxHeap;

        for (int i = 0; i < weights.size() - 1; ++i) {
            int split = weights[i] + weights[i + 1];

            if ((int)minHeap.size() < k - 1) minHeap.push(split);
            else if (split > minHeap.top()) {
                minHeap.pop();
                minHeap.push(split);
            }

            if ((int)maxHeap.size() < k - 1) maxHeap.push(split);
            else if (split < maxHeap.top()) {
                maxHeap.pop();
                maxHeap.push(split);
            }
        }

        long long maxScore = 0, minScore = 0;
        while (!minHeap.empty()) {
            maxScore += minHeap.top();
            minHeap.pop();
        }
        while (!maxHeap.empty()) {
            minScore += maxHeap.top();
            maxHeap.pop();
        }

        return maxScore - minScore;
    }
};
}

using Solution = method1::Solution;
