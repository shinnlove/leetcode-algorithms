// LeetCode 718 · 最长重复子数组 / Maximum Length of Repeated Subarray · Medium
// 11_动态规划 / 01_线性递推 · 全局 #1196
// https://leetcode.cn/problems/maximum-length-of-repeated-subarray/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0718.Maximum%20Length%20of%20Repeated%20Subarray/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 求两个数组的最长公共连续子数组。长度均为 $1000$，枚举起点再匹配最坏 $O(n^3)$，不能接受；公共子序列的 DP 也不要求连续。 连续意味着只有在两端字符相等时，长度才能由「去掉末元后的公共后缀」加一得到，否则这段后缀长度为 $0$。 令 $f[i][j]$ 为以 $nums1[i-1]$、 $nums2[j-1]$ 结尾的公共后缀长，相等则 $f[i-1][j-1]+1$，否则为 $0$。遍历取全局最大。时间 $O(mn)$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0718.Maximum%20Length%20of%20Repeated%20Subarray/README.md
namespace method1 {
class Solution {
public:
    int findLength(vector<int>& nums1, vector<int>& nums2) {
        int m = nums1.size(), n = nums2.size();
        vector<vector<int>> f(m + 1, vector<int>(n + 1));
        int ans = 0;
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    f[i][j] = f[i - 1][j - 1] + 1;
                    ans = max(ans, f[i][j]);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 2D 动态规划
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/718.%20Maximum%20Length%20of%20Repeated%20Subarray
namespace method2 {
class Solution {
 public:
  int findLength(vector<int>& nums1, vector<int>& nums2) {
    const int m = nums1.size();
    const int n = nums2.size();
    int ans = 0;
    vector<int> dp(n + 1);

    for (int i = m - 1; i >= 0; --i)
      for (int j = 0; j < n; ++j) {  // The order is important.
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[j] = nums1[i] == nums2[j] ? dp[j + 1] + 1 : 0;
        ans = max(ans, dp[j]);
      }

    return ans;
  }
};
}

// 解法 3 · 二分查找、哈希计数、双指针
// 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
// 时间 O(m * n * log(min(m, n)))，空间 O(min(m, n))
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-length-of-repeated-subarray.cpp
namespace method3 {
class Solution {
public:
    int findLength(vector<int>& A, vector<int>& B) {
        if (A.size() > B.size()) {
            return findLength(B, A);
        }
        int left = 0, right = min(A.size(), B.size()) + 1;
        while (left < right) {
            const auto mid = left + (right-left) / 2;
            if (!check(mid, A, B)) {  // find the min idx such that check(idx) == false
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left - 1;
    }
    
private:
    bool check(const int guess, const vector<int>& A, const vector<int>& B) {
        unordered_map<uint64_t, vector<int>> hashes;
        int i = 0;
        for (const auto& hash_a : rolling_hashes(A, guess)) {
            hashes[hash_a].emplace_back(i++);
        }
        int j = 0;
        for (const auto& hash_b : rolling_hashes(B, guess)) {
            for (const auto& i : hashes[hash_b]) {
                if (equal(A.begin() + i, A.begin() + i + guess, B.begin() + j)) {
                    return true;
                }
            }
            ++j;
        }
        return false;
    }
            
    vector<uint64_t> rolling_hashes(const vector<int>& source, const int length) {
        static const uint64_t M = 1000000007;
        static const uint64_t p = 113; 
        static const uint64_t p_inv = pow(p, M - 2, M);
        vector<uint64_t> result(source.size() - length + 1);
        uint64_t hash = 0, power = 1;
        if (length == 0) {
            return result;
        }
        for (int i = 0; i < source.size(); ++i) {
            hash = (hash + source[i] * power) % M;
            if (i < length - 1) {
                power = (power * p) % M;
            } else {
                result[i - (length - 1)] = hash;
                hash = (hash - source[i - (length - 1)]) * p_inv % M;
            }
        }
        return result;
    }
    
    uint64_t pow(uint64_t a,uint64_t b, uint64_t m) {
        a %= m;
        uint64_t result = 1;
        while (b) {
            if (b & 1) {
                result = (result * a) % m;
            }
            a = (a * a) % m;
            b >>= 1;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
