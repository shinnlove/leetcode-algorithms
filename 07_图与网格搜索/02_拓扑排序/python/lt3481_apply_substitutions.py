# LeetCode 3481 · 应用替换 / Apply Substitutions · Medium
# 配套笔记  ../LT_3481_图与网格搜索_应用替换.md
# 手算样例 1（参数列表 → 参考结果）  [[["A","abc"],["B","def"]],"%A%_%B%"] → "abc_def"
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #1309
# https://leetcode.cn/problems/apply-substitutions/
# 哈希表 + 递归、逐项迭代、memoization
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3481.Apply%20Substitutions/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3481.%20Apply%20Substitutions
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/apply-substitutions.cpp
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

# 解法 1 · 哈希表 + 递归
# 以 dfs(s: str) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 占位符 $\%key\%$ 要换成映射值，而值里还可以再套占位符。替换键无环且至多 $10$ 个，递归展开即可。 若只做一层替换，嵌套占位符会留下百分号。先建哈希表，再对当前串找一对 $\%$。 $dfs$ 取出中间的键，先完全展开 $d[key]$，再拼回左右两侧并继续处理右段。题面保证每个占位符都有定义。
# 时间复杂度 O(m + n × L)，空间复杂度 O(m + n × L)。其中 m 为替换映射的长度，而 n 和 L 分别为文本字符串的长度和占位符的平均长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3481.Apply%20Substitutions/README.md
class SolutionV1:
    def applySubstitutions(self, replacements: list[list[str]], text: str) -> str:
        def dfs(s: str) -> str:
            i = s.find("%")
            if i == -1:
                return s
            j = s.find("%", i + 1)
            if j == -1:
                return s
            key = s[i + 1 : j]
            replacement = dfs(d[key])
            return s[:i] + replacement + dfs(s[j + 1 :])

        # 样例 1 中的一步  replacements=[["A","abc"],["B","def"]] → d={"A":"abc","B":"def"}。
        d = {s: t for s, t in replacements}
        return dfs(text)

# 解法 2 · 逐项维护状态
# 时间 O(／text／^2)，空间 O(／replacements／ + ／text／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3481.%20Apply%20Substitutions
class SolutionV2:
  def applySubstitutions(self, replacements: list[list[str]], text: str) -> str:
    replaceMap = {key: value for key, value in replacements}

    def evaluate(text: str) -> str:
      """
      Evaluates the text and replaces the placeholders with the values
      from the replace_map recursively.
      """
      res = []
      i = 0
      while i < len(text):
        if text[i] == '%':
          j = i + 1 + text[i + 1:].find('%')
          key = text[i + 1:j]
          value = replaceMap[key]
          res.append(evaluate(value))
          i = j + 1
        else:
          res.append(text[i])
          i += 1
      return ''.join(res)

    return evaluate(text)

# 解法 3 · memoization
# 时间 O(r * 2^r)，空间 O(r * 2^r)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/apply-substitutions.cpp
import collections
class SolutionV3(object):
    def applySubstitutions(self, replacements, text):
        """
        :type replacements: List[List[str]]
        :type text: str
        :rtype: str
        """
        lookup = {k:v for k, v in replacements}
        memo = {}
        def replace(s):
            if s not in memo:
                result = []
                i = 0
                while i < len(s):
                    if s[i] != '%':
                        result.append(s[i])
                        i += 1
                        continue
                    j = next(j for j in range(i+1, len(s)) if s[j] == '%')
                    result.append(replace(lookup[s[i+1:j]]))
                    i = j+1
                memo[s] = "".join(result)
            return memo[s]

        return replace(text)

Solution = SolutionV1
