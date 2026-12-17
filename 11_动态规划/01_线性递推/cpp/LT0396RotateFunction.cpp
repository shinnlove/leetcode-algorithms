// LeetCode 396 · 旋转函数 / Rotate Function · Medium
// 配套笔记  ../LT_0396_动态规划_旋转函数.md
// 手算样例 1（参数列表 → 参考结果）  [[4,3,2,6]] → 26
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #621
// https://leetcode.cn/problems/rotate-function/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0396.Rotate%20Function/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 由上次旋转值推下一次
// $F(k)=\sum i· nums[(i+k)\bmod n]$，求最大 $F$。每次旋转后重算为 $O(n^2)$。相邻 $F$ 有线性关系。 $F(k+1)=F(k)+\sum nums-n· nums[n-1-k]$。先算 $F(0)$，再滚 $n-1$ 次取最大。
// 先统计初始函数与总和，再枚举 n 次旋转。时间 O(n)，辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0396.Rotate%20Function/README.md
namespace method1 {
class Solution {
public:
    int maxRotateFunction(vector<int>& nums) {
        long long f = 0, s = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            f += 1LL * i * nums[i];
            // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i];
        }
        long long ans = f;
        for (int i = 1; i < n; ++i) {
            f = f + s - 1LL * n * nums[n - i];
            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f);
        }
        return (int) ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/396.%20Rotate%20Function
namespace method2 {
class Solution {
 public:
  int maxRotateFunction(vector<int>& nums) {
    const int sum = accumulate(nums.begin(), nums.end(), 0);
    int f = 0;

    // Calculate F(0) first.
    for (int i = 0; i < nums.size(); ++i)
      f += i * nums[i];

    int ans = f;

    for (int i = nums.size() - 1; i > 0; --i) {
      f += sum - nums.size() * nums[i];
      // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, f);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
