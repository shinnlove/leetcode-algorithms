// LeetCode 1703 · 得到连续 K 个 1 的最少相邻交换次数 / Minimum Adjacent Swaps for K Consecutive Ones · Hard
// 配套笔记  ../LT_1703_滑动窗口_得到连续_K_个_1_的最少相邻交换次数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,0,1,0,1],2] → 1
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1261
// https://leetcode.cn/problems/minimum-adjacent-swaps-for-k-consecutive-ones/
// 前缀和 + 中位数枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1703.Minimum%20Adjacent%20Swaps%20for%20K%20Consecutive%20Ones/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 中位数枚举
// 相邻交换把 $k$ 个 $1$ 聚到连续区间，等价于把这些 $1$ 的下标搬到长度为 $k$ 的目标区间。若对每个窗口枚举目标位置，复杂度过高， $n≤ 10^5$ 需要线性或近似线性做法。 一次相邻交换只改变下标差 $1$，因此总交换次数等于各 $1$ 下标到目标位置的距离之和。该和在目标取这 $k$ 个下标的中位数时最小。 将 $1$ 的下标记入 $arr$ 并做前缀和。枚举窗口中位数 $arr[i]$，用前缀和在 $O(1)$ 内算出左右两侧收到中位数邻域的代价，取最小值。
// 时间复杂度 O(n)，空间复杂度 O(m)。其中 n 和 m 分别为数组 nums 的长度以及数组 nums 中 1 的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1703.Minimum%20Adjacent%20Swaps%20for%20K%20Consecutive%20Ones/README.md
namespace method1 {
class Solution {
public:
    int minMoves(vector<int>& nums, int k) {
        vector<int> arr;
        for (int i = 0; i < nums.size(); ++i) {
            if (nums[i]) {
                arr.push_back(i);
            }
        }
        int m = arr.size();
        long s[m + 1];
        s[0] = 1;
        for (int i = 0; i < m; ++i) {
            s[i + 1] = s[i] + arr[i];
        }
        long ans = 1L << 60;
        int x = (k + 1) / 2;
        int y = k - x;
        for (int i = x - 1; i < m - y; ++i) {
            int j = arr[i];
            long ls = s[i + 1] - s[i + 1 - x];
            long rs = s[i + 1 + y] - s[i + 1];
            long a = (j + j - x + 1L) * x / 2 - ls;
            long b = rs - (j + 1L + j + y) * y / 2;
            // ans 是滚动维护的历史最小值。新候选 a + b 不能改进时保留原值。
            ans = min(ans, a + b);
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-adjacent-swaps-for-k-consecutive-ones.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    int minMoves(vector<int>& nums, int k) {
        vector<int> idxs;
        for (int i = 0; i < size(nums); ++i) {
            if (nums[i]) {
                idxs.emplace_back(i);
            }
        }
        vector<uint64_t> prefix(size(idxs) + 1);
        for (int i = 0; i < size(idxs); ++i) {
            prefix[i + 1] = prefix[i] + idxs[i];
        }
        const auto& score = [&prefix](int i, int j) {
                                return prefix[j + 1] - prefix[i];
                            };
        uint64_t result = numeric_limits<uint64_t>::max();
        for (int i = 0; i < size(idxs) - k + 1; ++i) {
            result = min(result, -score(i, i + k / 2 - 1) + score(i + (k + 1) / 2, i + k - 1));  // take each i+k//2 as median, find min dist to median
        }
        result -= (k / 2) * ((k + 1) / 2);  // rollback extra moves to the expected positions
        return result;
    }
};
}

using Solution = method1::Solution;
