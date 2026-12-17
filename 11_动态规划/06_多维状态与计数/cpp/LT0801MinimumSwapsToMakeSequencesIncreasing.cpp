// LeetCode 801 · 使序列递增的最小交换次数 / Minimum Swaps To Make Sequences Increasing · Hard
// 配套笔记  ../LT_0801_动态规划_使序列递增的最小交换次数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,5,4],[1,2,3,7]] → 1
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #770
// https://leetcode.cn/problems/minimum-swaps-to-make-sequences-increasing/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0801.Minimum%20Swaps%20To%20Make%20Sequences%20Increasing/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 每个下标可选择交换或不交换，穷举全部 $2^n$ 方案在 $n≤ 10^5$ 时不可行。某一位置能否保持两条序列严格递增，只取决于它与前一位置在交换后的相对大小。 为此记录做到当前位置且「本位置不换 / 本位置交换」的最少次数。转移按与前一位是否已经递增、以及交叉后是否仍递增分情况讨论；转移只依赖上一位置的两个状态，滚动两个变量即可。 定义 $a$, $b$ 分别表示使得下标 $[0..i]$ 的元素序列严格递增，且第 $i$ 个元素不交换、交换的最小交换次数。下标从 $0$ 开始。 当 $i=0$ 时，有 $a = 0$, $b=1$。
// 时间复杂度 O(n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0801.Minimum%20Swaps%20To%20Make%20Sequences%20Increasing/README.md
namespace method1 {
class Solution {
public:
    int minSwap(vector<int>& nums1, vector<int>& nums2) {
        int a = 0, b = 1, n = nums1.size();
        for (int i = 1; i < n; ++i) {
            int x = a, y = b;
            if (nums1[i - 1] >= nums1[i] || nums2[i - 1] >= nums2[i]) {
                a = y, b = x + 1;
            } else {
                b = y + 1;
                if (nums1[i - 1] < nums2[i] && nums2[i - 1] < nums1[i]) {
                    // a 是滚动维护的历史最小值。新候选 y 不能改进时保留原值。
                    a = min(a, y);
                    b = min(b, x + 1);
                }
            }
        }
        return min(a, b);
    }
};
}

using Solution = method1::Solution;
