// LeetCode 3333 · 找到初始输入字符串 II / Find the Original Typed String II · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #1300
// https://leetcode.cn/problems/find-the-original-typed-string-ii/
// 动态规划 + 前缀和、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3333.Find%20the%20Original%20Typed%20String%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3333.%20Find%20the%20Original%20Typed%20String%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划 + 前缀和
// 每组连续相同字符至少保留 $1$ 个，总长至少为 $k$。 $n ≤ 5 × 10^5$ 且 $k ≤ 2000$，不能枚举每组取值，宜把「长度 $≥ k$」拆成「无限制方案 $a$」减去「长度 $< k$ 的方案 $b$」。 每组先强制选 $1$ 个， $a$ 为各组长度之积；剩余可选个数写入 $nums$，并把 $k$ 减去组数。若此时 $k < 1$，则 $a$ 即为答案。 $f[i][j]$ 表示前 $i$ 组额外再选 $j$ 个的方案。转移是一段连续和，用前缀和优化到 $O(k)$。 $b$ 为最后一行不足 $k$ 的和， $a-b$ 即所求。
// 时间复杂度 O(n + k^2)，空间复杂度 O(k^2)。其中 n 为字符串 word 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3333.Find%20the%20Original%20Typed%20String%20II/README.md
namespace method1 {
class Solution {
public:
    int possibleStringCount(string word, int k) {
        const int mod = 1e9 + 7;
        vector<int> nums;
        long long ans = 1;
        int cur = 0;
        int n = word.size();

        for (int i = 0; i < n; ++i) {
            cur++;
            if (i == n - 1 || word[i] != word[i + 1]) {
                if (cur > 1) {
                    if (k > 0) {
                        nums.push_back(cur - 1);
                    }
                    ans = ans * cur % mod;
                }
                cur = 0;
                k--;
            }
        }

        if (k < 1) {
            return ans;
        }

        int m = nums.size();
        vector<vector<int>> f(m + 1, vector<int>(k, 0));
        f[0][0] = 1;

        for (int i = 1; i <= m; ++i) {
            int x = nums[i - 1];
            vector<long long> s(k + 1, 0);
            for (int j = 0; j < k; ++j) {
                s[j + 1] = (s[j] + f[i - 1][j]) % mod;
            }
            for (int j = 0; j < k; ++j) {
                int l = max(0, j - x);
                f[i][j] = (s[j + 1] - s[l] + mod) % mod;
            }
        }

        long long sum = 0;
        for (int j = 0; j < k; ++j) {
            sum = (sum + f[m][j]) % mod;
        }

        return (ans - sum + mod) % mod;
    }
};
}

// 解法 2 · 动态规划
// 完整实现位于本题的 C++ 文件。返回处 `return groups` 给出了这一版最终取值的位置。
// 时间 O(n + k^2)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3333.%20Find%20the%20Original%20Typed%20String%20II
namespace method2 {
class Solution {
 public:
  int possibleStringCount(string word, int k) {
    const vector<int> groups = getConsecutiveLetters(word);
    const int totalCombinations =
        accumulate(groups.begin(), groups.end(), 1L,
                   [](long acc, int group) { return acc * group % kMod; });
    if (k <= groups.size())
      return totalCombinations;

    // dp[j] := the number of ways to form strings of length j using
    // groups[0..i]
    vector<int> dp(k);
    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
    dp[0] = 1;  // Base case: empty string

    for (int i = 0; i < groups.size(); ++i) {
      vector<int> newDp(k);
      int windowSum = 0;
      int group = groups[i];
      for (int j = i; j < k; ++j) {
        newDp[j] = (newDp[j] + windowSum) % kMod;
        windowSum = (windowSum + dp[j]) % kMod;
        if (j >= group)
          windowSum = (windowSum - dp[j - group] + kMod) % kMod;
      }
      dp = std::move(newDp);
    }

    const int invalidCombinations =
        accumulate(dp.begin(), dp.end(), 0,
                   [](int acc, int count) { return (acc + count) % kMod; });
    return (totalCombinations - invalidCombinations + kMod) % kMod;
  }

 private:
  static constexpr int kMod = 1'000'000'007;

  // Returns consecutive identical letters in the input string.
  // e.g. "aabbbc" -> [2, 3, 1].
  vector<int> getConsecutiveLetters(const string& word) {
    vector<int> groups;
    int group = 1;
    for (int i = 1; i < word.length(); ++i)
      if (word[i] == word[i - 1]) {
        ++group;
      } else {
        groups.push_back(group);
        group = 1;
      }
    groups.push_back(group);
    return groups;
  }
};
}

using Solution = method1::Solution;
