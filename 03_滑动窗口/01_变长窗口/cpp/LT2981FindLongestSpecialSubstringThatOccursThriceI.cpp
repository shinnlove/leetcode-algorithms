// LeetCode 2981 · 找出出现至少三次的最长特殊子字符串 I / Find Longest Special Substring That Occurs Thrice I · Medium
// 03_滑动窗口 / 01_变长窗口 · 全局 #1099
// https://leetcode.cn/problems/find-longest-special-substring-that-occurs-thrice-i/
// 二分查找 + 滑动窗口计数、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2981.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2981.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 滑动窗口计数
// 特殊子串由同一字符组成。长度 $x$ 可行则 $x-1$ 也可行，故二分 $x$。一段连续相同字符长度为 $L$ 时，其中长为 $x$ 的子串有 $max(0, L-x+1)$ 个，按字符累加后看是否达到 $3$。 $n ≤ 50$，二分再线性计数即可。
// 时间复杂度 O((n + ／\Sigma／) log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 表示字符集的大小，本题中字符集为小写英文字母，因此 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2981.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I/README.md
namespace method1 {
class Solution {
public:
    int maximumLength(string s) {
        int n = s.size();
        int l = 0, r = n;
        auto check = [&](int x) {
            int cnt[26]{};
            for (int i = 0; i < n;) {
                int j = i + 1;
                while (j < n && s[j] == s[i]) {
                    ++j;
                }
                int k = s[i] - 'a';
                cnt[k] += max(0, j - i - x + 1);
                if (cnt[k] >= 3) {
                    return true;
                }
                i = j;
            }
            return false;
        };
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l == 0 ? -1 : l;
    }
};
}

// 解法 2 · 位运算
// 完整实现位于本题的 C++ 文件。返回处 `return -1` 给出了这一版最终取值的位置。
// 时间 O(26n) = O(n)，空间 O(26n) = O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2981.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20I
namespace method2 {
class Solution {
 public:
  int maximumLength(string s) {
    const int n = s.length();
    int ans = -1;
    int runningLen = 0;
    char prevLetter = '@';
    // counts[i][j] := the frequency of ('a' + i) repeating j times
    vector<vector<int>> counts(26, vector<int>(n + 1));

    for (const char c : s)
      if (c == prevLetter) {
        ++counts[c - 'a'][++runningLen];
      } else {
        runningLen = 1;
        ++counts[c - 'a'][runningLen];
        prevLetter = c;
      }

    for (const vector<int>& count : counts)
      ans = max(ans, getMaxFreq(count, n));

    return ans;
  }

 private:
  // Returns the maximum frequency that occurs more than three times.
  int getMaxFreq(const vector<int>& count, int maxFreq) {
    int times = 0;
    for (int freq = maxFreq; freq >= 1; --freq) {
      times += count[freq];
      if (times >= 3)
        return freq;
    }
    return -1;
  }
};
}

// 解法 3 · string, 哈希表
// 代码使用二维状态表。与首解相比，省去二分定位、字符编码表。 完整实现位于本题的 C++ 文件。返回处 `return result ? result : -1` 给出了这一版最终取值的位置。
// 时间 O(26 * 3 + n * 3)，空间 O(26 * 3)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-longest-special-substring-that-occurs-thrice-i.cpp
namespace method3 {
// Time:  O(26 * 3 + n * 3)
// Space: O(26 * 3)

// string, hash table
class Solution {
public:
    int maximumLength(string s) {
        vector<vector<int>> lookup(26, vector<int>(3));
        int result = 0;
        for (int i = 0, cnt = 0; i < size(s); ++i) {
            ++cnt;
            if (i + 1 != size(s) && s[i + 1] == s[i]) {
                continue;
            }
            auto& curr = lookup[s[i] - 'a'];
            for (int j = 0; j < size(curr); ++j) {
                if (curr[j] < cnt) {
                    swap(cnt, curr[j]);
                }
            }
            cnt = 0;
            result = max({result, curr[0] - 2, min(curr[0] - 1, curr[1]), curr[2]});
        }
        return result ? result : -1;
    }
};
}

using Solution = method1::Solution;
