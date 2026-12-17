# LeetCode 2375 · 根据模式串构造最小数字 / Construct Smallest Number From DI String · Medium
# 配套笔记  ../LT_2375_回溯_根据模式串构造最小数字.md
# 手算样例 1（参数列表 → 参考结果）  ["IIIDIDDD"] → "123549876"
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1165
# https://leetcode.cn/problems/construct-smallest-number-from-di-string/
# DFS、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2375.Construct%20Smallest%20Number%20From%20DI%20String/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2375.%20Construct%20Smallest%20Number%20From%20DI%20String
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

# 解法 1 · DFS
# 要用 $1..9$ 各至多一次排出满足 $I/D$ 的最短数字串，且字典序最小。 $pattern$ 长至多 $8$，全排列不超过 $9!$，按从小到大搜索即可。 DFS 按位尝试未用数字：已有前缀时用上一个模式约束升降。先试小数字，第一次填满的串即最小解，随即停止。
# 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 表示字符串 pattern 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2375.Construct%20Smallest%20Number%20From%20DI%20String/README.md
class SolutionV1:
    def smallestNumber(self, pattern: str) -> str:
        def dfs(u):
            nonlocal ans
            if ans:
                return
            if u == len(pattern) + 1:
                ans = ''.join(t)
                return
            for i in range(1, 10):
                if not vis[i]:
                    if u and pattern[u - 1] == 'I' and int(t[-1]) >= i:
                        continue
                    if u and pattern[u - 1] == 'D' and int(t[-1]) <= i:
                        continue
                    # 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i] = True
                    t.append(str(i))
                    dfs(u + 1)
                    vis[i] = False
                    # 2. 样例 1 中的一步  t=["1","2","3","4"] → t=["1","2","3"]。
                    t.pop()

        vis = [False] * 10
        t = []
        ans = None
        dfs(0)
        return ans

# 解法 2 · 栈
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2375.%20Construct%20Smallest%20Number%20From%20DI%20String
class SolutionV2:
  def smallestNumber(self, pattern: str) -> str:
    ans = []
    stack = ['1']

    for c in pattern:
      maxSorFar = stack[-1]
      if c == 'I':
        while stack:
          # maxSorFar 是滚动维护的历史最大值。新候选 stack[-1] 不能改进时保留原值。
          maxSorFar = max(maxSorFar, stack[-1])
          ans.append(stack.pop())
      stack.append(chr(ord(maxSorFar) + 1))

    while stack:
      ans.append(stack.pop())

    return ''.join(ans)

Solution = SolutionV1



# 解法 3 · constructive algorithms
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-smallest-number-from-di-string.cpp
# Time:  O(n)
# Space: O(1)

# constructive algorithms
class SolutionV3(object):
    def smallestNumber(self, pattern):
        """
        :type pattern: str
        :rtype: str
        """
        result = []
        for i in range(len(pattern)+1):
            if not (i == len(pattern) or pattern[i] == 'I'):
                continue
            for x in reversed(range(len(result)+1, (i+1)+1)):
                result.append(x)
        return "".join(map(str, result))
