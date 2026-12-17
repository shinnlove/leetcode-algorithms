// LeetCode 3445 · 奇偶频次间的最大差值 II / Maximum Difference Between Even and Odd Frequency II · Hard
// 配套笔记  ../LT_3445_滑动窗口_奇偶频次间的最大差值_II.md
// 手算样例 1（参数列表 → 参考结果）  ["12233",4] → -1
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1108
// https://leetcode.cn/problems/maximum-difference-between-even-and-odd-frequency-ii/
// 枚举字符对 + 滑动窗口 + 前缀状态压缩、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3445.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3445.%20Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举字符对 + 滑动窗口 + 前缀状态压缩
// 与 I 不同，这里要在长度至少为 $k$ 的子串上最大化「奇数频次 $a$ 减偶数频次 $b$」。字符只有五种，但子串有 $O(n^2)$ 个。 差 $f_a-f_b$ 是前缀计数之差。奇偶约束把前缀状态压成两位，滑动左端即可查询最小的 $preA-preB$。 枚举有序对 $(a,b)$，右端前进并在长度与 $b$ 的次数足够时收左端，用 $t[2][2]$ 存各奇偶的最小前缀差，再与当前 $curA-curB$ 组合。
// 时间复杂度 O(n／\Sigma／^2)，空间复杂度 O(1)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小（本题为 5）。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3445.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II/README.md
namespace method1 {
class Solution {
public:
    int maxDifference(string s, int k) {
        const int n = s.size();
        const int inf = INT_MAX / 2;
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = -inf;

        for (int a = 0; a < 5; ++a) {
            for (int b = 0; b < 5; ++b) {
                if (a == b) {
                    continue;
                }

                int curA = 0, curB = 0;
                int preA = 0, preB = 0;
                int t[2][2] = {{inf, inf}, {inf, inf}};
                int l = -1;

                for (int r = 0; r < n; ++r) {
                    curA += (s[r] == '0' + a);
                    curB += (s[r] == '0' + b);
                    // 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                    while (r - l >= k && curB - preB >= 2) {
                        t[preA & 1][preB & 1] = min(t[preA & 1][preB & 1], preA - preB);
                        ++l;
                        preA += (s[l] == '0' + a);
                        preB += (s[l] == '0' + b);
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, curA - curB - t[(curA & 1) ^ 1][curB & 1]);
                }
            }
        }

        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(20n) = O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3445.%20Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II
namespace method2 {
class Solution {
 public:
  int maxDifference(string s, int k) {
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MIN;

    for (const auto& [a, b] : getPermutations()) {
      // minDiff[parityA][parityB] := min(a - b) of all valid windows with
      // parityA and parityB
      vector<vector<int>> minDiff(2, vector<int>(2, INT_MAX / 2));
      vector<int> prefixA{0};  // prefixA[i] := the number of 'a's in s[0..i)
      vector<int> prefixB{0};  // prefixB[i] := the number of 'b's in s[0..i)
      for (int l = 0, r = 0; r < s.length(); ++r) {
        prefixA.push_back(prefixA.back() + (s[r] == a ? 1 : 0));
        prefixB.push_back(prefixB.back() + (s[r] == b ? 1 : 0));
        // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
        while (r - l + 1 >= k &&               // the window size >= k
               prefixA[l] < prefixA.back() &&  // the number of 'a's > 0
               prefixB[l] < prefixB.back()) {  // the number of 'b's > 0
          minDiff[prefixA[l] % 2][prefixB[l] % 2] = min(
              minDiff[prefixA[l] % 2][prefixB[l] % 2], prefixA[l] - prefixB[l]);
          ++l;
        }
        // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, (prefixA.back() - prefixB.back()) -
                           minDiff[1 - prefixA.back() % 2][prefixB.back() % 2]);
      }
    }

    return ans;
  }

 private:
  vector<pair<char, char>> getPermutations() {
    vector<pair<char, char>> permutations;
    for (const char a : "01234")
      for (const char b : "01234")
        if (a != b)
          permutations.emplace_back(a, b);
    return permutations;
  }
};
}

// 解法 3 · 前缀和, 双指针, 滑动窗口
// 时间 O(d^2 * n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-difference-between-even-and-odd-frequency-ii.cpp
namespace method3 {
// Time:  O(d^2 * n)
// Space: O(n)

// prefix sum, two pointers, sliding window
class Solution {
public:
    int maxDifference(string s, int k) {
        static const auto POS_INF = numeric_limits<int>::max();
        static const auto NEG_INF = numeric_limits<int>::min();

        const auto& diff = [&](char x, char y) {
            vector<int> prefix1(size(s) + 1), prefix2(size(s) + 1), prefix(size(s) + 1);
            for (int i = 0; i < size(s); ++i) {
                prefix1[i + 1] = prefix1[i] + (s[i] == x ? 1 : 0);
                prefix2[i + 1] = prefix2[i] + (s[i] == y ? 1 : 0);
                prefix[i + 1] = prefix[i] + ((s[i] == x ? 1 : 0) - (s[i] == y ? 1 : 0));
            }
            int result = NEG_INF;
            vector<vector<int>> mn(2, vector<int>(2, POS_INF));
            for (int right = k - 1, left = 0; right < size(s); ++right) {
                // 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                for (; k <= right - left + 1 && prefix1[right + 1] - prefix1[left] && prefix2[right + 1] - prefix2[left]; ++left) {
                    const int i = prefix1[left] % 2;
                    const int j = prefix2[left] % 2;
                    mn[i][j] = min(mn[i][j], prefix[left]);
                }
                const int i = prefix1[right + 1] % 2;
                const int j = prefix2[right + 1] % 2;
                if (mn[i ^ 1][j] != POS_INF) {
                    // 2. result 是滚动维护的历史最大值。新候选 prefix[right + 1] - mn[i ^ 1][j] 不能改进时保留原值。
                    result = max(result, prefix[right + 1] - mn[i ^ 1][j]);
                }
            }
            return result;
        };
        
        unordered_set<char> lookup(cbegin(s), cend(s));
        int result = NEG_INF;
        for (const auto& x : lookup) {
            for (const auto& y : lookup) {
                if (x != y) {
                    // 3. result 是滚动维护的历史最大值。新候选 diff(x, y) 不能改进时保留原值。
                    result = max(result, diff(x, y));
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
