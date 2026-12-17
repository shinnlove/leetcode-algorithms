// LeetCode 3343 · 统计平衡排列的数目 / Count Number of Balanced Permutations · Hard
// 配套笔记  ../LT_3343_动态规划_统计平衡排列的数目.md
// 手算样例 1（参数列表 → 参考结果）  ["123"] → 2
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1747
// https://leetcode.cn/problems/count-number-of-balanced-permutations/
// 记忆化搜索 + 组合数学、记忆化、动态规划、排序、DFS、记忆化、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3343.Count%20Number%20of%20Balanced%20Permutations/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3343.%20Count%20Number%20of%20Balanced%20Permutations
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/422/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索 + 组合数学
// 平衡排列要求奇数位数字和等于偶数位。总和为奇数则无解。 $n ≤ 80$，不能枚举排列，应按数字种类分配到奇偶两位。 $dfs(i,j,a,b)$ 表示从数字 $i$ 起，奇数位还需和 $j$、还需 $a$ 个位置，偶数位还需 $b$ 个位置。对数字 $i$ 枚举分给奇数位的个数 $l$，偶数位得 $r=cnt[i]-l$。 方案数乘组合数 $C_a^l C_b^r$，再递归下一种数字。各位独立，组合数避免对相同数字重复计数。
// 时间复杂度 O(／\Sigma／n^2(n + ／\Sigma／))，空间复杂度 O(n^2／\Sigma／^2)。其中 ／\Sigma／ 表示数字的种类数，本题中 ／\Sigma／ = 10。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3343.Count%20Number%20of%20Balanced%20Permutations/README.md
namespace method1 {
using ll = long long;
const int MX = 80;
const int MOD = 1e9 + 7;
ll c[MX][MX];

auto init = [] {
    c[0][0] = 1;
    for (int i = 1; i < MX; ++i) {
        c[i][0] = 1;
        for (int j = 1; j <= i; ++j) {
            c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % MOD;
        }
    }
    return 0;
}();

class Solution {
public:
    int countBalancedPermutations(string num) {
        int cnt[10]{};
        int s = 0;
        for (char& c : num) {
            ++cnt[c - '0'];
            s += c - '0';
        }
        if (s % 2) {
            return 0;
        }
        int n = num.size();
        int m = n / 2 + 1;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[10][s / 2 + 1][m][m + 1];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i, int j, int a, int b) -> int {
            if (i > 9) {
                return ((j | a | b) == 0 ? 1 : 0);
            }
            if (a == 0 && j) {
                return 0;
            }
            if (f[i][j][a][b] != -1) {
                // 2. 需要交出的状态是 f[i][j][a][b]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i][j][a][b];
            }
            int ans = 0;
            for (int l = 0; l <= min(cnt[i], a); ++l) {
                int r = cnt[i] - l;
                if (r >= 0 && r <= b && l * i <= j) {
                    int t = c[a][l] * c[b][r] % MOD * dfs(i + 1, j - l * i, a - l, b - r) % MOD;
                    ans = (ans + t) % MOD;
                }
            }
            return f[i][j][a][b] = ans;
        };
        return dfs(0, s / 2, n / 2, (n + 1) / 2);
    }
};
}

// 解法 2 · 记忆化、动态规划、排序
// 时间 O(n^3)，空间 O(n^3)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3343.%20Count%20Number%20of%20Balanced%20Permutations
namespace method2 {
class Solution {
 public:
  int countBalancedPermutations(string num) {
    vector<int> nums = getNums(num);
    const int sum = accumulate(nums.begin(), nums.end(), 0);
    if (sum % 2 == 1)
      return 0;

    ranges::sort(nums, greater<>());

    const int even = (nums.size() + 1) / 2;
    const int odd = nums.size() / 2;
    const int evenBalance = sum / 2;
    vector<vector<vector<long>>> mem(
        even + 1,
        vector<vector<long>>(odd + 1, vector<long>(evenBalance + 1, -1)));
    const long perm = getPerm(nums);
    return countBalancedPermutations(nums, even, odd, evenBalance, mem) *
           modInverse(perm) % kMod;
  }

 private:
  static constexpr int kMod = 1'000'000'007;

