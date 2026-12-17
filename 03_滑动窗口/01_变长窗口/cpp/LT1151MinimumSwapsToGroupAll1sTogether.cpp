// LeetCode 1151 · 最少交换次数来组合所有的 1 / Minimum Swaps to Group All 1's Together · Medium
// 配套笔记  ../LT_1151_滑动窗口_最少交换次数来组合所有的_1.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,1,0,1]] → 1
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1682
// https://leetcode.cn/problems/minimum-swaps-to-group-all-1s-together/
// 滑动窗口
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1151.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口
// 全部 $1$ 最终要落入某一长度为 $k$ 的窗口， $k$ 为数组中 $1$ 的个数。窗口内 $0$ 的个数即需交换进来的 $1$ 的个数，等价于 $k$ 减窗口内 $1$ 的个数。滑动统计最大窗内 $1$ 数，答案为 $k$ 减该最大值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1151.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together/README.md
namespace method1 {
class Solution {
public:
    int minSwaps(vector<int>& data) {
        int k = 0;
        for (int& v : data) {
            k += v;
        }
        int t = 0;
        for (int i = 0; i < k; ++i) {
            t += data[i];
        }
        int mx = t;
        for (int i = k; i < data.size(); ++i) {
            t += data[i];
            t -= data[i - k];
            // mx 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            mx = max(mx, t);
        }
        return k - mx;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-group-all-1s-together.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int minSwaps(vector<int>& data) {
        const auto& total_count = accumulate(data.cbegin(), data.cend(), 0);
        int result = 0, count = 0, left = 0;
        for (int i = 0; i < data.size(); ++i) {
            // 1. 本轮对 count 的贡献是 data[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            count += data[i];
            if (i - left + 1 > total_count) {
                count -= data[left];
                ++left;
            }
            // 2. result 是滚动维护的历史最大值。新候选 count 不能改进时保留原值。
            result = max(result, count);
        }
        return total_count - result;
    }
};
}

using Solution = method1::Solution;
