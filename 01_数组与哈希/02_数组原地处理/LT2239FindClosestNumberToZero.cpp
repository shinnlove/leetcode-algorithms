// LeetCode 2239 · 找到最接近 0 的数字 / Find Closest Number to Zero · Easy
// 01_数组与哈希 / 02_数组原地处理 · 全局 #1041
// https://leetcode.cn/problems/find-closest-number-to-zero/
// 一次遍历、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2239.Find%20Closest%20Number%20to%20Zero/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2239.%20Find%20Closest%20Number%20to%20Zero
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 找绝对值最小的数；并列时取较大者。 $n ≤ 10^3$，排序后取最靠近零的几个即可，但只需维护当前最优。 一遍扫描：若绝对值更小，或绝对值相同且数值更大，则更新答案。额外空间 $O(1)$。 我们定义一个变量 $d$ 来记录当前最小的距离，初始时 $d=\infty$。然后我们遍历数组，对于每个元素 $x$，我们计算 $y=|x|$，如果 $y \lt d$ 或者 $y=d$ 且 $x \gt ans$，我们就更新答案 $ans=x$ 和 $d=y$。 遍历结束后返回答案即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2239.Find%20Closest%20Number%20to%20Zero/README.md
namespace method1 {
class Solution {
public:
    int findClosestNumber(vector<int>& nums) {
        int ans = 0, d = 1 << 30;
        for (int x : nums) {
            int y = abs(x);
            if (y < d || (y == d && x > ans)) {
                ans = x;
                d = y;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 完整实现位于本题的 C++ 文件。返回处 `return abs(a) == abs(b) ? a > b : abs(a) < abs(b)` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2239.%20Find%20Closest%20Number%20to%20Zero
namespace method2 {
class Solution {
 public:
  int findClosestNumber(vector<int>& nums) {
    return *ranges::min_element(nums, [](const int a, const int b) {
      return abs(a) == abs(b) ? a > b : abs(a) < abs(b);
    });
  }
};
}

using Solution = method1::Solution;
