// LeetCode 2141 · 同时运行 N 台电脑的最长时间 / Maximum Running Time of N Computers · Hard
// 配套笔记  ../LT_2141_二分查找_同时运行_N_台电脑的最长时间.md
// 手算样例 1（参数列表 → 参考结果）  [2,[3,3,3]] → 4
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1053
// https://leetcode.cn/problems/maximum-running-time-of-n-computers/
// 二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2141.Maximum%20Running%20Time%20of%20N%20Computers/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2141.%20Maximum%20Running%20Time%20of%20N%20Computers
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 若能同时运行 $t$ 分钟，则也能运行更短时间，具有单调性。 $t$ 的上界为电量总和，枚举 $t$ 不可行。 一块电池对时长 $t$ 的有效贡献至多为 $t$（同一时刻只能供一台），因此当且仅当 $\sum_i min(b_i,t)≥ n· t$ 时可行。在 $[0,\sum b_i]$ 上二分 $t$。 每次用线性扫描验证中间值，取最大可行 $t$。 我们注意到，如果我们可以让 $n$ 台电脑同时运行 $t$ 分钟，那么我们也可以让 $n$ 台电脑同时运行 $t' ≤ t$ 分钟，这存在着单调性。因此，我们可以使用二分查找的方法找到最大的 $t$。 我们定义二分查找的左边界 $l=0$，右边界 $r=\sum_{i=0}^{n-1} batteries[i]$。每次二分查找的过程中，我们使用一个变量 $mid$ 表示当前的中间值，即 $mid = (l + r + 1) >> 1$。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 M 为所有电池的电量之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2141.Maximum%20Running%20Time%20of%20N%20Computers/README.md
namespace method1 {
class Solution {
public:
    long long maxRunTime(int n, vector<int>& batteries) {
        long long l = 0, r = 0;
        for (int x : batteries) {
            r += x;
        }
        while (l < r) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = (l + r + 1) >> 1;
            long long s = 0;
            for (int x : batteries) {
                s += min(1LL * x, mid);
            }
            if (s >= n * mid) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2141.%20Maximum%20Running%20Time%20of%20N%20Computers
namespace method2 {
class Solution {
 public:
  long long maxRunTime(int n, vector<int>& batteries) {
    long sum = accumulate(batteries.begin(), batteries.end(), 0L);

    // 先使 batteries 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(batteries);

    // The maximum battery is greater than the average, so it can last forever.
    // Reduce the problem from size n to size n - 1.
    while (batteries.back() > sum / n) {
      sum -= batteries.back(), batteries.pop_back();
      --n;
    }

    // If the maximum battery <= average running time, it won't be waste, and so
    // do smaller batteries.
    return sum / n;
  }
};
}

// 解法 3 · 贪心
// 时间 O(nlogm)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-running-time-of-n-computers.cpp
namespace method3 {
// Time:  O(nlogm)
// Space: O(1)

// greedy
class Solution {
public:
    long long maxRunTime(int n, vector<int>& batteries) {
        int64_t total = accumulate(cbegin(batteries), cend(batteries), 0ll);
        make_heap(begin(batteries), end(batteries));
        while (batteries.front() > total / n) {
            --n;
            total -= batteries.front();
            pop_heap(begin(batteries), end(batteries)); batteries.pop_back();
        }
        return total / n;
    }
};
}

using Solution = method1::Solution;
