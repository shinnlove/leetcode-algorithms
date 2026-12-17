// LeetCode 1925 · 统计平方和三元组的数目 / Count Square Sum Triples · Easy
// 配套笔记  ../LT_1925_数学与数论_统计平方和三元组的数目.md
// 手算样例 1（参数列表 → 参考结果）  [5] → 2
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1272
// https://leetcode.cn/problems/count-square-sum-triples/
// 枚举、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1925.Count%20Square%20Sum%20Triples/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1925.%20Count%20Square%20Sum%20Triples
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $n$ 通常不超过 $250$，枚举 $a,b$ 再检验 $a^2+b^2$ 是否为不超过 $n$ 的完全平方，次数为 $O(n^2)$，可以接受。 对每个数对取整数平方根 $c$，若 $c· c$ 还原且 $c≤ n$ 则计入。 $a$、 $b$ 独立枚举，故 $(a,b,c)$ 与 $(b,a,c)$ 均统计。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1925.Count%20Square%20Sum%20Triples/README.md
namespace method1 {
class Solution {
public:
    int countTriples(int n) {
        int ans = 0;
        for (int a = 1; a < n; ++a) {
            for (int b = 1; b < n; ++b) {
                int x = a * a + b * b;
                int c = static_cast<int>(sqrt(x));
                if (c <= n && c * c == x) {
                    ++ans;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1925.%20Count%20Square%20Sum%20Triples
namespace method2 {
class Solution {
 public:
  int countTriples(int n) {
    int ans = 0;
    unordered_set<int> squared;

    for (int i = 1; i <= n; ++i)
      squared.insert(i * i);

    for (const int a : squared)
      for (const int b : squared)
        if (squared.contains(a + b))
          ++ans;

    return ans;
  }
};
}

// 解法 3 · 数论分块 + 容斥原理
// - 时间复杂度：$O(nlog n)$ 或 $O(n)$。枚举 $O(\sqrt n· \sqrt n) = O(n)$ 次，每次花费 $O(log n)$ 的时间计算 GCD。如果预处理 $\sqrt {2n}$ 以内的数对 GCD，则可以做到 $O(n)$ 时间，参考 Python3 写法二。 - 空间复杂度：$O(1)$。 更仔细地考察枚举 $(u,v)$ 计算 $≤ft⌊\dfrac{2n}{u^2+v^2}\right⌋$ 的过程： - 当 $u≤ \sqrt[3] {n}$ 时，枚举 $(u,v)$ 的循环次数为 $O(n^{2/3})$。
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/56/a/1925.md
namespace method3 {
constexpr int MX = 23; // floor(sqrt(250 * 2)) + 1
int mu[MX];
vector<int> divisors[MX];

int init = [] {
    // 预处理莫比乌斯函数
    // 当 n > 1 时，sum_{d|n} mu[d] = 0
    // 所以 mu[n] = -sum_{d|n ∧ d<n} mu[d]
    mu[1] = 1;
    for (int i = 1; i < MX; i++) {
        for (int j = i * 2; j < MX; j += i) {
            mu[j] -= mu[i]; // i 是 j 的真因子
        }
    }

    // 预处理不含平方因子的因子列表，用于 count_coprime
    for (int i = 1; i < MX; i++) {
        if (mu[i]) {
            for (int j = i; j < MX; j += i) {
                divisors[j].push_back(i); // i 是 j 的因子，且 mu[i] != 0
            }
        }
    }
    return 0;
}();

class Solution {
    // 返回 [1,n] 中与 x 互质的整数个数
    int count_coprime(int n, int x) {
        int res = 0;
        for (int d : divisors[x]) {
            res += mu[d] * (n / d);
        }
        return res;
    }

    // 返回 [1,n] 中与奇数 x 互质的奇数个数
    // 与 x 互质的整数个数 - 与 x 互质的偶数个数
    int count_coprime_odd(int n, int x) {
        return count_coprime(n, x) - count_coprime(n / 2, x);
    }

public:
    int countTriples(int n) {
        int ans = 0;
        for (int u = 3; u * u < n * 2; u += 2) {
            for (int l = 1, r; l < u && u * u + l * l <= n * 2; l = r + 1) {
                int num = n * 2 / (u * u + l * l);
                // 对于 [l,r] 中的整数 v，floor(2n / (u^2 + v^2)) 都等于 num
                r = min((int) sqrt(n * 2 / num - u * u), u - 1); // 推导过程见题解
                // 只有与 u 互质的奇数 v 才能得到本原勾股数组
                int num_coprime_odd_v = count_coprime_odd(r, u) - count_coprime_odd(l - 1, u);
                ans += num * num_coprime_odd_v;
            }
        }
        return ans * 2; // (a,b,c) 和 (b,a,c) 各算一次
    }
};
}

using Solution = method1::Solution;
