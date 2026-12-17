# LeetCode 748 · 最短补全词 / Shortest Completing Word · Easy
# 配套笔记  ../LT_0748_字符串专项_最短补全词.md
# 手算样例 1（参数列表 → 参考结果）  ["1s3 PSt",["step","steps","stripe","stepple"]] → "steps"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1976
# https://leetcode.cn/problems/shortest-completing-word/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0748.Shortest%20Completing%20Word/README.md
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

# 解法 1 · 计数
# 单词需覆盖车牌中的字母（忽略大小写与非字母），并在满足条件者中取最短、先出现的。词数 $1000$、词长短，计数比较即可。 先统计车牌字母频次，再扫单词：更长或同样长的跳过（以保留更早的最短词），再用计数判断是否覆盖。 字母表大小为 $26$，单次判断线性于词长。
# 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是数组 words 的长度，而 \Sigma 是字符集，这里字符集为所有小写字母，因此 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0748.Shortest%20Completing%20Word/README.md
class SolutionV1:
    def shortestCompletingWord(self, licensePlate: str, words: list[str]) -> str:
        cnt = Counter(c.lower() for c in licensePlate if c.isalpha())
        ans = None
        for w in words:
            if ans and len(w) >= len(ans):
                continue
            # 样例 1 中的一步  w="step" → t={"s":1,"t":1,"e":1,"p":1}。
            t = Counter(w)
            if all(v <= t[c] for c, v in cnt.items()):
                ans = w
        return ans

Solution = SolutionV1



# 解法 2 · 哈希计数
# 时间 O(\Sigma ／words[i]／)，空间 O(26)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/748.%20Shortest%20Completing%20Word
class SolutionV2:
  def shortestCompletingWord(self, licensePlate: str, words: list[str]) -> str:
    def isMatch(word: str) -> bool:
      wordCount = collections.Counter(word)
      return False if any(
          wordCount[i] < count[i] for i in string.ascii_letters) else True

    ans = '*' * 16
    count = collections.defaultdict(int)

    for c in licensePlate:
      if c.isalpha():
        # count 以 c.lower() 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[c.lower()] += 1

    for word in words:
      if len(word) < len(ans) and isMatch(word):
        ans = word

    return ans