  // Returns the number of permutations where there are `even` even indices
  // left, `odd` odd indices left, and `evenBalance` is the target sum of the
  // remaining numbers to be placed in even indices.
  long countBalancedPermutations(const vector<int>& nums, int even, int odd,
                                 int evenBalance,
                                 vector<vector<vector<long>>>& mem) {
    // 边界自测  令 evenBalance 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
    if (evenBalance < 0)
      return 0;
    if (even == 0)
      return evenBalance == 0 ? factorial(odd) : 0;
    const int index = nums.size() - (even + odd);
    if (odd == 0) {
      long remainingSum = 0;
      for (int i = index; i < nums.size(); ++i)
        remainingSum += nums[i];
      return (remainingSum == evenBalance) ? factorial(even) : 0;
    }
    if (mem[even][odd][evenBalance] != -1)
      return mem[even][odd][evenBalance];
    const long placeEven =
        countBalancedPermutations(nums, even - 1, odd,
                                  evenBalance - nums[index], mem) *
        even % kMod;
    const long placeOdd =
        countBalancedPermutations(nums, even, odd - 1, evenBalance, mem) * odd %
        kMod;
    return mem[even][odd][evenBalance] = (placeEven + placeOdd) % kMod;
  }

  vector<int> getNums(const string& num) {
    vector<int> nums;
    for (const char c : num)
      nums.push_back(c - '0');
    return nums;
  }

  long getPerm(const vector<int>& nums) {
    long res = 1;
    vector<int> count(10);
    for (const int num : nums)
      ++count[num];
    for (const int freq : count)
      res = res * factorial(freq) % kMod;
    return res;
  }

  long factorial(int n) {
    long res = 1;
    for (int i = 2; i <= n; ++i)
      res = res * i % kMod;
    return res;
  }

  long modInverse(long a) {
    long m = kMod;
    long y = 0;
    long x = 1;
    while (a > 1) {
      const long q = a / m;
      long t = m;
      m = a % m;
      a = t;
      t = y;
      y = x - q * y;
      x = t;
    }
    return x < 0 ? x + kMod : x;
  }
};
}

// 解法 3 · DFS、记忆化、前缀和
// 以 dfs(9, n1, total / 2) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间复杂度：O(n^2S)，其中 n 为 num 的长度，S 为 num 的数字和的一半，这不超过 9n/2。注意本题要把状态 i 和枚举 k 结合起来看，这二者一起是 O(n) 的。 空间复杂度：O(DnS)，其中 D=10。保存多少状态，就需要多少空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/422/d/README.md
namespace method3 {
const int MOD = 1'000'000'007;
const int MX = 41;

long long F[MX]; // F[i] = i!
long long INV_F[MX]; // INV_F[i] = i!^-1

long long pow(long long x, int n) {
    long long res = 1;
    for (; n; n /= 2) {
        if (n % 2) {
            res = res * x % MOD;
        }
        x = x * x % MOD;
    }
    return res;
}

auto init = [] {
    F[0] = 1;
    for (int i = 1; i < MX; i++) {
        F[i] = F[i - 1] * i % MOD;
    }
    INV_F[MX - 1] = pow(F[MX - 1], MOD - 2);
    for (int i = MX - 1; i; i--) {
        INV_F[i - 1] = INV_F[i] * i % MOD;
    }
    return 0;
}();

class Solution {
public:
    int countBalancedPermutations(string num) {
        int cnt[10]{};
        int total = 0;
        for (char c : num) {
            cnt[c - '0']++;
            total += c - '0';
        }

        if (total % 2) {
            return 0;
        }

        // 原地求前缀和
        partial_sum(cnt, cnt + 10, cnt);

        int n = num.size(), n1 = n / 2;
        vector memo(10, vector(n1 + 1, vector<int>(total / 2 + 1, -1))); // -1 表示没有计算过
        auto dfs = [&](this auto& dfs, int i, int left1, int left_s) -> int {
            if (i < 0) {
                return left_s == 0;
            }
            int& res = memo[i][left1][left_s]; // 注意这里是引用
            if (res != -1) { // 之前计算过
                return res;
            }
            res = 0;
            int c = cnt[i] - (i ? cnt[i - 1] : 0);
            int left2 = cnt[i] - left1;
            for (int k = max(c - left2, 0); k <= min(c, left1) && k * i <= left_s; k++) {
                int r = dfs(i - 1, left1 - k, left_s - k * i);
                res = (res + r * INV_F[k] % MOD * INV_F[c - k]) % MOD;
            }
            return res;
        };
        return F[n1] * F[n - n1] % MOD * dfs(9, n1, total / 2) % MOD;
    }
};
}

using Solution = method1::Solution;
