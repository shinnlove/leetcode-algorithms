// LeetCode 3471 · 找出最大的几近缺失整数 / Find the Largest Almost Missing Integer · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1259
// https://leetcode.cn/problems/find-the-largest-almost-missing-integer/
// 分情况讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3471.Find%20the%20Largest%20Almost%20Missing%20Integer/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分情况讨论
// 几近缺失整数在全部长度为 $k$ 的窗里恰好出现一次。不同 $k$ 下候选集合不同，统一枚举每个值的出现次数会漏掉窗口覆盖关系。 $k=1$ 时每个元素自成窗口，答案是出现恰好一次的最大值； $k=n$ 时只有一个窗口，答案是全局最大。 $1<k<n$ 时，中间元素至少落在两个窗里，只有两端 $nums[0]$、 $nums[n-1]$ 可能恰好出现一次。检查它们是否在别处重复，取较大者，否则 $-1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3471.Find%20the%20Largest%20Almost%20Missing%20Integer/README.md
namespace method1 {
class Solution {
public:
    int largestInteger(vector<int>& nums, int k) {
        if (k == 1) {
            unordered_map<int, int> cnt;
            for (int x : nums) {
                ++cnt[x];
            }
            int ans = -1;
            for (auto& [x, v] : cnt) {
                if (v == 1) {
                    ans = max(ans, x);
                }
            }
            return ans;
        }
        int n = nums.size();
        if (k == n) {
            return ranges::max(nums);
        }
        auto f = [&](int k) -> int {
            for (int i = 0; i < n; ++i) {
                if (i != k && nums[i] == nums[k]) {
                    return -1;
                }
            }
            return nums[k];
        };
        return max(f(0), f(n - 1));
    }
};
}

// 解法 2 · 哈希计数
// 代码使用递归调用。与首解相比，省去散列表。 完整实现位于本题的 C++ 文件。返回处 `return count` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(50) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3471.%20Find%20the%20Largest%20Almost%20Missing%20Integer
namespace method2 {
class Solution {
 public:
  int largestInteger(vector<int>& nums, int k) {
    if (k == nums.size())
      return ranges::max(nums);
    const vector<int> count = getCount(nums);
    if (k == 1)
      return maxUnique(nums, count);
    return max(count[nums.front()] == 1 ? nums.front() : -1,
               count[nums.back()] == 1 ? nums.back() : -1);
  }

 private:
  // Returns the maximum unique integer in nums if any. Otherwise, returns -1.
  int maxUnique(const vector<int>& nums, const vector<int>& count) {
    int maxUnique = -1;
    for (const int num : nums)
      if (count[num] == 1)
        maxUnique = max(maxUnique, num);
    return maxUnique;
  }

  vector<int> getCount(const vector<int>& nums) {
    constexpr int kMax = 50;
    vector<int> count(kMax + 1);
    for (const int num : nums)
      ++count[num];
    return count;
  }
};
}

using Solution = method1::Solution;
