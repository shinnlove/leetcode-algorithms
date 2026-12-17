# LeetCode 483 · 最小好进制 / Smallest Good Base · Hard
# 配套笔记  ../LT_0483_二分查找_最小好进制.md
# 手算样例 1（参数列表 → 参考结果）  ["13"] → "3"
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1634
# https://leetcode.cn/problems/smallest-good-base/
# 二分查找、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0483.Smallest%20Good%20Base/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/483.%20Smallest%20Good%20Base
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

# 解法 1 · 二分查找
# 找最小进制 $k≥ 2$，使 $n$ 在该进制下全是 $1$。 $k=n-1$ 一定可行（ $11_k$），但 $n$ 达 $10^{18}$，不能从 $2$ 扫到 $n$。 位数 $m+1$ 满足 $m<60$。从大 $m$ 往小枚举，对 $k$ 二分使 $1+k+…+k^m$ 等于 $n$。更大的 $m$ 对应更小的 $k$，因此从 $63$ 向下能先碰到最小进制。 等比和关于 $k$ 单调，二分有意义。找不到则退回 $n-1$。
# 时间复杂度 O(log^2 n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0483.Smallest%20Good%20Base/README.md
class SolutionV1:
    def smallestGoodBase(self, n: str) -> str:
        def cal(k, m):
            p = s = 1
            for i in range(m):
                p *= k
                # 1. 本轮对 s 的贡献是 p。手推时保留累加前后的两个值，检查是否多算了一次。
                s += p
            return s

        # 2. 样例 1 中的一步  n="13" → num=13。
        num = int(n)
        for m in range(63, 1, -1):
            l, r = 2, num - 1
            while l < r:
                # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                mid = (l + r) >> 1
                if cal(mid, m) >= num:
                    # 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                    r = mid
                else:
                    l = mid + 1
            if cal(l, m) == num:
                return str(l)
        return str(num - 1)

# 解法 2 · 逐项维护状态
# 时间 O(log^2n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/483.%20Smallest%20Good%20Base
class SolutionV2:
  def smallestGoodBase(self, n: str) -> str:
    n = int(n)

    for m in range(int(math.log(n, 2)), 1, -1):
      k = int(n**m**-1)
      if (k**(m + 1) - 1) // (k - 1) == n:
        return str(k)

    return str(n - 1)

Solution = SolutionV1
