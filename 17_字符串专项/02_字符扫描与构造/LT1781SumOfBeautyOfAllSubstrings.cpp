// LeetCode 1781 · 所有子字符串美丽值之和 / Sum of Beauty of All Substrings · Medium
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #651
// https://leetcode.cn/problems/sum-of-beauty-of-all-substrings/
// 枚举 + 计数、题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 计数
// 子串美丽值是最高频减去最低频。 $n≤ 500$，枚举全部 $O(n^2)$ 个子串可行。 固定左端，向右加入字符并维护计数表，每次用 $max-min$ 累加。
// 时间复杂度 O(n^2C)，空间复杂度 O(C)。其中 n 为字符串的长度，而 C 为字符集的大小。本题中 C = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
namespace method1 {
class Solution {
public:
    int beautySum(string s) {
        int ans = 0;
        int n = s.size();
        int cnt[26];
        for (int i = 0; i < n; ++i) {
            memset(cnt, 0, sizeof cnt);
            for (int j = i; j < n; ++j) {
                ++cnt[s[j] - 'a'];
                int mi = 1000, mx = 0;
                for (int& v : cnt) {
                    if (v > 0) {
                        mi = min(mi, v);
                        mx = max(mx, v);
                    }
                }
                ans += mx - mi;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 方法一每次扫描计数表取最大最小。再维护频次的频次，以及当前 $mi,mx$，加入字符后 $O(1)$ 调整两端，省去内层对 $26$ 的扫描。
// 枚举 O(n²) 个子串，维护并查看 A 种字符的频数。时间 O(An²)，辅助 O(A)，题面 A=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
namespace method2 {
class Solution {
public:
    int beautySum(string s) {
        int n = s.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int cnt[26]{};
            unordered_map<int, int> freq;
            int mi = 1, mx = 1;
            for (int j = i; j < n; ++j) {
                int k = s[j] - 'a';
                --freq[cnt[k]];
                ++cnt[k];
                ++freq[cnt[k]];

                if (cnt[k] == 1) {
                    mi = 1;
                }
                if (freq[mi] == 0) {
                    ++mi;
                }
                if (cnt[k] > mx) {
                    mx = cnt[k];
                }
                ans += mx - mi;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希计数
// 代码使用递归调用。与首解相比，省去字符编码表。 完整实现位于本题的 C++ 文件。返回处 `return minFreq` 给出了这一版最终取值的位置。
// 时间 O(n^2)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1781.%20Sum%20of%20Beauty%20of%20All%20Substrings
namespace method3 {
class Solution {
 public:
  int beautySum(string s) {
    int ans = 0;

    for (int i = 0; i < s.length(); ++i) {
      vector<int> count(26);
      for (int j = i; j < s.length(); ++j) {
        ++count[s[j] - 'a'];
        ans += ranges::max(count) - getMinFreq(count);
      }
    }

    return ans;
  }

 private:
  // Returns the minimum frequency > 0.
  int getMinFreq(const vector<int>& count) {
    int minFreq = INT_MAX;
    for (const int freq : count)
      if (freq > 0)
        minFreq = min(minFreq, freq);
    return minFreq;
  }
};
}

using Solution = method1::Solution;
