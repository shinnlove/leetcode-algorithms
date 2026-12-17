# LeetCode 809 · 情感丰富的文字 / Expressive Words · Medium
# 配套笔记  ../LT_0809_双指针_情感丰富的文字.md
# 手算样例 1（参数列表 → 参考结果）  ["heeellooo",["hello","hi","helo"]] → 1
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1923
# https://leetcode.cn/problems/expressive-words/
# 遍历计数 + 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0809.Expressive%20Words/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/809.%20Expressive%20Words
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

# 解法 1 · 遍历计数 + 双指针
# 伸展要求查询串的连续段只能拉长、且拉长后该段长度至少为 $3$，不能改字母或缩短。 $s$ 与单词都很短，对每个单词做一次双指针对齐即可。 同步扫描两串的连续段，字母必须相同；若原段更长，或目标段短于 $3$ 却与原段长度不等，则不能伸展。两串同时扫完才算匹配。
# 时间复杂度 O(nm + Σ_{i=0}^{m-1} w_i)。其中 n 和 m 分别为字符串 s 和数组 words 的长度，而 w_i 为数组 words 中第 i 个单词的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0809.Expressive%20Words/README.md
class SolutionV1:
    def expressiveWords(self, s: str, words: list[str]) -> int:
        def check(s, t):
            m, n = len(s), len(t)
            # 边界自测  令 n 恰好等于 m，不会进入这一分支。若改变比较符号，最小反例是什么？
            if n > m:
                return False
            i = j = 0
            while i < m and j < n:
                if s[i] != t[j]:
                    return False
                k = i
                while k < m and s[k] == s[i]:
                    k += 1
                c1 = k - i
                i, k = k, j
                while k < n and t[k] == t[j]:
                    k += 1
                c2 = k - j
                j = k
                if c1 < c2 or (c1 < 3 and c1 != c2):
                    return False
            return i == m and j == n

        return sum(check(s, t) for t in words)

# 解法 2 · 逐项维护状态
# 时间 O(／words／max(／words[i]／)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/809.%20Expressive%20Words
class SolutionV2:
  def expressiveWords(self, s: str, words: list[str]) -> int:
    def isStretchy(word: str) -> bool:
      n = len(s)
      m = len(word)

      j = 0
      for i in range(n):
        if j < m and s[i] == word[j]:
          j += 1
        elif i > 1 and s[i] == s[i - 1] == s[i - 2]:
          continue
        elif 0 < i < n - 1 and s[i - 1] == s[i] == s[i + 1]:
          continue
        else:
          return False

      return j == m

    return sum(isStretchy(word) for word in words)

Solution = SolutionV1



# 解法 3 · 哈希集合
# 出题人真会玩啊，这个题首先把源字符串做分割，把列表中的每个词也做分割，判断源字符串的分割能否被列表中单词的分割一一对应上。其实重点就是如何按照重复情况进行字符串分割。 另外，判断能否被表达的方式是，分割出来的元素个数是一致的，如果S的分割的字符长度小于3需要完全相等，否则需要大于word的长度。
# L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/809.%20Expressive%20Words%20%E6%83%85%E6%84%9F%E4%B8%B0%E5%AF%8C%E7%9A%84%E6%96%87%E5%AD%97.md
class SolutionV3(object):
    def expressiveWords(self, S, words):
        """
        :type S: str
        :type words: List[str]
        :rtype: int
        """
        ans = 0
        set_S = set(S)
        S_list = []
        pre_s, pre_index = S[0], 0
        for i, s in enumerate(S):
            if pre_s != s:
                S_list.append(S[pre_index:i])
                pre_s, pre_index = s, i
            if i == len(S) - 1:
                S_list.append(S[pre_index:])
        for word in words:
            if set(word) != set_S:
                continue
            word_list = []
            pre_w, pre_index = word[0], 0
            for i, w in enumerate(word):
                if pre_w != w:
                    word_list.append(word[pre_index:i])
                    pre_w, pre_index = w, i
                if i == len(word) - 1:
                    word_list.append(word[pre_index:])
            if len(S_list) == len(word_list):
                if all(S_list[i] == word_list[i] if len(S_list[i]) < 3 else len(S_list[i]) >= len(word_list[i]) for i in range(len(S_list))):
                    # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
        return ans
