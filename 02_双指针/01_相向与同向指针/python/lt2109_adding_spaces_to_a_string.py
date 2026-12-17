# LeetCode 2109 · 向字符串添加空格 / Adding Spaces to a String · Medium
# 配套笔记  ../LT_2109_双指针_向字符串添加空格.md
# 手算样例 1（参数列表 → 参考结果）  ["LeetcodeHelpsMeLearn",[8,13,15]] → "Leetcode Helps Me Learn"
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #895
# https://leetcode.cn/problems/adding-spaces-to-a-string/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2109.Adding%20Spaces%20to%20a%20String/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2109.%20Adding%20Spaces%20to%20a%20String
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

# 解法 1 · 双指针
# 要在给定下标处插入空格且保持原相对顺序。若每次对字符串做插入，后面字符反复移动，总代价可达二次。 $spaces$ 已递增，与 $s$ 的下标同步扫描即可在线性时间内决定每个位置是否先写空格。 用指针 $j$ 指向下一个空格位置，遍历 $s$ 时若当前下标等于 $spaces[j]$ 则先追加空格，再追加字符，最后拼接。 我们可以用双指针 $i$ 和 $j$ 分别指向字符串 $s$ 和数组 $spaces$ 的头部，然后从头到尾遍历字符串 $s$，当 $i$ 等于 $spaces[j]$ 时，我们往结果字符串中添加一个空格，然后 $j$ 自增 $1$。接下来，我们将 $s[i]$ 添加到结果字符串中，然后 $i$ 自增 $1$。继续这个过程，直到遍历完字符串 $s$。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是字符串 s 和数组 spaces 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2109.Adding%20Spaces%20to%20a%20String/README.md
class SolutionV1:
    def addSpaces(self, s: str, spaces: list[int]) -> str:
        ans = []
        j = 0
        for i, c in enumerate(s):
            if j < len(spaces) and i == spaces[j]:
                ans.append(' ')
                j += 1
            # 样例 1 中的一步  c="L", ans=[] → ans=["L"]。
            ans.append(c)
        return ''.join(ans)

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2109.%20Adding%20Spaces%20to%20a%20String
class SolutionV2:
  def addSpaces(self, s: str, spaces: list[int]) -> str:
    ans = []
    j = 0  # spaces' index

    for i, c in enumerate(s):
      if j < len(spaces) and i == spaces[j]:
        ans.append(' ')
        j += 1
      ans.append(c)

    return ''.join(ans)

Solution = SolutionV1
