// LeetCode 1802 · 有界数组中指定下标处的最大值 / Maximum Value at a Given Index in a Bounded Array · Medium
// 配套笔记  ../LT_1802_二分查找_有界数组中指定下标处的最大值.md
// 手算样例 1（参数列表 → 参考结果）  [4,2,6] → 2
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1140
// https://leetcode.cn/problems/maximum-value-at-a-given-index-in-a-bounded-array/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1802.Maximum%20Value%20at%20a%20Given%20Index%20in%20a%20Bounded%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 在相邻差至多为 $1$、总和不超过 $maxSum$ 的约束下，要使 $nums[index]$ 尽可能大。若从大到小枚举该位置的取值再构造全数组，单次校验已是 $O(n)$，而取值上界为 $maxSum$，无法承受。 一旦确定 $nums[index]=x$，为使总和最小，两侧应尽量按 $x-1,x-2,\ldots$ 递减，触到 $1$ 后保持为 $1$。该最小和随 $x$ 单调递增，因此可对 $x$ 二分，并用闭式求和判断是否不超过 $maxSum$。函数 $sum(x,cnt)$ 按 $x$ 是否够填满 $cnt$ 个位置分两种情形计算。
// 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M=maxSum。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1802.Maximum%20Value%20at%20a%20Given%20Index%20in%20a%20Bounded%20Array/README.md
namespace method1 {
class Solution {
public:
    int maxValue(int n, int index, int maxSum) {
        auto sum = [](long x, int cnt) {
            return x >= cnt ? (x + x - cnt + 1) * cnt / 2 : (x + 1) * x / 2 + cnt - x;
        };
        int left = 1, right = maxSum;
        while (left < right) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right + 1) >> 1;
            if (sum(mid - 1, index) + sum(mid, n - index) <= maxSum) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
};
}

using Solution = method1::Solution;
