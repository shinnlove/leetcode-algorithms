// LeetCode 1248 · 统计「优美子数组」 / Count Number of Nice Subarrays · Medium
// 03_滑动窗口 / 01_变长窗口 · 全局 #266
// https://leetcode.cn/problems/count-number-of-nice-subarrays/
// 前缀和 + 数组或哈希表、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1248.Count%20Number%20of%20Nice%20Subarrays/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1248.%20Count%20Number%20of%20Nice%20Subarrays
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 数组或哈希表
// 恰好 $k$ 个奇数的子数组， $n ≤ 5× 10^4$。奇数看成 $1$、偶数看成 $0$ 后，即前缀和之差为 $k$ 的区间个数。 扫描时维护奇数个数 $t$，用计数器查已出现的 $t-k$ 次，再登记当前 $t$。前缀和把「恰好 $k$ 个奇数」变成哈希表上的一次查询。 题目求子数组中恰好有 $k$ 个奇数的子数组个数，我们可以求出每个前缀数组中奇数的个数 $t$，记录在数组或哈希表 $cnt$ 中。对于每个前缀数组，我们只需要求出前缀数组中奇数个数为 $t-k$ 的前缀数组个数，即为以当前前缀数组结尾的子数组个数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1248.Count%20Number%20of%20Nice%20Subarrays/README.md
namespace method1 {
class Solution {
public:
    int numberOfSubarrays(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> cnt(n + 1);
        cnt[0] = 1;
        int ans = 0, t = 0;
        for (int& v : nums) {
            t += v & 1;
            if (t - k >= 0) {
                ans += cnt[t - k];
            }
            cnt[t]++;
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 同一前缀奇数计数的频率在线维护，哈希版期望 O(n) 时间、O(n) 空间；双窗口版 O(n) 时间、O(1) 空间。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1248.%20Count%20Number%20of%20Nice%20Subarrays
namespace method2 {
class Solution {
 public:
  int numberOfSubarrays(vector<int>& nums, int k) {
    return numberOfSubarraysAtMost(nums, k) -
           numberOfSubarraysAtMost(nums, k - 1);
  }

 private:
  int numberOfSubarraysAtMost(vector<int>& nums, int k) {
    int ans = 0;

    for (int l = 0, r = 0; r <= nums.size();)
      if (k >= 0) {
        ans += r - l;
        if (r == nums.size())
          break;
        if (nums[r] % 2 == 1)
          --k;
        ++r;
      } else {
        if (nums[l] % 2 == 1)
          ++k;
        ++l;
      }

    return ans;
  }
};
}

// 解法 3 · 广度优先搜索
// 代码使用双端队列。 完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-number-of-nice-subarrays.cpp
namespace method3 {
class Solution {
public:
    int numberOfSubarrays(vector<int>& nums, int k) {
        int result = 0;
        deque<int> dq = {-1};
        for (int i = 0; i < nums.size(); ++i) {
            if (nums[i] % 2) {
                dq.emplace_back(i);
            }
            if (dq.size() > k + 1) {
                dq.pop_front();
            }
            if (dq.size() == k + 1) {
                result += dq[1] - dq[0];
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
