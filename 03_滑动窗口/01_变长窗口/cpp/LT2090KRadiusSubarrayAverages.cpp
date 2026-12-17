// LeetCode 2090 · 半径为 k 的子数组平均值 / K Radius Subarray Averages · Medium
// 配套笔记  ../LT_2090_滑动窗口_半径为_k_的子数组平均值.md
// 手算样例 1（参数列表 → 参考结果）  [[7,4,3,9,1,8,5,2,6],3] → [-1,-1,-1,5,4,4,-1,-1,-1]
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1582
// https://leetcode.cn/problems/k-radius-subarray-averages/
// 滑动窗口
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2090.K%20Radius%20Subarray%20Averages/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口
// 窗口长度固定为 $2k+1$，两端不足则答案为 $-1$。 $n ≤ 10^5$，滑动维护窗口和。 右端进入、左端离开，中心下标为 $i-k$，整除得到平均值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2090.K%20Radius%20Subarray%20Averages/README.md
namespace method1 {
class Solution {
public:
    vector<int> getAverages(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> ans(n, -1);
        long long s = 0;
        for (int i = 0; i < n; ++i) {
            // 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i];
            if (i >= k * 2) {
                ans[i - k] = s / (k * 2 + 1);
                s -= nums[i - k * 2];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2090.%20K%20Radius%20Subarray%20Averages
namespace method2 {
class Solution {
 public:
  vector<int> getAverages(vector<int>& nums, int k) {
    const int n = nums.size();
    const int size = 2 * k + 1;
    vector<int> ans(n, -1);
    // 边界自测  令 size 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
    if (size > n)
      return ans;

    long sum = accumulate(nums.begin(), nums.begin() + size, 0L);

    for (int i = k; i + k < n; ++i) {
      ans[i] = sum / size;
      if (i + k + 1 < n)
        sum += nums[i + k + 1] - nums[i - k];
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
