# LeetCode 2014 · 重复 K 次的最长子序列 / Longest Subsequence Repeated k Times · Hard
# 配套笔记  ../LT_2014_回溯_重复_K_次的最长子序列.md
# 手算样例 1（参数列表 → 参考结果）  ["letsleetcode",2] → "let"
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1032
# https://leetcode.cn/problems/longest-subsequence-repeated-k-times/
# BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2014.Longest%20Subsequence%20Repeated%20k%20Times/README.md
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

# 解法 1 · BFS
# 仅保留出现次数至少k的字符。按长度BFS扩展候选，对每个候选扫描原串判断能否重复k次作为子序列；升序扩展使同层最后成功者字典序最大。 我们可以先统计字符串中每个字符出现的次数，然后将出现次数大于等于 $k$ 的字符按从小到大的顺序存入一个列表 $cs$ 中。接下来，我们可以使用 BFS 来枚举所有可能的子序列。 我们定义一个队列 $q$，初始时将空字符串放入队列中。然后，我们从队列中取出一个字符串 $cur$，并尝试将每个字符 $c \in cs$ 添加到 $cur$ 的末尾，形成一个新的字符串 $nxt$。如果 $nxt$ 是一个重复 $k$ 次的子序列，我们就将其加入到答案中，并将 $nxt$ 放入队列中继续处理。 我们需要一个辅助函数 $check(t, k)$ 来判断字符串 $t$ 是否是字符串 $s$ 的一个重复 $k$ 次的子序列。
# 设候选字符数a、最长答案L=floor(n/k)<8、实际尝试候选数C，时间O(n·C)，粗略C≤sum(a^i,i=1..L+1)；队列空间O(L·a^L)，另存原串字符数组O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2014.Longest%20Subsequence%20Repeated%20k%20Times/README.md
class SolutionV1:
    def longestSubsequenceRepeatedK(self, s: str, k: int) -> str:
        def check(t: str, k: int) -> bool:
            i = 0
            for c in s:
                if c == t[i]:
                    i += 1
                    if i == len(t):
                        k -= 1
                        if k == 0:
                            return True
                        i = 0
            return False

        cnt = Counter(s)
        # 样例 1 中的一步  k=2 → cs=["e","l","t"]。
        cs = [c for c in ascii_lowercase if cnt[c] >= k]
        q = deque([""])
        ans = ""
        while q:
            cur = q.popleft()
            for c in cs:
                nxt = cur + c
                if check(nxt, k):
                    ans = nxt
                    q.append(nxt)
        return ans

Solution = SolutionV1



# 解法 2 · 哈希计数、回溯
# 时间 O(n * (n/k)!)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-subsequence-repeated-k-times.cpp
# Time:  O(n * (n/k)!)
# Space: O(n)

import collections


class SolutionV2(object):
    def longestSubsequenceRepeatedK(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: str
        """
        def check(s, k, curr):
            if not curr:
                return True
            i = 0
            for c in s:
                if c != curr[i]:
                    continue
                i += 1
                if i != len(curr):
                    continue
                i = 0
                k -= 1
                if not k:
                    return True
            return False

        def backtracking(s, k, curr, cnts, result):
            if not check(s, k, curr):
                return
            if len(curr) > len(result):
                result[:] = curr
            for c in reversed(string.ascii_lowercase):
                if cnts[c] < k:
                    continue
                cnts[c] -= k
                curr.append(c)
                backtracking(s, k, curr, cnts, result)
                # 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                curr.pop()
                cnts[c] += k
                    
        cnts = collections.Counter(s)
        new_s = []
        for c in s:
            if cnts[c] < k:
                continue
            new_s.append(c)
        result =[]
        backtracking(new_s, k, [], cnts, result)
        return "".join(result)



# 解法 3 · 广度优先搜索
# 时间 O(n · P(7, k))，空间 O(P(7, k))
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2014.%20Longest%20Subsequence%20Repeated%20k%20Times
class SolutionV3:
  def longestSubsequenceRepeatedK(self, s: str, k: int) -> str:
    ans = ''
    count = [0] * 26
    possibleChars = []
    # Stores subsequences, where the length grows by 1 each time.
    q = collections.deque([''])

    for c in s:
      count[ord(c) - ord('a')] += 1

    for c in string.ascii_lowercase:
      if count[ord(c) - ord('a')] >= k:
        possibleChars.append(c)

    def isSubsequence(subseq: str, s: str, k: int) -> bool:
      i = 0  # subseq's index
      for c in s:
        if c == subseq[i]:
          i += 1
          if i == len(subseq):
            k -= 1
            if k == 0:
              return True
            i = 0
      return False

    while q:
      currSubseq = q.popleft()
      if len(currSubseq) * k > len(s):
        return ans
      for c in possibleChars:
        newSubseq = currSubseq + c
        if isSubsequence(newSubseq, s, k):
          q.append(newSubseq)
          ans = newSubseq

    return ans
