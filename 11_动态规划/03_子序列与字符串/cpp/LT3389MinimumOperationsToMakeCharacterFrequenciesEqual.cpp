// LeetCode 3389 · 使字符频率相等的最少操作次数 / Minimum Operations to Make Character Frequencies Equal · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #1974
// https://leetcode.cn/problems/minimum-operations-to-make-character-frequencies-equal/
// 动态规划、优化前
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3389.%20Minimum%20Operations%20to%20Make%20Character%20Frequencies%20Equal
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/428/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 完整实现位于本题的 C++ 文件。返回处 `return dp[0]` 给出了这一版最终取值的位置。
// 时间 O(26n) = O(n)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3389.%20Minimum%20Operations%20to%20Make%20Character%20Frequencies%20Equal
namespace method1 {
class Solution {
 public:
  int makeStringGood(string s) {
    int ans = s.length();
    vector<int> count(26);

    for (const char c : s)
      ++count[c - 'a'];

    const int mx = ranges::max(count);
    for (int target = 1; target <= mx; ++target)
      ans = min(ans, getMinOperations(count, target));

    return ans;
  }

 private:
  int getMinOperations(const vector<int>& count, int target) {
    // dp[i] := the minimum number of operations to make the frequency of
    // (i..25)-th (0-indexed) letters equal to `target`.
    vector<int> dp(27);

    for (int i = 25; i >= 0; --i) {
      // 1. Delete all the i-th letters.
      const int deleteAllToZero = count[i];
      // 2. Insert/delete the i-th letters to have `target` number of letters.
      const int deleteOrInsertToTarget = abs(target - count[i]);
      // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
      dp[i] = min(deleteAllToZero, deleteOrInsertToTarget) + dp[i + 1];
      if (i + 1 < 26 && count[i + 1] < target) {
        const int nextDeficit = target - count[i + 1];
        // Make the frequency of the i-th letter equal to the `target` or 0.
        const int needToChange =
            count[i] > target ? count[i] - target : count[i];
        const int changeToTarget =
            nextDeficit > needToChange
                // 3. Change all the i-th letters to the next letter and then
                // insert the remaining deficit for the next letter.
                ? needToChange + (nextDeficit - needToChange)
                // 4. Change `nextDeficit` i-th letters to the next letter and
                // then delete the remaining i-th letters.
                : nextDeficit + (needToChange - nextDeficit);
        dp[i] = min(dp[i], changeToTarget + dp[i + 2]);
      }
    }

    return dp[0];
  }
};
}

// 解法 2 · 优化前
// 1. 统计 $s$ 每种字母的个数，记到一个长为 $26$ 的 $cnt$ 数组中。 2. 设 $m = max(cnt)$。枚举每种字母都变成 $target$，其中 $target=0,1,2,\ldots,m$。 3. 每种字母的个数要么变成 $0$，要么变成 $target$。 4. 分析性质（下文细说），发现需要写一个线性 DP，决策： 1. 当前字母的个数单独变成 $0$ 或者 $target$； 2. 当前字母和下一个字母的个数一起考虑，变成 $0$ 或者 $target$。 比如 a 出现了 $6$ 次，b 出现了 $2$ 次，$target = 3$。 - 如果 $6$ 和 $2$ 都单独变成 $3$（使用操作一和操作二），那么需要操作 $(6-3)+(3-2)=4$ 次。
// 时间复杂度：O(n／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(／\Sigma／)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/428/d/README.md
namespace method2 {
class Solution {
public:
    int makeStringGood(string s) {
        int cnt[26]{};
        for (char b : s) {
            cnt[b - 'a']++;
        }
        int m = ranges::max(cnt);

        int ans = s.length(); // target = 0 时的答案
        int f[27]{};
        for (int target = 1; target <= m; target++) {
            f[25] = min(cnt[25], abs(cnt[25] - target));
            for (int i = 24; i >= 0; i--) {
                int x = cnt[i], y = cnt[i + 1];
                // 单独操作 x（变成 target 或 0）
                f[i] = f[i + 1] + min(x, abs(x - target));
                // x 变成 target 或 0，y 变成 target
                if (y < target) { // 只有当 y 需要变大时，才去执行第三种操作
                    int t = x > target ? target : 0;
                    f[i] = min(f[i], f[i + 2] + max(x - t, target - y));
                }
            }
            ans = min(ans, f[0]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
