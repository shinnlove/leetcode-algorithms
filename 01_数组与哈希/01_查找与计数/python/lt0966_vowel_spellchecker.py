# LeetCode 966 · 元音拼写检查器 / Vowel Spellchecker · Medium
# 配套笔记  ../LT_0966_数组与哈希_元音拼写检查器.md
# 手算样例 2（参数列表 → 参考结果）  [["yellow"],["YellOw"]] → ["yellow"]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #924
# https://leetcode.cn/problems/vowel-spellchecker/
# 哈希表、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0966.Vowel%20Spellchecker/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/966.%20Vowel%20Spellchecker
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

# 解法 1 · 哈希表
# 查询按“完全匹配、忽略大小写、元音视为相同”三级规则映射到词表，同级取词表中最先出现者。预处理三张表：原词集合、小写首次出现、元音替换为 `*` 后的首次出现。查询依次查三张表。 我们遍历 $wordlist$，将单词按照大小写不敏感、元音不敏感的规则分别存入哈希表 $low$ 和 $pat$ 中，其中 $low$ 的键为单词的小写形式， $pat$ 的键为将单词的元音字母替换为 `*` 后的字符串，值为单词本身。用哈希表 $s$ 存储 $wordlist$ 中的单词。 遍历 $queries$，对于每个单词 $q$，如果 $q$ 在 $s$ 中，说明 $q$ 在 $wordlist$ 中，直接将 $q$ 加入答案数组 $ans$ 中。 否则，如果 $q$ 的小写形式在 $low$ 中，说明 $q$ 在 $wordlist$ 中，且大小写不敏感，将 $low[q.lower()]$ 加入答案数组 $ans$ 中。
# 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别为 wordlist 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0966.Vowel%20Spellchecker/README.md
class SolutionV1:
    def spellchecker(self, wordlist: list[str], queries: list[str]) -> list[str]:
        def f(w):
            t = []
            for c in w:
                t.append("*" if c in "aeiou" else c)
            return "".join(t)

        s = set(wordlist)
        low, pat = {}, {}
        for w in wordlist:
            t = w.lower()
            # 样例 1 中的一步  t="kite", w="KiTe", low={} → low={"kite":"KiTe"}。
            low.setdefault(t, w)
            pat.setdefault(f(t), w)

        ans = []
        for q in queries:
            if q in s:
                ans.append(q)
                continue
            q = q.lower()
            if q in low:
                ans.append(low[q])
                continue
            q = f(q)
            if q in pat:
                ans.append(pat[q])
                continue
            ans.append("")
        return ans

# 解法 2 · 逐项维护状态
# 预处理精确、小写、元音折叠三种键。令 L 为全部输入单词与查询字符数，哈希版期望 O(L) 时间，字典占词表字符总长的线性空间。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/966.%20Vowel%20Spellchecker
class SolutionV2:
  def spellchecker(self, wordlist: list[str], queries: list[str]) -> list[str]:
    def lowerKey(word: str) -> str:
      return '$' + ''.join([c.lower() for c in word])

    def vowelKey(word: str) -> str:
      return ''.join(['*' if c.lower() in 'aeiou' else c.lower() for c in word])

    ans = []
    dict = {}

    for word in wordlist:
      dict.setdefault(word, word)
      dict.setdefault(lowerKey(word), word)
      dict.setdefault(vowelKey(word), word)

    for query in queries:
      if query in dict:
        ans.append(dict[query])
      elif lowerKey(query) in dict:
        ans.append(dict[lowerKey(query)])
      elif vowelKey(query) in dict:
        ans.append(dict[vowelKey(query)])
      else:
        ans.append('')

    return ans

Solution = SolutionV1



# 解法 3 · 字典
# 这个题还是挺烦的，并不是一个考察搜索的题目，可以直接使用字典去解决。 首先，判断有没有相同的单词，这个很好办，直接使用set; 其次，要判断改变某些大小写，这里注意的是可以把要查询的字符串中的任意字符转换成大小写，如果抽象一点的话就是，忽略字符串所有字符的大小写之后匹配即可。因为要返回第一个出现的，所以，我们把要字典字符串反过来构成字典，这样就保存了忽略大小写之后的字符串第一个出现的位置。 最后，要把元音字符进行忽略，可以任意转换。这个思路很邪，直接把元音字符转成同样的字符，这样只要把元音统一替换之后的结果相等即可。同样反向构成字典。 python代码如下：
# 预处理精确、小写、元音折叠三种键。令 L 为全部输入单词与查询字符数，哈希版期望 O(L) 时间，字典占词表字符总长的线性空间。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/900-999/966.%20Vowel%20Spellchecker%20%E5%85%83%E9%9F%B3%E6%8B%BC%E5%86%99%E6%A3%80%E6%9F%A5%E5%99%A8.md
class SolutionV3(object):
    def spellchecker(self, wordlist, queries):
        """
        :type wordlist: List[str]
        :type queries: List[str]
        :rtype: List[str]
        """
        wordset = set(wordlist)
        capdict = {word.lower() : word for word in wordlist[::-1]}
        vodict = {re.sub(r'[aeiou]', '#', word.lower()) : word for word in wordlist[::-1]}
        res = []
        for q in queries:
            if q in wordset:
                res.append(q)
            elif q.lower() in capdict:
                res.append(capdict[q.lower()])
            elif re.sub(r'[aeiou]', '#', q.lower()) in vodict:
                res.append(vodict[re.sub(r'[aeiou]', '#', q.lower())])
            else:
                res.append("")
        return res
