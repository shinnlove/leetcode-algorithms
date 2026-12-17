// LeetCode 2982 · 找出出现至少三次的最长特殊子字符串 II / Find Longest Special Substring That Occurs Thrice II · Medium
// 配套笔记  ../LT_2982_滑动窗口_找出出现至少三次的最长特殊子字符串_II.md
// 手算样例 1（参数列表 → 参考结果）  ["aaaa"] → 2
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1744
// https://leetcode.cn/problems/find-longest-special-substring-that-occurs-thrice-ii/
// 二分查找 + 滑动窗口计数、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2982.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2982.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 滑动窗口计数
// 题意与 I 相同，但 $n ≤ 5 × 10^5$，不能对每个长度暴力建表。可行性对长度仍单调，二分 $x$ 后对每段 run 用 $max(0, L-x+1)$ 计数，总检查 $O(n log n)$。 实现与 I 的方法一相同，仅数据范围要求必须采用对数轮而非把所有子串放入哈希表。
// 时间复杂度 O((n + ／\Sigma／) log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 表示字符集的大小，本题中字符集为小写英文字母，因此 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2982.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II/README.md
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
                // 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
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
// 时间 O(26n) = O(n)，空间 O(26n) = O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2982.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II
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
        // 1. counts 以 c - 'a'][++runningLen 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        ++counts[c - 'a'][++runningLen];
      } else {
        runningLen = 1;
        // 2. counts 以 c - 'a'][runningLen 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        ++counts[c - 'a'][runningLen];
        prevLetter = c;
      }

    for (const vector<int>& count : counts)
      // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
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
// 时间 O(26 * 3 + n * 3)，空间 O(26 * 3)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-longest-special-substring-that-occurs-thrice-ii.cpp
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
                // 边界自测  令 curr[j] 恰好等于 cnt，不会进入这一分支。若改变比较符号，最小反例是什么？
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
