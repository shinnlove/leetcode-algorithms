// LeetCode 628 · 三个数的最大乘积 / Maximum Product of Three Numbers · Easy
// 配套笔记  ../LT_0628_数学与数论_三个数的最大乘积.md
// 最大乘积可能来自三个最大值或两个最小负数。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,-3]] → -6
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #353
// https://leetcode.cn/problems/maximum-product-of-three-numbers/
// 排序 + 分类讨论、一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 分类讨论
// 三个数乘积的最大者，可能来自三个最大正数，也可能来自两个绝对值很大的负数再乘最大正数。 $n≤ 10^4$，排序后分类即可。 排序后比较 $nums[-1]× nums[-2]× nums[-3]$ 与 $nums[-1]× nums[0]× nums[1]$，覆盖全正、全负与正负并存。 我们先对数组 $nums$ 进行排序，接下来分两种情况讨论： - 如果 $nums$ 中全是非负数或者全是非正数，那么答案即为最后三个数的乘积，即 $nums[n-1] × nums[n-2] × nums[n-3]$； - 如果 $nums$ 中既有正数也有负数，那么答案可能是两个最小负数和一个最大整数的乘积，即 $nums[n-1] × nums[0] × nums[1]$；也可能是最后三个数的乘积，即 $nums[n-1] × nums[n-2] × nums[n-3]$。 最后返回两种情况的最大值即可。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
namespace method1 {
class Solution {
public:
    int maximumProduct(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        int a = nums[n - 1] * nums[n - 2] * nums[n - 3];
        int b = nums[n - 1] * nums[0] * nums[1];
        return max(a, b);
    }
};
}

// 解法 2 · 一次遍历
// 方法一付出排序的 $O(n log n)$。乘积只依赖最小两个与最大三个数，一次遍历（或 `nlargest`）维护这五个极值即可降到线性。 我们可以不用对数组进行排序，而是维护五个变量，其中 $mi1$ 和 $mi2$ 表示数组中最小的两个数，而 $mx1$, $mx2$ 和 $mx3$ 表示数组中最大的三个数。 最后返回 $max(mi1 × mi2 × mx1, mx1 × mx2 × mx3)$ 即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
namespace method2 {
class Solution {
public:
    int maximumProduct(vector<int>& nums) {
        const int inf = 1 << 30;
        int mi1 = inf, mi2 = inf;
        int mx1 = -inf, mx2 = -inf, mx3 = -inf;
        for (int x : nums) {
            // 边界自测  令 x 恰好等于 mi1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (x < mi1) {
                mi2 = mi1;
                mi1 = x;
            } else if (x < mi2) {
                mi2 = x;
            }
            if (x > mx1) {
                mx3 = mx2;
                mx2 = mx1;
                mx1 = x;
            } else if (x > mx2) {
                mx3 = mx2;
                mx2 = x;
            } else if (x > mx3) {
                mx3 = x;
            }
        }
        return max(mi1 * mi2 * mx1, mx1 * mx2 * mx3);
    }
};
}

// 解法 3 · w/ 排序
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/628.%20Maximum%20Product%20of%20Three%20Numbers
namespace method3 {
class Solution {
 public:
  int maximumProduct(vector<int>& nums) {
    int min1 = INT_MAX;  // the minimum
    int min2 = INT_MAX;  // the second minimum
    int max1 = INT_MIN;  // the maximum
    int max2 = INT_MIN;  // the second maximum
    int max3 = INT_MIN;  // the third maximum

    for (const int num : nums) {
      // 边界自测  令 num 恰好等于 min1，仍会进入这一分支。若改变比较符号，最小反例是什么？
      if (num <= min1) {
        min2 = min1;
        min1 = num;
      } else if (num <= min2) {
        min2 = num;
      }
      if (num >= max1) {
        max3 = max2;
        max2 = max1;
        max1 = num;
      } else if (num >= max2) {
        max3 = max2;
        max2 = num;
      } else if (num >= max3) {
        max3 = num;
      }
    }

    return max(max1 * min1 * min2, max1 * max2 * max3);
  }
};
}

using Solution = method1::Solution;
