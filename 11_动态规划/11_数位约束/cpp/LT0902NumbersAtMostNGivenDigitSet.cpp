// LeetCode 902 · 最大为 N 的数字组合 / Numbers At Most N Given Digit Set · Hard
// 配套笔记  ../LT_0902_动态规划_最大为_N_的数字组合.md
// 手算样例 1（参数列表 → 参考结果）  [["1","3","5","7"],100] → 20
// 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
// 11_动态规划 / 11_数位约束 · 全局 #848
// https://leetcode.cn/problems/numbers-at-most-n-given-digit-set/
// 数位 DP、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0902.Numbers%20At%20Most%20N%20Given%20Digit%20Set/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/902.%20Numbers%20At%20Most%20N%20Given%20Digit%20Set
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数位 DP
// 用给定数位拼出不超过 $n$ 的正整数，按长度枚举全部排列会在接近 $n$ 的位数上重复展开相同前缀。方案数只取决于当前位、是否仍为前导零、以及是否贴着上界。 将 $n$ 写成字符串 $s$，记忆化搜索 $dfs(i, lead, limit)$：前导零可继续填 $0$，否则只能填 $digits$ 中的数字，并按 $limit$ 限制本界。处理完所有位后，非前导零的构造计为 $1$。 对于区间 $[l,..r]$ 问题，我们一般会将其转化为 $[1,..r]$ 然后再减去 $[1,..l - 1]$ 的问题，即： $$ ans = \sum_{i=1}^{r} ans_i - \sum_{i=1}^{l-1} ans_i $$ 不过对于本题而言，我们只需要求出区间 $[1,..r]$ 的值即可。 这里我们用记忆化搜索来实现数位 DP。从起点向下搜索，到最底层得到方案数，一层层向上返回答案并累加，最后从搜索起点得到最终的答案。
// 时间复杂度 O(D log n)，空间复杂度 O(log n)。其中 D = 10。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0902.Numbers%20At%20Most%20N%20Given%20Digit%20Set/README.md
namespace method1 {
class Solution {
public:
    int atMostNGivenDigitSet(vector<string>& digits, int n) {
        string s = to_string(n);
        unordered_set<int> nums;
        for (auto& x : digits) {
            nums.insert(stoi(x));
        }
        int m = s.size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[m];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i, bool lead, bool limit) -> int {
            if (i >= m) {
                return lead ? 0 : 1;
            }
            if (!lead && !limit && f[i] != -1) {
                // 2. 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i];
            }
            int up = limit ? s[i] - '0' : 9;
            int ans = 0;
            for (int j = 0; j <= up; ++j) {
                if (j == 0 && lead) {
                    ans += dfs(i + 1, true, limit && j == up);
                } else if (nums.count(j)) {
                    ans += dfs(i + 1, false, limit && j == up);
                }
            }
            if (!lead && !limit) {
                f[i] = ans;
            }
            return ans;
        };
        return dfs(0, true, true);
    }
};
}

// 解法 2 · 状态递推
// 时间 O(log n)，空间 O(log n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/902.%20Numbers%20At%20Most%20N%20Given%20Digit%20Set
namespace method2 {
class Solution {
 public:
  int atMostNGivenDigitSet(vector<string>& digits, int n) {
    int ans = 0;
    const string num = to_string(n);

    for (int i = 1; i < num.length(); ++i)
      ans += pow(digits.size(), i);

    for (int i = 0; i < num.length(); ++i) {
      bool dHasSameNum = false;
      for (const string& digit : digits) {
        if (digit[0] < num[i])
          ans += pow(digits.size(), num.length() - i - 1);
        else if (digit[0] == num[i])
          dHasSameNum = true;
      }
      if (!dHasSameNum)
        return ans;
    }

    return ans + 1;
  }
};
}

// 解法 3 · 哈希集合
// 时间 O(logn)，空间 O(logn)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/numbers-at-most-n-given-digit-set.cpp
namespace method3 {
// Time:  O(logn)
// Space: O(logn)

class Solution {
public:
    int atMostNGivenDigitSet(vector<string>& D, int N) {
        string str_N = to_string(N);
        unordered_set<string> set_D(D.cbegin(), D.cend());
        int result = 0;
        for (int i = 1 ; i < str_N.length() ; ++i) {
            result += pow(D.size(), i);  // x, xx, xxx
        }
        int i = 0;
        // assume N = 1234, D = 1, 2, 3, 4
        for (i = 0 ; i < str_N.length() ; ++i) {
            for (const auto& d : D) {
                if (d[0] < str_N[i]) {
                    // 11xx; 121x, 122x; 1231, 1232, 1233;
                    result += pow(D.size(), str_N.length() - i - 1);
                } else {
                    break;
                }
            }
            if (!set_D.count(string(1, str_N[i]))) {
                break;
            }
        }               
        return result + int(i == str_N.length());  // 1234
    }
};
}

using Solution = method1::Solution;
