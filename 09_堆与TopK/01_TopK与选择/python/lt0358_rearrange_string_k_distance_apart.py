# LeetCode 358 · K 距离间隔重排字符串 / Rearrange String k Distance Apart · Hard
# 配套笔记  ../LT_0358_堆与TopK_K_距离间隔重排字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["aabbcc",3] → "abcabc"
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1356
# https://leetcode.cn/problems/rearrange-string-k-distance-apart/
# 贪心 + 哈希表 + 优先队列（大根堆）、贪心、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0358.Rearrange%20String%20k%20Distance%20Apart/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-string-k-distance-apart.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/358.%20Rearrange%20String%20k%20Distance%20Apart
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

# 解法 1 · 贪心 + 哈希表 + 优先队列（大根堆）
# 重排使相同字母间距至少为 $k$。若间隔不够则无解。应优先消耗频次高的字母，并用冷却队列保证间距。 大根堆按剩余次数取字母，写入后再放入长度为 $k$ 的冷却队列；队满则把仍有剩余的字母压回堆。若堆空而字符串未写完，说明冷却无法排开，返回空串。
# 时间复杂度 O(n log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0358.Rearrange%20String%20k%20Distance%20Apart/README.md
class SolutionV1:
    def rearrangeString(self, s: str, k: int) -> str:
        cnt = Counter(s)
        # 样例 1 中的一步  cnt={"a":2,"b":2,"c":2} → pq=[(-2,"a"),(-2,"b"),(-2,"c")]。
        pq = [(-v, c) for c, v in cnt.items()]
        heapify(pq)
        q = deque()
        ans = []
        while pq:
            v, c = heappop(pq)
            ans.append(c)
            q.append((v + 1, c))
            if len(q) >= k:
                e = q.popleft()
                if e[0]:
                    heappush(pq, e)
        return "" if len(ans) < len(s) else "".join(ans)

# 解法 2 · 贪心
# Instead of simulating character placement one by one, we can think of the problem in terms of segments. If the maximum frequency of any character is `maxFreq`, we need at least `maxFreq` segments. Characters with the highest frequency must appear in every segment, while those with lower frequencies can be distributed across fewer segments. The idea is to first place all high-frequency characters (those appearing `maxFreq` o…
# 时间: O(N) 空间: O(K)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-string-k-distance-apart.md
class SolutionV2:
    def rearrangeString(self, s: str, k: int) -> str:
        freqs = Counter(s)
        max_freq = max(freqs.values()) if freqs else 0

        # Store all the characters with the highest and second highest frequency
        most_chars = set()
        second_chars = set()

        for char, freq in freqs.items():
            if freq == max_freq:
                most_chars.add(char)
            elif freq == max_freq - 1:
                second_chars.add(char)

        # Create max_freq number of different strings
        segments = [[] for _ in range(max_freq)]

        # Insert one instance of characters with frequency max_freq & max_freq - 1 in each segment
        for i in range(max_freq):
            for c in most_chars:
                segments[i].append(c)

            # Skip the last segment as the frequency is only max_freq - 1
            if i < max_freq - 1:
                for c in second_chars:
                    segments[i].append(c)

        segment_id = 0

        # Iterate over the remaining characters and distribute instances over segments
        for char, freq in freqs.items():
            # Skip characters with max_freq or max_freq - 1 frequency
            if char in most_chars or char in second_chars:
                continue

            # Distribute the instances over segments in round-robin manner
            for _ in range(freq):
                segments[segment_id].append(char)
                segment_id = (segment_id + 1) % (max_freq - 1)

        # Each segment except the last should have exactly k elements
        for i in range(max_freq - 1):
            if len(segments[i]) < k:
                return ""

        # Join all segments and return
        return ''.join(''.join(segment) for segment in segments)

# 解法 3 · 哈希计数
# 时间 O(26n) = O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/358.%20Rearrange%20String%20k%20Distance%20Apart
class SolutionV3:
  def rearrangeString(self, s: str, k: int) -> str:
    n = len(s)
    ans = []
    count = collections.Counter(s)
    # valid[i] := the leftmost index i can appear
    valid = collections.Counter()

    def getBestLetter(index: int) -> str:
      """Returns the valid letter that has the most count."""
      maxCount = -1
      bestLetter = '*'

      for c in string.ascii_lowercase:
        if count[c] > 0 and count[c] > maxCount and index >= valid[c]:
          bestLetter = c
          maxCount = count[c]

      return bestLetter

    for i in range(n):
      c = getBestLetter(i)
      if c == '*':
        return ''
      ans.append(c)
      # count 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
      count[c] -= 1
      valid[c] = i + k

    return ''.join(ans)

Solution = SolutionV1
