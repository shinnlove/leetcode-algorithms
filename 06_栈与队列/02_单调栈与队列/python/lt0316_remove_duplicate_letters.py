# LeetCode 316 · 去除重复字母 / Remove Duplicate Letters · Medium
# 配套笔记  ../LT_0316_栈与队列_去除重复字母.md
# 每个字符一次，只有后面还会出现时才能弹出。
# 手算样例 1（参数列表 → 参考结果）  ["bcabc"] → "abc"
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #246
# https://leetcode.cn/problems/remove-duplicate-letters/
# 栈、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0316.Remove%20Duplicate%20Letters/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/316.%20Remove%20Duplicate%20Letters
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

# 解法 1 · 栈
# 求最小字典序的去重子序列，且须用尽每种出现过的字符各一次。若在全部子序列中选最小者，状态过多。 记录每字符最后出现位置。从左扫描，已在栈中则跳过；否则在栈顶更大且后面还会出现时弹出，再压入当前字符。单调栈保证局部最小，最后出现位置保证弹出仍可补回。 我们用一个数组 `last` 记录每个字符最后一次出现的位置，用栈来保存结果字符串，用一个数组 `vis` 或者一个整型变量 `mask` 记录当前字符是否在栈中。 遍历字符串 $s$，对于每个字符 $c$，如果 $c$ 不在栈中，我们就需要判断栈顶元素是否大于 $c$，如果大于 $c$，且栈顶元素在后面还会出现，我们就将栈顶元素弹出，将 $c$ 压入栈中。 最后将栈中元素拼接成字符串作为结果返回。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0316.Remove%20Duplicate%20Letters/README.md
class SolutionV1:
    def removeDuplicateLetters(self, s: str) -> str:
        # 样例 1 中的一步  s="bcabc" → last={"b":3,"c":4,"a":2}。
        last = {c: i for i, c in enumerate(s)}
        stk = []
        vis = set()
        for i, c in enumerate(s):
            if c in vis:
                continue
            while stk and stk[-1] > c and last[stk[-1]] > i:
                vis.remove(stk.pop())
            stk.append(c)
            vis.add(c)
        return ''.join(stk)

# 解法 2 · 哈希计数
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/316.%20Remove%20Duplicate%20Letters
class SolutionV2:
  def removeDuplicateLetters(self, s: str) -> str:
    ans = []
    count = collections.Counter(s)
    used = [False] * 26

    for c in s:
      count[c] -= 1
      if used[ord(c) - ord('a')]:
        continue
      while ans and ans[-1] > c and count[ans[-1]] > 0:
        used[ord(ans[-1]) - ord('a')] = False
        ans.pop()
      ans.append(c)
      used[ord(ans[-1]) - ord('a')] = True

    return ''.join(ans)

Solution = SolutionV1



# 解法 3 · 哈希计数、哈希集合、栈
# 时间 O(n)，空间 O(k), k is size of the alphabet
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/remove-duplicate-letters.cpp
# Time:  O(n)
# Space: O(k), k is size of the alphabet

from collections import Counter


class SolutionV3(object):
    def removeDuplicateLetters(self, s):
        """
        :type s: str
        :rtype: str
        """
        remaining = Counter(s)

        in_stack, stk = set(), []
        for c in s:
            if c not in in_stack:
                while stk and stk[-1] > c and remaining[stk[-1]]:
                    in_stack.remove(stk.pop())
                stk += c
                in_stack.add(c)
            remaining[c] -= 1
        return "".join(stk)
