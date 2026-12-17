// LeetCode 313 · 超级丑数 / Super Ugly Number · Medium
// 配套笔记  ../LT_0313_动态规划_超级丑数.md
// 手算样例 1（参数列表 → 参考结果）  [12,[2,7,13,19]] → 32
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #956
// https://leetcode.cn/problems/super-ugly-number/
// 优先队列（小根堆）、堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0313.Super%20Ugly%20Number/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（小根堆）
// 超级丑数只含给定质因子。若从小到大枚举正整数并试除，当 $n$ 很大时线性扫描过慢。 从 $1$ 出发，每次弹出堆顶 $x$，再把 $x× p$ 压回（防止溢出）。遇 $x$ 能被当前 $p$ 整除则停止后续质数，相当于欧拉筛去重。弹出 $n$ 次即为第 $n$ 个。 我们用一个优先队列（小根堆）维护所有可能的超级丑数，初始时将 $1$ 放入队列中。 每次从队列中取出最小的超级丑数 $x$，将 $x$ 乘以数组 `primes` 中的每个数，将乘积放入队列中，然后重复上述操作 $n$ 次即可得到第 $n$ 个超级丑数。 由于题目保证第 $n$ 个超级丑数在 $32$ 位带符号整数范围内，因此，我们将乘积放入队列之前，可以先判断乘积是否超过 $2^{31} - 1$，如果超过，则不需要将乘积放入队列中。另外，可以使用欧拉筛优化。
// 时间复杂度 O(nm log (nm))，空间复杂度 O(nm)。其中 m 和 n 分别为数组 primes 的长度和给定的整数 n。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0313.Super%20Ugly%20Number/README.md
namespace method1 {
class Solution {
public:
    int nthSuperUglyNumber(int n, vector<int>& primes) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> q;
        q.push(1);
        int x = 0;
        while (n--) {
            x = q.top();
            q.pop();
            for (int& k : primes) {
                if (x <= INT_MAX / k) {
                    q.push(k * x);
                }
                if (x % k == 0) {
                    break;
                }
            }
        }
        return x;
    }
};
}

// 解法 2 · 堆
// 时间 O(nlog k)，空间 O(k)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
namespace method2 {
class Solution {
 public:
  int nthSuperUglyNumber(int n, vector<int>& primes) {
    const int k = primes.size();
    vector<int> indices(k);
    vector<int> uglyNums{1};

    // 边界自测  令 uglyNums.size() 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
    while (uglyNums.size() < n) {
      vector<int> nexts(k);
      for (int i = 0; i < k; ++i)
        nexts[i] = uglyNums[indices[i]] * primes[i];
      const int next = ranges::min(nexts);
      for (int i = 0; i < k; ++i)
        if (next == nexts[i])
          ++indices[i];
      uglyNums.push_back(next);
    }

    return uglyNums.back();
  }
};
}

using Solution = method1::Solution;
