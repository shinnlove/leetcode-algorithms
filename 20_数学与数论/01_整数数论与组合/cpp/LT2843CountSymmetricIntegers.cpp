// LeetCode 2843 · 统计对称整数的数目 /   Count Symmetric Integers · Easy
// 配套笔记  ../LT_2843_数学与数论_统计对称整数的数目.md
// 手算样例 1（参数列表 → 参考结果）  [1,100] → 9
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1107
// https://leetcode.cn/problems/count-symmetric-integers/
// 枚举、上下界数位 DP
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2843.Count%20Symmetric%20Integers/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/a/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $high≤ 10^4$，枚举区间内每个整数并判断位数为偶数且左右半段数字和相等即可。无需数位 DP。
// 时间复杂度 O(n log m)，空间复杂度 O(log m)。其中 n 是 [low, high] 中整数的个数，而 m 是题目中给出的最大整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2843.Count%20Symmetric%20Integers/README.md
namespace method1 {
class Solution {
public:
    int countSymmetricIntegers(int low, int high) {
        int ans = 0;
        auto f = [](int x) {
            string s = to_string(x);
            int n = s.size();
            if (n & 1) {
                return 0;
            }
            int a = 0, b = 0;
            for (int i = 0; i < n / 2; ++i) {
                a += s[i] - '0';
                b += s[n / 2 + i] - '0';
            }
            return a == b ? 1 : 0;
        };
        for (int x = low; x <= high; ++x) {
            // 本轮对 ans 的贡献是 f(x)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += f(x);
        }
        return ans;
    }
};
}

// 解法 2 · 上下界数位 DP
// 以 dfs(0, -1, 0, true, true) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// - 时间复杂度：$O((high - low)log high)$。 - 空间复杂度：$O(log high)$。 如果 $high = 10^{18}$，方法一就超时了，怎么办？ 前置知识： 状态定义：$dfs(i, start, diff,limitLow,limitHigh)$ 表示构造第 $i$ 位及其之后数位的合法方案数，其余参数的含义为： - $start$ 表示从左往右第一个非零数字的下标。用于判断现在处于对称整数的左半还是右半。 - $diff$ 表示左半数字与右半数字之差。如果最终 $diff=0$，则说明我们成功构造出一个对称整数。 - $limitHigh$ 表示当前是否受到了 $high$ 的约束（我们要构造的数字不能超过 $high$）。若为真，则第 $i$ 位填入的数字至多为 $high[i]$，否则至多为 $9$，这个数记作 $hi$。
// 时间复杂度：O(D^2n^3)，其中 D=10，n=O(log high)。由于每个状态只会计算一次，动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题 i 有 O(n) 个，start 有 O(n) 个，diff 有 O(Dn) 个，所以状态个数为 O(Dn^3)，单个状态的计算时间为 O(D)，所以总的时间复杂度为 O(D^2n^3)。 空间复杂度：O(Dn^3)。保存多少状态，就需要多少空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/a/README.md
namespace method2 {
class Solution {
public:
    int countSymmetricIntegers(int low, int high) {
        string low_s = to_string(low), high_s = to_string(high);
        int n = high_s.size();
        int diff_lh = n - low_s.size();

        // dfs 中的 start <= diff_lh，左半元素和 <= floor(n/2) * 9
        vector memo(n, vector(diff_lh + 1, vector<int>(n / 2 * 9 + 1, -1)));
        auto dfs = [&](this auto&& dfs, int i, int start, int diff, bool limit_low, bool limit_high) -> int {
            if (diff < 0) {
                return 0;
            }
            if (i == n) {
                return diff == 0;
            }

            // start 当 is_num 用
            if (start != -1 && !limit_low && !limit_high && memo[i][start][diff] != -1) {
                return memo[i][start][diff];
            }

            int lo = limit_low && i >= diff_lh ? low_s[i - diff_lh] - '0' : 0;
            int hi = limit_high ? high_s[i] - '0' : 9;

            // 如果前面没有填数字，且剩余数位个数是奇数，那么当前数位不能填数字
            if (start < 0 && (n - i) % 2) {
                // 如果必须填数字（lo > 0），不合法，返回 0
                return lo > 0 ? 0 : dfs(i + 1, start, diff, true, false);
            }

            int res = 0;
            bool is_left = start < 0 || i < (start + n) / 2;
            for (int d = lo; d <= hi; d++) {
                res += dfs(i + 1,
                           start < 0 && d > 0 ? i : start, // 记录第一个填数字的位置
                           diff + (is_left ? d : -d), // 左半 +，右半 -
                           limit_low && d == lo,
                           limit_high && d == hi);
            }

            if (start != -1 && !limit_low && !limit_high) {
                memo[i][start][diff] = res;
            }
            return res;
        };
        return dfs(0, -1, 0, true, true);
    }
};
}

// 解法 3 · 乘除取位、递归调用实现
// 时间 O(high)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2843.%20Count%20Symmetric%20Integers
namespace method3 {
class Solution {
 public:
  int countSymmetricIntegers(int low, int high) {
    int ans = 0;

    for (int num = low; num <= high; ++num)
      if (isSymmetricInteger(num))
        ++ans;

    return ans;
  }

 private:
  bool isSymmetricInteger(int num) {
    if (num >= 10 && num <= 99)
      return num / 10 == num % 10;
    if (num >= 1000 && num <= 9999) {
      const int left = num / 100;
      const int right = num % 100;
      return left / 10 + left % 10 == right / 10 + right % 10;
    }
    return false;
  }
};
}

using Solution = method1::Solution;
