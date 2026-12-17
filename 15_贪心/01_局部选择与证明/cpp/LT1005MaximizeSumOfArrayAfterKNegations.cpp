// LeetCode 1005 · K 次取反后最大化的数组和 / Maximize Sum Of Array After K Negations · Easy
// 15_贪心 / 01_局部选择与证明 · 全局 #1825
// https://leetcode.cn/problems/maximize-sum-of-array-after-k-negations/
// 贪心 + 计数、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1005.Maximize%20Sum%20Of%20Array%20After%20K%20Negations/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 计数
// 每次取当前最小元素取反并重复 $k$ 次可以得到最优解， $n$ 与 $k$ 均不超过 $10^4$，但反复找最小值需要额外的选择结构。元素范围只有 $[-100,100]$，不必在原数组上排序。 为使总和最大，应优先把绝对值最大的负数翻成正数；若次数用尽后仍剩奇数次且没有 $0$，则必须再翻一次最小的正数。 用计数数组按 $-100$ 到 $-1$ 依次消耗翻转次数，再在必要时对最小正数补一次翻转，最后按频次加权求和。
// 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和 nums 的数据范围大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1005.Maximize%20Sum%20Of%20Array%20After%20K%20Negations/README.md
namespace method1 {
class Solution {
public:
    int largestSumAfterKNegations(vector<int>& nums, int k) {
        unordered_map<int, int> cnt;
        for (int& x : nums) {
            ++cnt[x];
        }
        for (int x = -100; x < 0 && k > 0; ++x) {
            if (cnt[x]) {
                int m = min(cnt[x], k);
                cnt[x] -= m;
                cnt[-x] += m;
                k -= m;
            }
        }
        if ((k & 1) && !cnt[0]) {
            for (int x = 1; x <= 100; ++x) {
                if (cnt[x]) {
                    --cnt[x];
                    ++cnt[-x];
                    break;
                }
            }
        }
        int ans = 0;
        for (auto& [x, v] : cnt) {
            ans += x * v;
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(sort)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations
namespace method2 {
class Solution {
 public:
  int largestSumAfterKNegations(vector<int>& nums, int k) {
    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(nums);

    for (int i = 0; i < nums.size(); ++i) {
      if (nums[i] > 0 || k == 0)
        break;
      nums[i] = -nums[i];
      --k;
    }

    return accumulate(nums.begin(), nums.end(), 0) -
           (k % 2) * ranges::min(nums) * 2;
  }
};
}

// 解法 3 · 快速选择 solution
// 完整实现位于本题的 C++ 文件。返回处 `return accumulate(A.cbegin(), A.cend(), 0) -` 给出了这一版最终取值的位置。
// 时间 O(n) ~ O(n^2), O(n) on average.，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-sum-of-array-after-k-negations.cpp
namespace method3 {
// Time:  O(n) ~ O(n^2), O(n) on average.
// Space: O(1)

// quick select solution
class Solution {
public:
    int largestSumAfterKNegations(vector<int>& A, int K) {
        nth_element(A.begin(), A.begin() + K, A.end());
        int remain = K;
        for (int i = 0; i < K; ++i) {
            if (A[i] < 0) {
                A[i] = -A[i];
                --remain;
            }
        }
        return accumulate(A.cbegin(), A.cend(), 0) -
               (remain % 2) * *min_element(A.cbegin(), A.cend()) * 2;
    }
};
}

using Solution = method1::Solution;
