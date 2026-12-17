// LeetCode 2134 · 最少交换次数来组合所有的 1 II / Minimum Swaps to Group All 1's Together II · Medium
// 配套笔记  ../LT_2134_滑动窗口_最少交换次数来组合所有的_1_II.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,0,1,1,0,0]] → 1
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1346
// https://leetcode.cn/problems/minimum-swaps-to-group-all-1s-together-ii/
// 滑动窗口
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2134.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口
// 环形数组中把全部 $1$ 换到一起，等价于找一个长度为 $k=count(1)$ 的窗口，使其中 $1$ 最多，答案为 $k$ 减该最大值。枚举所有窗口若每次重算计数则为二次。 窗口长度固定，环形只要把下标对 $n$ 取模继续滑 $k$ 步。先统计前 $k$ 个 $1$ 的个数，再每次加右端、减左端。 扫完一圈后返回 $k-mx$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2134.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together%20II/README.md
namespace method1 {
class Solution {
public:
    int minSwaps(vector<int>& nums) {
        int k = accumulate(nums.begin(), nums.end(), 0);
        int n = nums.size();
        int cnt = accumulate(nums.begin(), nums.begin() + k, 0);
        int mx = cnt;
        for (int i = k; i < n + k; ++i) {
            cnt += nums[i % n] - nums[(i - k + n) % n];
            // mx 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
            mx = max(mx, cnt);
        }
        return k - mx;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2134.%20Minimum%20Swaps%20to%20Group%20All%201%27s%20Together%20II
namespace method2 {
class Solution {
 public:
  int minSwaps(vector<int>& nums) {
    const int n = nums.size();
    const int k = ranges::count(nums, 1);
    int ones = 0;     // the number of ones in the window
    int maxOnes = 0;  // the maximum number of ones in the window

    for (int i = 0; i < n * 2; ++i) {
      if (i >= k && nums[(i - k) % n])
        --ones;
      if (nums[i % n])
        ++ones;
      // maxOnes 是滚动维护的历史最大值。新候选 ones 不能改进时保留原值。
      maxOnes = max(maxOnes, ones);
    }

    return k - maxOnes;
  }
};
}

using Solution = method1::Solution;
