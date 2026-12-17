# LeetCode 1497 · 检查数组对是否可以被 k 整除 / Check If Array Pairs Are Divisible by k · Medium
# 配套笔记  ../LT_1497_数组与哈希_检查数组对是否可以被_k_整除.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,10,6,7,8,9],5] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1017
# https://leetcode.cn/problems/check-if-array-pairs-are-divisible-by-k/
# 统计余数、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1497.Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1497.%20Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k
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

# 解法 1 · 统计余数
# 两数之和能被 $k$ 整除当且仅当余数之和为 $0$ 或 $k$。 $n≤ 10^5$，统计 $x\bmod k$ 的频次：余数 $0$ 必须成对，其余 $i$ 与 $k-i$ 个数须相等（ $k$ 为偶数时 $k/2$ 亦须成对，等式同样覆盖）。 两个数 $a$ 和 $b$ 的和能被 $k$ 整除，当且仅当这两个数分别对 $k$ 取模的结果之和能被 $k$ 整除。 因此，我们可以统计数组中每个数对 $k$ 取模的结果，即余数，记录在数组 $cnt$ 中。然后我们遍历数组 $cnt$，对于范围在 $[1,..k-1]$ 的每个数 $i$，如果 $cnt[i]$ 和 $cnt[k-i]$ 的值不相等，说明无法将数组中的数字分为 $n/2$ 对，使得每对数字的和都能被 $k$ 整除。如果 $cnt[0]$ 的值不是偶数，也说明无法将数组中的数字分为 $n/2$ 对，使得每对数字的和都能被 $k$ 整除。
# 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1497.Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k/README.md
class SolutionV1:
    def canArrange(self, arr: list[int], k: int) -> bool:
        cnt = Counter(x % k for x in arr)
        return cnt[0] % 2 == 0 and all(cnt[i] == cnt[k - i] for i in range(1, k))

# 解法 2 · 逐项维护状态
# 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1497.%20Check%20If%20Array%20Pairs%20Are%20Divisible%20by%20k
class SolutionV2:
  def canArrange(self, arr: list[int], k: int) -> bool:
    count = [0] * k

    for a in arr:
      a %= k
      # count 以 a if a >= 0 else a + k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      count[a if a >= 0 else a + k] += 1

    return (count[0] % 2 == 0 and
            all(count[i] == count[k - i]
                for i in range(1, k // 2 + 1)))

Solution = SolutionV1
