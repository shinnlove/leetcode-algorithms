# LeetCode 1218 · 最长定差子序列 / Longest Arithmetic Subsequence of Given Difference · Medium
# 11_动态规划 / 03_子序列与字符串 · 全局 #931
# https://leetcode.cn/problems/longest-arithmetic-subsequence-of-given-difference/
# 动态规划、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1218.Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1218.%20Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference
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

# 解法 1 · 动态规划
# 子序列需保持原相对顺序且公差固定为 $difference$。 $n ≤ 10^5$，枚举子集不可行。以 $x$ 结尾的最长长度只依赖以 $x-difference$ 结尾的长度，且该前驱若存在必已在此前出现。 从左到右扫描，令 $f[x]=f[x-difference]+1$。哈希表按值索引前驱，一遍得到所有结尾处的最长长度，取最大即可。 我们可以使用哈希表 $f$ 来存储以 $x$ 结尾的最长等差子序列的长度。 遍历数组 $arr$，对于每个元素 $x$，我们更新 $f[x]$ 为 $f[x - difference] + 1$。 遍历结束后，我们返回 $f$ 中的最大值作为答案返回即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1218.Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference/README.md
class SolutionV1:
    def longestSubsequence(self, arr: list[int], difference: int) -> int:
        f = defaultdict(int)
        for x in arr:
            f[x] = f[x - difference] + 1
        return max(f.values())

# 解法 2 · 状态递推
# 完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。
# 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1218.%20Longest%20Arithmetic%20Subsequence%20of%20Given%20Difference
class SolutionV2:
  def longestSubsequence(self, arr: list[int], difference: int) -> int:
    ans = 0
    lengthAt = {}

    for a in arr:
      lengthAt[a] = lengthAt.get(a - difference, 0) + 1
      ans = max(ans, lengthAt[a])

    return ans

Solution = SolutionV1
