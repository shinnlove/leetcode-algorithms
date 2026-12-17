// LeetCode 2845 · 统计趣味子数组的数目 / Count of Interesting Subarrays · Medium
// 配套笔记  ../LT_2845_前后缀与差分_统计趣味子数组的数目.md
// 手算样例 1（参数列表 → 参考结果）  [[3,2,4],2,1] → 3
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1406
// https://leetcode.cn/problems/count-of-interesting-subarrays/
// 哈希表 + 前缀和、哈希计数、前缀和、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2845.Count%20of%20Interesting%20Subarrays/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2845.%20Count%20of%20Interesting%20Subarrays
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 前缀和
// 子数组中满足 $nums[i]\bmod modulo=k$ 的下标个数再模 $modulo$ 后等于 $k$。把满足条件的位置看成 $1$，问题化为前缀和 $s$ 满足 $(s_r-s_{l-1})\bmod modulo=k$。哈希表统计前缀和模 $modulo$ 的出现次数，即可在扫描时累加配对。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2845.Count%20of%20Interesting%20Subarrays/README.md
namespace method1 {
class Solution {
public:
    long long countInterestingSubarrays(vector<int>& nums, int modulo, int k) {
        int n = nums.size();
        vector<int> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = int(nums[i] % modulo == k);
        }
        unordered_map<int, int> cnt;
        cnt[0] = 1;
        long long ans = 0;
        int s = 0;
        for (int x : arr) {
            // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x;
            ans += cnt[(s - k + modulo) % modulo];
            // 2. cnt 以 s % modulo 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s % modulo]++;
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数、前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2845.%20Count%20of%20Interesting%20Subarrays
namespace method2 {
class Solution {
 public:
  long countInterestingSubarrays(vector<int>& nums, int modulo, int k) {
    long ans = 0;
    int prefix = 0;  // (number of nums[i] % modulo == k so far) % modulo
    unordered_map<int, int> prefixCount{{0, 1}};

    for (const int num : nums) {
      if (num % modulo == k)
        prefix = (prefix + 1) % modulo;
      ans += prefixCount[(prefix - k + modulo) % modulo];
      // prefixCount 以 prefix 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++prefixCount[prefix];
    }

    return ans;
  }
};
}

// 解法 3 · 逐项维护状态
// 时间复杂度：O(n)，其中 n 为 nums 的长度。 空间复杂度：O(min(n,modulo))。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/c/README.md
namespace method3 {
class Solution {
public:
    long long countInterestingSubarrays(vector<int>& nums, int modulo, int k) {
        vector<int> cnt(min((int) nums.size() + 1, modulo));
        cnt[0] = 1; // 单独统计 s[0]=0
        long long ans = 0;
        int s = 0;
        for (int x : nums) {
            s += x % modulo == k;
            if (s >= k) {
                ans += cnt[(s - k) % modulo];
            }
            // cnt 以 s % modulo 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s % modulo]++;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
