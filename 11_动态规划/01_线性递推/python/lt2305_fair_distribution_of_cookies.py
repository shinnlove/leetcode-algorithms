# LeetCode 2305 · 公平分发饼干 / Fair Distribution of Cookies · Medium
# 11_动态规划 / 01_线性递推 · 全局 #1629
# https://leetcode.cn/problems/fair-distribution-of-cookies/
# 回溯 + 剪枝、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2305.Fair%20Distribution%20of%20Cookies/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/297/c/c.md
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

# 解法 1 · 回溯 + 剪枝
# 要把 $n ≤ 8$ 包饼干分给 $k ≤ 8$ 个孩子并最小化最大份量。若无约束地枚举分配，状态数为 $k^n$，在上限附近过于庞大。 同一分配的不公平度与包的先后无关，但大包先放更容易触发剪枝。将包降序排列后回溯：若某孩子加上当前包已不小于已知答案则跳过；相邻孩子份量相同则视为对称，只尝试一种。全部包分完后用当前最大值更新答案。
# n 袋、k 个孩子。分配回溯最多 kⁿ 个叶子，保守 O(k^(n+1)) 时间、O(n+k) 递归空间；子集 DP 枚举子掩码 O(k·3ⁿ)，表 O(k·2ⁿ)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2305.Fair%20Distribution%20of%20Cookies/README.md
class SolutionV1:
    def distributeCookies(self, cookies: list[int], k: int) -> int:
        def dfs(i):
            if i >= len(cookies):
                nonlocal ans
                ans = max(cnt)
                return
            for j in range(k):
                if cnt[j] + cookies[i] >= ans or (j and cnt[j] == cnt[j - 1]):
                    continue
                cnt[j] += cookies[i]
                dfs(i + 1)
                cnt[j] -= cookies[i]

        ans = inf
        cnt = [0] * k
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        cookies.sort(reverse=True)
        dfs(0)
        return ans

# 解法 2 · 位运算
# --- 阅读提示：请注意「前 $i$ 个」和「第 $i$ 个」的区别，前者用来表示状态，后者用于参与状态转移。 定义 $f[i][j]$ 表示前 $i$ 个孩子分配的饼干集合为 $j$ 时，前 $i$ 个孩子的不公平程度的最小值。 下文中 $j \setminus s$ 表示从集合 $j$ 中去掉集合 $s$ 的元素后，剩余元素组成的集合。 考虑给第 $i$ 个孩子分配的饼干集合为 $s$，设集合 $s$ 的元素和为 $sum[s]$，分类讨论： - 如果 $sum[s] > f[i-1][j \setminus s]$，说明给第 $i$ 个孩子分配的饼干比前面的孩子多，不公平程度变为 $sum[s]$； - 如果 $sum[s] ≤ f[i-1][j \setminus s]$，说明给第 $i$ 个孩子分配的饼干没有比前面的孩子多，不公平程度不变，仍为 $f[i-1][j \setminus s]$。
# n 袋、k 个孩子。分配回溯最多 kⁿ 个叶子，保守 O(k^(n+1)) 时间、O(n+k) 递归空间；子集 DP 枚举子掩码 O(k·3ⁿ)，表 O(k·2ⁿ)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/297/c/c.md
class SolutionV2:
    def distributeCookies(self, cookies: List[int], k: int) -> int:
        m = 1 << len(cookies)
        SUM = [0] * m
        for i, v in enumerate(cookies):
            bit = 1 << i
            for j in range(bit):
                SUM[bit | j] = SUM[j] + v

        f = SUM.copy()
        for _ in range(1, k):
            for j in range(m - 1, 0, -1):
                s = j
                while s:
                    v = f[j ^ s]
                    if SUM[s] > v: v = SUM[s]  # 不要用 max 和 min，那样会有额外的函数调用开销
                    if v < f[j]: f[j] = v
                    s = (s - 1) & j
        return f[-1]

Solution = SolutionV1



# 解法 3 · 深度优先搜索
# 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
# 时间 O(k^n)，空间 O(k + n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2305.%20Fair%20Distribution%20of%20Cookies
class SolutionV3:
  def distributeCookies(self, cookies: list[int], k: int) -> int:
    ans = math.inf

    def dfs(s: int, children: list[int]) -> None:
      nonlocal ans
      if s == len(cookies):
        ans = min(ans, max(children))
        return

      for i in range(k):
        children[i] += cookies[s]
        dfs(s + 1, children)
        children[i] -= cookies[s]

    dfs(0, [0] * k)
    return ans
