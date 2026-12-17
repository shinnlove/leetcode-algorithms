// LeetCode 2272 · 最大波动的子字符串 / Substring With Largest Variance · Hard
// 配套笔记  ../LT_2272_动态规划_最大波动的子字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["aababbb"] → 3
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1616
// https://leetcode.cn/problems/substring-with-largest-variance/
// 枚举 + 动态规划、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2272.Substring%20With%20Largest%20Variance/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2272.%20Substring%20With%20Largest%20Variance
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 动态规划
// 子串的方差是出现最多与最少的字母次数之差。 $n ≤ 10^4$，枚举全部子串再统计是平方级偏紧。字母只有 $26$ 个，方差只由一对字母决定，可枚举 $(a,b)$ 后在串上做「 $a$ 为 $+1$、 $b$ 为 $-1$」的最大子段和，且子段必须同时含 $a$ 和 $b$。 $f[0]$ 是以当前为尾、只含 $a$ 的连续段长度； $f[1]$ 是已同时出现过 $a$、 $b$ 的最大差值。遇 $a$ 两者加一，遇 $b$ 则 $f[1]$ 取 $max(f[1],f[0])-1$ 并清空 $f[0]$。 $f[1]$ 初值为负无穷，保证尚未见到 $b$ 时不更新答案。
// 时间复杂度 O(n／\Sigma／^2)，空间复杂度 O(1)。其中 n 是字符串长度，而 ／\Sigma／ 是字符集大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2272.Substring%20With%20Largest%20Variance/README.md
namespace method1 {
class Solution {
public:
    int largestVariance(string s) {
        int n = s.size();
        int ans = 0;
        for (char a = 'a'; a <= 'z'; ++a) {
            for (char b = 'a'; b <= 'z'; ++b) {
                if (a == b) {
                    continue;
                }
                // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
                int f[2] = {0, -n};
                for (char c : s) {
                    if (c == a) {
                        f[0]++;
                        f[1]++;
                    } else if (c == b) {
                        // 2. 写入 f[1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[1] = max(f[1] - 1, f[0] - 1);
                        f[0] = 0;
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, f[1]);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 状态递推
// 时间 O(26^2n) = O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2272.%20Substring%20With%20Largest%20Variance
namespace method2 {
class Solution {
 public:
  int largestVariance(string s) {
    int ans = 0;

    for (char a = 'a'; a <= 'z'; ++a)
      for (char b = 'a'; b <= 'z'; ++b)
        if (a != b)
          // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
          ans = max(ans, kadane(s, a, b));

    return ans;
  }

 private:
  // a := the letter with the higher frequency
  // b := the letter with the lower frequency
  int kadane(const string& s, char a, char b) {
    int ans = 0;
    int countA = 0;
    int countB = 0;
    bool canExtendPrevB = false;

    for (const char c : s) {
      if (c != a && c != b)
        continue;
      if (c == a)
        ++countA;
      else
        ++countB;
      if (countB > 0) {
        // An interval should contain at least one b.
        ans = max(ans, countA - countB);
      } else if (countB == 0 && canExtendPrevB) {
        // edge case: consider the previous b.
        ans = max(ans, countA - 1);
      }
      // Reset if the number of b > the number of a.
      if (countB > countA) {
        countA = 0;
        countB = 0;
        canExtendPrevB = true;
      }
    }

    return ans;
  }
};
}

// 解法 3 · kadane's algorithm
// 时间 O(a^2 * n), a is the size of alphabets，空间 O(a)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/substring-with-largest-variance.cpp
namespace method3 {
// Time:  O(a^2 * n), a is the size of alphabets
// Space: O(a)

// kadane's algorithm
class Solution {
public:
    int largestVariance(string s) {
        const auto& modified_kadane = [&s](const auto& x, const auto& y) {
            int result = 0;
            vector<int> lookup(2);
            vector<int> remain = {static_cast<int>(count(cbegin(s), cend(s), x)),
                                  static_cast<int>(count(cbegin(s), cend(s), y))};
            int curr = 0;
            for (const auto& c : s) {
                if (!(c == x || c == y)) {
                    continue;
                }
                lookup[c != x] = 1;
                --remain[c != x];
                curr += (c == x) ? 1 : -1;
                if (curr < 0 && remain[0] && remain[1]) {
                    curr = lookup[0] = lookup[1] = 0;  // reset states if the remain has both x, y
                }
                if (lookup[0] && lookup[1]) {
                    result = max(result, curr);  // update result if x, y both exist
                }
            }
            return result;
        };
        
        unordered_set<char> alphabets(cbegin(s), cend(s));
        int result = 0;
        for (const auto& x : alphabets) {
            for (const auto& y: alphabets) {
                if (x != y) {
                    // result 是滚动维护的历史最大值。新候选 modified_kadane(x, y) 不能改进时保留原值。
                    result = max(result, modified_kadane(x, y));
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
