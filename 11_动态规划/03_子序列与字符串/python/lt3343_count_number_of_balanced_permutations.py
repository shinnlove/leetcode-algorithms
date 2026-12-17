# LeetCode 3343 · 统计平衡排列的数目 / Count Number of Balanced Permutations · Hard
# 配套笔记  ../LT_3343_动态规划_统计平衡排列的数目.md
# 手算样例 1（参数列表 → 参考结果）  ["123"] → 2
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1747
# https://leetcode.cn/problems/count-number-of-balanced-permutations/
# 记忆化搜索 + 组合数学、记忆化、动态规划、排序、DFS、记忆化、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3343.Count%20Number%20of%20Balanced%20Permutations/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3343.%20Count%20Number%20of%20Balanced%20Permutations
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/422/d/README.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 记忆化搜索 + 组合数学
# 平衡排列要求奇数位数字和等于偶数位。总和为奇数则无解。 $n ≤ 80$，不能枚举排列，应按数字种类分配到奇偶两位。 $dfs(i,j,a,b)$ 表示从数字 $i$ 起，奇数位还需和 $j$、还需 $a$ 个位置，偶数位还需 $b$ 个位置。对数字 $i$ 枚举分给奇数位的个数 $l$，偶数位得 $r=cnt[i]-l$。 方案数乘组合数 $C_a^l C_b^r$，再递归下一种数字。各位独立，组合数避免对相同数字重复计数。
# 时间复杂度 O(／\Sigma／n^2(n + ／\Sigma／))，空间复杂度 O(n^2／\Sigma／^2)。其中 ／\Sigma／ 表示数字的种类数，本题中 ／\Sigma／ = 10。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3343.Count%20Number%20of%20Balanced%20Permutations/README.md
class SolutionV1:
    def countBalancedPermutations(self, num: str) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int, a: int, b: int) -> int:
            if i > 9:
                return (j | a | b) == 0
            if a == 0 and j:
                return 0
            ans = 0
            for l in range(min(cnt[i], a) + 1):
                r = cnt[i] - l
                if 0 <= r <= b and l * i <= j:
                    t = comb(a, l) * comb(b, r) * dfs(i + 1, j - l * i, a - l, b - r)
                    ans = (ans + t) % mod
            return ans

        # 2. 样例 1 中的一步  num="123" → nums=[1,2,3]。
        nums = list(map(int, num))
        s = sum(nums)
        if s % 2:
            return 0
        n = len(nums)
        mod = 10**9 + 7
        cnt = Counter(nums)
        return dfs(0, s // 2, n // 2, (n + 1) // 2)

# 解法 2 · 记忆化、动态规划、排序
# 时间 O(n^3)，空间 O(n^3)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3343.%20Count%20Number%20of%20Balanced%20Permutations
class SolutionV2:
  def countBalancedPermutations(self, num: str) -> int:
    nums = list(map(int, num))
    summ = sum(nums)
    if summ % 2 == 1:
      return 0

    nums.sort(reverse=True)

    @functools.lru_cache(None)
    def dp(even: int, odd: int, evenBalance: int) -> int:
      """
      Returns the number of permutations where there are `even` even indices
      left, `odd` odd indices left, and `evenBalance` is the target sum of the
      remaining numbers to be placed in even indices.
      """
      # 边界自测  令 evenBalance 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if evenBalance < 0:
        return 0
      if even == 0:
        return (evenBalance == 0) * math.factorial(odd)
      if odd == 0:
        return (sum(nums[-(even + odd):]) == evenBalance) * math.factorial(even)
      return (dp(even - 1, odd, evenBalance - nums[-(odd + even)]) * even +
              dp(even, odd - 1, evenBalance) * odd)

    MOD = 1_000_000_007
    perm = functools.reduce(lambda x, y: x * math.factorial(y),
                            collections.Counter(nums).values(), 1)
    return (dp(even=(len(nums) + 1) // 2,
               odd=len(nums) // 2,
               evenBalance=summ // 2) // perm) % MOD

# 解法 3 · DFS、记忆化、前缀和
# 时间复杂度：O(n^2S)，其中 n 为 num 的长度，S 为 num 的数字和的一半，这不超过 9n/2。注意本题要把状态 i 和枚举 k 结合起来看，这二者一起是 O(n) 的。 空间复杂度：O(DnS)，其中 D=10。保存多少状态，就需要多少空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/422/d/README.md
MODV3 = 1_000_000_007
MXV3 = 41

facV3 = [0] * MXV3  # f[i] = i!
facV3[0] = 1
for i in range(1, MXV3):
    facV3[i] = facV3[i - 1] * i % MODV3

inv_fV3 = [0] * MXV3  # inv_fV3[i] = i!^-1
inv_fV3[-1] = pow(facV3[-1], -1, MODV3)
for i in range(MXV3 - 1, 0, -1):
    inv_fV3[i - 1] = inv_fV3[i] * i % MODV3

class SolutionV3:
    def countBalancedPermutations(self, num: str) -> int:
        cnt = [0] * 10
        total = 0
        for c in map(int, num):
            cnt[c] += 1
            # 1. 本轮对 total 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
            total += c

        if total % 2:
            return 0

        pre = list(accumulate(cnt))

        # 2. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, left1: int, left_s: int) -> int:
            if i == 0:
                return inv_fV3[left1] * inv_fV3[cnt[0] - left1] % MODV3 if left_s == 0 and left1 <= cnt[0] else 0
            res = 0
            c = cnt[i]
            left2 = pre[i] - left1
            for k in range(max(c - left2, 0), min(c, left1, left_s // i) + 1):
                r = dfs(i - 1, left1 - k, left_s - k * i)
                res += r * inv_fV3[k] * inv_fV3[c - k]
            return res % MODV3

        n = len(num)
        n1 = n // 2
        return facV3[n1] * facV3[n - n1] * dfs(9, n1, total // 2) % MODV3

Solution = SolutionV1
