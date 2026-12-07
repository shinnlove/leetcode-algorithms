# LeetCode 925 · 长按键入 / Long Pressed Name · Easy
# 02_双指针 / 01_相向与同向指针 · 全局 #986
# https://leetcode.cn/problems/long-pressed-name/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0925.Long%20Pressed%20Name/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/925.%20Long%20Pressed%20Name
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
# 判断 $typed$ 是否由 $name$ 经长按得到，即每一段连续相同字符只能变长、不能变短或换字母。长度至多 $1000$，按段比较即可。 双指针同时扫两串：当前字符必须相同，再各自数完这一段；若 $name$ 该段更长则失败。两串都恰好走完才合法。 我们利用两个指针 $i$ 和 $j$ 分别指向字符串 $typed$ 和 $name$ 的第一个字符，然后开始遍历，如果 $typed[j] \neq name[i]$，说明两个字符串不匹配，直接返回 $False$。否则，我们找到连续相同的字符的下一个位置，分别记为 $x$ 和 $y$，如果 $x - i > y - j$，说明 $typed$ 中的字符个数小于 $name$ 中的字符个数，直接返回 $False$。否则，我们将 $i$ 和 $j$ 更新为 $x$ 和 $y$，继续遍历，直到 $i$ 和 $j$ 分别遍历完 $name$ 和 $typed$，返回 $True$。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 name 和 typed 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0925.Long%20Pressed%20Name/README.md
class SolutionV1:
    def isLongPressedName(self, name: str, typed: str) -> bool:
        m, n = len(name), len(typed)
        i = j = 0
        while i < m and j < n:
            if name[i] != typed[j]:
                return False
            x = i + 1
            while x < m and name[x] == name[i]:
                x += 1
            y = j + 1
            while y < n and typed[y] == typed[j]:
                y += 1
            if x - i > y - j:
                return False
            i, j = x, y
        return i == m and j == n

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return i == len(name)` 给出了这一版最终取值的位置。
# 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/925.%20Long%20Pressed%20Name
class SolutionV2:
  def isLongPressedName(self, name: str, typed: str) -> bool:
    i = 0

    for j, t in enumerate(typed):
      if i < len(name) and name[i] == t:
        i += 1
      elif j == 0 or t != typed[j - 1]:
        return False

    return i == len(name)

Solution = SolutionV1
