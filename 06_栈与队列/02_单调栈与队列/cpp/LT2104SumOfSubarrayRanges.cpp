// LeetCode 2104 · 子数组范围和 / Sum of Subarray Ranges · Medium
// 配套笔记  ../LT_2104_栈与队列_子数组范围和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 4
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #567
// https://leetcode.cn/problems/sum-of-subarray-ranges/
// 暴力枚举、单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2104.Sum%20of%20Subarray%20Ranges/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 暴力枚举
// 子数组极差之和等于每个子数组最大值减最小值之和。 $n≤ 1000$，枚举左右端点并在扩展时维护当前区间的最大、最小值，时间为 $O(n^2)$，足以通过。 无需对每个区间重新扫描：固定左端 $i$ 后向右推进 $j$，只需用新元素更新 $mi$、 $mx$ 并累加差值。 因此双重循环即可得到全部极差之和。 循环遍历 $i$，作为子数组的起始位置。对于每个 $i$，遍历每个 $j$ 作为子数组的终止位置，此过程中不断求解子数组的最大值、最小值，然后累加差值到结果 `ans` 中。 最后返回 `ans` 即可。
// 时间复杂度 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2104.Sum%20of%20Subarray%20Ranges/README.md
namespace method1 {
class Solution {
public:
    long long subArrayRanges(vector<int>& nums) {
        long long ans = 0;
        int n = nums.size();
        for (int i = 0; i < n - 1; ++i) {
            int mi = nums[i], mx = nums[i];
            // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                mi = min(mi, nums[j]);
                // 2. mx 是滚动维护的历史最大值。新候选 nums[j] 不能改进时保留原值。
                mx = max(mx, nums[j]);
                ans += (mx - mi);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 单调栈
// 方法一在 $n$ 更大时会偏慢。每个元素作为区间最大（或最小）值时，贡献等于它覆盖的子数组个数乘以自身，因而极差之和可改写为「最大贡献减去最小贡献」。 对每个位置，用单调栈求左侧第一个不小于它的位置与右侧第一个更大的位置，即可在线性时间内统计它作为最大值的次数；将数组取相反数再做一次即得最小值贡献。 为此我们实现函数 $f$，分别对原数组与取反数组求和，二者之差即为答案。 枚举每个元素 `nums[i]` 作为最大值出现在了多少个子数组中，以及作为最小值出现在多少个子数组中。 其中 `nums[i]` 作为最大值的贡献为正，作为最小值的贡献为负。 我们以 `nums[i]` 作为最大值为例。找出左侧第一个比 `nums[i]` 大的位置 `left[i]`，右侧第一个大于等于 `nums[i]` 的位置 `right[i]`。
// 时间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2104.Sum%20of%20Subarray%20Ranges/README.md
namespace method2 {
class Solution {
public:
    long long subArrayRanges(vector<int>& nums) {
        long long mx = f(nums);
        for (int i = 0; i < nums.size(); ++i) nums[i] *= -1;
        long long mi = f(nums);
        return mx + mi;
    }

    long long f(vector<int>& nums) {
        // 1. 栈内保留尚有可能参与后续比较的项。观察压入的是下标还是数值，二者能恢复的信息不同。
        stack<int> stk;
        int n = nums.size();
        vector<int> left(n, -1);
        vector<int> right(n, n);
        for (int i = 0; i < n; ++i) {
            // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stk.empty() && nums[stk.top()] <= nums[i]) stk.pop();
            if (!stk.empty()) left[i] = stk.top();
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.empty() && nums[stk.top()] < nums[i]) stk.pop();
            if (!stk.empty()) right[i] = stk.top();
            stk.push(i);
        }
        long long ans = 0;
        for (int i = 0; i < n; ++i) {
            ans += (long long) (i - left[i]) * (right[i] - i) * nums[i];
        }
        return ans;
    }
};
}

// 解法 3 · 栈
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2104.%20Sum%20of%20Subarray%20Ranges
namespace method3 {
class Solution {
 public:
  long long subArrayRanges(vector<int>& nums) {
    const auto [prevGt, nextGt] = getPrevNext(nums, less<>());
    const auto [prevLt, nextLt] = getPrevNext(nums, greater<>());
    long ans = 0;

    for (int i = 0; i < nums.size(); ++i) {
      ans += static_cast<long>(nums[i]) * (i - prevGt[i]) * (nextGt[i] - i);
      ans -= static_cast<long>(nums[i]) * (i - prevLt[i]) * (nextLt[i] - i);
    }

    return ans;
  }

 private:
  // Returns `prev` and `next`, that store the indices of the nearest numbers
  // that are smaller or larger than the current number depending on `op`.
  pair<vector<int>, vector<int>> getPrevNext(
      const vector<int>& nums, const function<bool(int, int)>& op) {
    const int n = nums.size();
    vector<int> prev(n, -1);
    vector<int> next(n, n);
    stack<int> stack;
    for (int i = 0; i < n; ++i) {
      while (!stack.empty() && op(nums[stack.top()], nums[i])) {
        const int index = stack.top();
        stack.pop();
        next[index] = i;
      }
      if (!stack.empty())
        prev[i] = stack.top();
      stack.push(i);
    }
    return {prev, next};
  }
};
}

using Solution = method1::Solution;
