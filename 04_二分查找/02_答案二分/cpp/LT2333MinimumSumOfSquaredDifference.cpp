// LeetCode 2333 · 最小差值平方和 / Minimum Sum of Squared Difference · Medium
// 配套笔记  ../LT_2333_二分查找_最小差值平方和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2,10,20,19],0,0] → 579
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #602
// https://leetcode.cn/problems/minimum-sum-of-squared-difference/
// 贪心 + 计数、贪心 + Max-堆 (Amortized)、贪心 + Max-堆 (Grouped by Count)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2333.Minimum%20Sum%20of%20Squared%20Difference/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 计数
// 对任一位置做一次 $\pm 1$，无论改的是 $nums1$ 还是 $nums2$，都只是把该位置的绝对差值减一，因此 $k_1$ 与 $k_2$ 可以合成总预算 $k$。 $n ≤ 10^5$，预算最高到 $2 × 10^9$，按次模拟或用堆维护当前最大值都会超时。 平方严格凸，同一次操作减在更大的差值上，平方和下降更多，所以应当总是削当前最大的差值。差值本身不超过 $10^5$，相等的差值可以整层下移。 统计每个差值的出现次数后从大到小扫描：预算够覆盖整层，就把这一层全部并入下一层；否则用完剩余预算并停止。所有差值之和不超过 $k$ 时，答案为 $0$。 我们令 $k = k_1 + k_2$，并计算每个位置的差值 $d_i = |nums1_i - nums2_i|$。若这些差值之和不超过 $k$，则可以把它们全部降为 $0$，答案为 $0$。 否则用数组 $cnt$ 记录每个差值出现的次数，记最大差值为 $m$。
// 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组长度， M 是差值的最大值，本题中 M ≤ 10^5。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2333.Minimum%20Sum%20of%20Squared%20Difference/README.md
namespace method1 {
class Solution {
public:
    long long minSumSquareDiff(vector<int>& nums1, vector<int>& nums2, int k1, int k2) {
        int k = k1 + k2;
        long long s = 0;
        int mx = 0;
        vector<int> cnt(100001);
        for (int i = 0; i < nums1.size(); ++i) {
            int v = abs(nums1[i] - nums2[i]);
            ++cnt[v];
            // 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v;
            mx = max(mx, v);
        }
        if (s <= k) {
            return 0;
        }
        for (int v = mx; v > 0 && k > 0; --v) {
            if (cnt[v] == 0) {
                continue;
            }
            int take = min(cnt[v], k);
            k -= take;
            cnt[v] -= take;
            cnt[v - 1] += take;
        }
        long long ans = 0;
        for (int v = 0; v <= mx; ++v) {
            ans += 1LL * v * v * cnt[v];
        }
        return ans;
    }
};
}

// 解法 2 · 贪心 + Max-堆 (Amortized)
// 时间: O(n log V log n) (amortized) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
namespace method2 {
class Solution {
public:
    long long minSumSquareDiff(vector<int>& nums1, vector<int>& nums2, int k1, int k2) {
        int n = nums1.size();
        long long K = (long long) k1 + k2;
        // 1. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> maxHeap;
        long long total = 0;
        for (int i = 0; i < n; i++) {
            int d = abs(nums1[i] - nums2[i]);
            maxHeap.push(d);
            // 2. 本轮对 total 的贡献是 d。手推时保留累加前后的两个值，检查是否多算了一次。
            total += d;
        }
        if (K > total) return 0;

        while (K > 0) {
            int curr = maxHeap.top();
            maxHeap.pop();
            long long cycleGap = max(K / n, 1LL);
            maxHeap.push((int) (curr - cycleGap));
            K -= cycleGap;
        }

        long long res = 0;
        while (!maxHeap.empty()) {
            long long d = maxHeap.top();
            maxHeap.pop();
            res += d * d;
        }
        return res;
    }
};
}

// 解法 3 · 贪心 + Max-堆 (Grouped by Count)
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
namespace method3 {
class Solution {
public:
    long long minSumSquareDiff(vector<int>& nums1, vector<int>& nums2, int k1, int k2) {
        int n = nums1.size();
        vector<int> diffs(n);
        long long sumSq = 0;
        for (int i = 0; i < n; i++) {
            diffs[i] = abs(nums1[i] - nums2[i]);
            sumSq += (long long) diffs[i] * diffs[i];
        }

        long long k = (long long) k1 + k2;
        if (sumSq <= k) return 0;

        unordered_map<int, long long> count;
        for (int d : diffs) count[d]++;

        priority_queue<pair<int, long long>> maxHeap;
        for (auto& [val, cnt] : count) maxHeap.push({val, cnt});

        while (k > 0 && !maxHeap.empty()) {
            auto [val, cnt] = maxHeap.top();
            maxHeap.pop();
            int nxt = maxHeap.empty() ? 0 : maxHeap.top().first;

            long long reducible = cnt * (long long) (val - nxt);
            // 边界自测  令 k 恰好等于 reducible，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (k >= reducible) {
                k -= reducible;
                if (!maxHeap.empty() && maxHeap.top().first == nxt) {
                    auto nxtGroup = maxHeap.top();
                    maxHeap.pop();
                    maxHeap.push({nxt, nxtGroup.second + cnt});
                } else if (nxt > 0) {
                    maxHeap.push({nxt, cnt});
                }
            } else {
                long long q = k / cnt, r = k % cnt;
                int newVal = (int) (val - q);
                if (r > 0) maxHeap.push({newVal - 1, r});
                if (cnt - r > 0) maxHeap.push({newVal, cnt - r});
                k = 0;
            }
        }

        long long res = 0;
        while (!maxHeap.empty()) {
            auto [val, cnt] = maxHeap.top();
            maxHeap.pop();
            res += (long long) val * val * cnt;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
