// LeetCode 2064 · 分配给商店的最多商品的最小值 / Minimized Maximum of Products Distributed to Any Store · Medium
// 04_二分查找 / 02_答案二分 · 全局 #913
// https://leetcode.cn/problems/minimized-maximum-of-products-distributed-to-any-store/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2064.Minimized%20Maximum%20of%20Products%20Distributed%20to%20Any%20Store/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 把各类商品分给 $n$ 家店，最小化单店件数上限 $x$。 $x$ 越大越容易分完，具有单调性。种类与 $n$ 均为 $10^5$，须 $O(m)$ 检验。 给定 $x$，第 $i$ 类需要 $⌈ q_i/x ⌉$ 家店，总和 $≤ n$ 则可行。二分最小可行 $x$。 我们注意到，如果分配给任意商店商品数目的最大值为 $x$，且满足题目要求，那么 $x+1$ 也一定满足题目要求，这存在着单调性。因此我们可以通过二分查找，找到一个最小的 $x$，使得 $x$ 满足题目要求。 我们定义二分查找的左边界 $left=1$，右边界 $right=10^5$。对于二分查找的每一步，我们取中间值 $mid$，判断是否存在一个分配方案，使得分配给任意商店商品数目的最大值为 $mid$，如果存在，那么我们将右边界 $right$ 移动到 $mid$，否则将左边界 $left$ 移动到 $mid+1$。 二分查找结束后，答案即为 $left$。
// 时间复杂度 O(m log M)，空间复杂度 O(1)。其中 m 为商品种类数，而 M 为商品数目的最大值，本题中 M ≤ 10^5。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2064.Minimized%20Maximum%20of%20Products%20Distributed%20to%20Any%20Store/README.md
namespace method1 {
class Solution {
public:
    int minimizedMaximum(int n, vector<int>& quantities) {
        int left = 1, right = 1e5;
        while (left < right) {
            int mid = (left + right) >> 1;
            int cnt = 0;
            for (int& v : quantities) {
                cnt += (v + mid - 1) / mid;
            }
            if (cnt <= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};
}

// 解法 2 · 二分查找、双指针
// 代码使用前缀或后缀表、递归调用。与首解相比，省去二分定位。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
// 时间 O(nlog(max(quantities)))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2064.%20Minimized%20Maximum%20of%20Products%20Distributed%20to%20Any%20Store
namespace method2 {
class Solution {
 public:
  int minimizedMaximum(int n, vector<int>& quantities) {
    int l = 1;
    int r = ranges::max(quantities);

    while (l < r) {
      const int m = (l + r) / 2;
      if (numStores(quantities, m) <= n)
        r = m;
      else
        l = m + 1;
    }

    return l;
  }

 private:
  int numStores(const vector<int>& quantities, int m) {
    // ceil(q / m)
    return accumulate(quantities.begin(), quantities.end(), 0,
                      [&](int acc, int q) { return acc + (q - 1) / m + 1; });
  }
};
}

using Solution = method1::Solution;
