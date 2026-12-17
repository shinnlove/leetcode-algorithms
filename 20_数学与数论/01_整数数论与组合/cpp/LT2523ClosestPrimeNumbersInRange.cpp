// LeetCode 2523 · 范围内最接近的两个质数 / Closest Prime Numbers in Range · Medium
// 配套笔记  ../LT_2523_数学与数论_范围内最接近的两个质数.md
// 手算样例 1（参数列表 → 参考结果）  [10,19] → [11,13]
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1083
// https://leetcode.cn/problems/closest-prime-numbers-in-range/
// 线性筛、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2523.Closest%20Prime%20Numbers%20in%20Range/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/326/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 线性筛
// 在 $[left,right]$ 中找差最小的相邻质数对。 $right≤ 10^6$，对区间内每个数单独判素会重复做试除。 线性筛一次求出 $[2,right]$ 的全部质数，再过滤落在区间内的部分，扫描相邻差并记录最小者。区间内质数不足两个则返回 $[-1,-1]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n = right。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2523.Closest%20Prime%20Numbers%20in%20Range/README.md
namespace method1 {
class Solution {
public:
    vector<int> closestPrimes(int left, int right) {
        int cnt = 0;
        bool st[right + 1];
        memset(st, 0, sizeof st);
        int prime[right + 1];
        for (int i = 2; i <= right; ++i) {
            if (!st[i]) {
                prime[cnt++] = i;
            }
            for (int j = 0; prime[j] <= right / i; ++j) {
                st[prime[j] * i] = true;
                if (i % prime[j] == 0) {
                    break;
                }
            }
        }
        int i = -1, j = -1;
        for (int k = 0; k < cnt; ++k) {
            if (prime[k] >= left && prime[k] <= right) {
                if (i == -1) {
                    i = k;
                }
                j = k;
            }
        }
        vector<int> ans = {-1, -1};
        if (i == j || i == -1) return ans;
        int mi = 1 << 30;
        for (int k = i; k < j; ++k) {
            int d = prime[k + 1] - prime[k];
            // 边界自测  令 d 恰好等于 mi，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (d < mi) {
                mi = d;
                ans[0] = prime[k];
                ans[1] = prime[k + 1];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// 分两步： 1. 筛质数，做法见 204. 计数质数。 2. 找 $[left,right]$ 范围内的最小质数间隙（prime gap），暴力枚举范围内的所有相邻质数即可。 1. 找范围内的第一个质数可以用二分查找。 2. 可以往质数表末尾额外插入 $2$ 个 $10^6+1$，这样无需判断下标是否越界。
// 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/326/d/README.md
namespace method2 {
const int MX = 1e6;
vector<int> primes;

int init = []() {
    bool np[MX + 1]{};
    for (int i = 2; i <= MX; ++i)
        if (!np[i]) {
            primes.push_back(i);
            for (int j = i; j <= MX / i; ++j) // 避免溢出的写法
                np[i * j] = true;
        }
    primes.push_back(MX + 1);
    primes.push_back(MX + 1); // 保证下面下标不会越界
    return 0;
}();

class Solution {
public:
    vector<int> closestPrimes(int left, int right) {
        int p = -1, q = -1;
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        int i = lower_bound(primes.begin(), primes.end(), left) - primes.begin();
        for (; primes[i + 1] <= right; ++i)
            if (p < 0 || primes[i + 1] - primes[i] < q - p) {
                p = primes[i];
                q = primes[i + 1];
            }
        return {p, q};
    }
};
}

// 解法 3 · 逐项维护状态
// 时间 O(nlog(log n))，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2523.%20Closest%20Prime%20Numbers%20in%20Range
namespace method3 {
class Solution {
 public:
  vector<int> closestPrimes(int left, int right) {
    const vector<bool> isPrime = sieveEratosthenes(right + 1);
    vector<int> primes;

    for (int i = left; i <= right; ++i)
      if (isPrime[i])
        primes.push_back(i);

    if (primes.size() < 2)
      return {-1, -1};

    // 给 minDiff 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int minDiff = INT_MAX;
    int num1 = -1;
    int num2 = -1;

    for (int i = 1; i < primes.size(); ++i) {
      const int diff = primes[i] - primes[i - 1];
      if (diff < minDiff) {
        minDiff = diff;
        num1 = primes[i - 1];
        num2 = primes[i];
      }
    }

    return {num1, num2};
  }

 private:
  vector<bool> sieveEratosthenes(int n) {
    vector<bool> isPrime(n, true);
    isPrime[0] = false;
    isPrime[1] = false;
    for (int i = 2; i * i < n; ++i)
      if (isPrime[i])
        for (int j = i * i; j < n; j += i)
          isPrime[j] = false;
    return isPrime;
  }
};
}

using Solution = method1::Solution;
