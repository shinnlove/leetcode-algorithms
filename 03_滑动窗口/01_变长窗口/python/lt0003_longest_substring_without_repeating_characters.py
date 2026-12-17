# LeetCode 3 · 无重复字符的最长子串 / Longest Substring Without Repeating Characters · Medium
# 配套笔记  ../LT_0003_滑动窗口_无重复字符的最长子串.md
# 手算样例 1（参数列表 → 参考结果）  ["abcabcbb"] → 3
# 自测  用 abba 自测。读到第二个 b 时必须越过旧的 b，最后的 a 不能让窗口左端退回起点。
# 03_滑动窗口 / 01_变长窗口 · 全局 #10
# https://leetcode.cn/problems/longest-substring-without-repeating-characters/
# 双指针维护窗口内字符频率、滑动窗口逐个移除重复字符、枚举起点，用集合检查扩展
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3.%20Longest%20Substring%20Without%20Repeating%20Characters
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0003.Longest%20Substring%20Without%20Repeating%20Characters/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-without-duplicates.md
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

# 解法 1 · 双指针维护窗口内字符频率
# 时间 O(n)，空间 O(128) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3.%20Longest%20Substring%20Without%20Repeating%20Characters
class SolutionV1:
  def lengthOfLongestSubstring(self, s: str) -> int:
    ans = 0
    # 1. 计数表只记录当前窗口里的字符，字符移出时也要减一。
    count = collections.Counter()

    l = 0
    for r, c in enumerate(s):
      count[c] += 1
      # 2. 原窗口中字符互不重复，刚加入的右端是唯一可能重复的字符。
      while count[c] > 1:
        count[s[l]] -= 1
        l += 1
      # 3. 收缩已完成。左右端点都在窗口内，所以长度要加一。
      ans = max(ans, r - l + 1)

    return ans

# 解法 2 · 滑动窗口逐个移除重复字符
# 若枚举所有子串再判断是否含有重复字符，时间复杂度至少为 $O(n^2)$。 $n ≤ 10^5$，无法通过。 子串之间大量重叠：一旦区间 $[l, r]$ 已经不含重复字符，右端再纳入字符 $c$ 时，只需处理 $c$ 是否在窗口内再次出现，而不必重新扫描整段。若出现重复，合法解不可能再包含左侧多出来的那个 $c$，应当右移 $l$。用计数表维护 $cnt[c]$，大于 $1$ 时收缩左端，直到 $c$ 只出现一次；此时当前窗口就是以 $r$ 结尾的最长无重复子串。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串的长度，而 \Sigma 表示字符集，这里 \Sigma 的大小为 128。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0003.Longest%20Substring%20Without%20Repeating%20Characters/README.md
class SolutionV2:
    def lengthOfLongestSubstring(self, s: str) -> int:
        cnt = Counter()
        ans = l = 0
        for r, c in enumerate(s):
            # 1. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[c] += 1
            while cnt[c] > 1:
                # 2. cnt 以 s[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[s[l]] -= 1
                l += 1
            # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans = max(ans, r - l + 1)
        return ans

# 解法 3 · 枚举起点，用集合检查扩展
# The brute-force idea is to try starting a substring at every index and keep extending it until we see a repeated character. For each starting point, we use a set to track the characters we’ve seen so far. As soon as a duplicate appears, that substring can’t grow anymore, so we stop and record its length. By doing this for every index, we are guaranteed to find the longest valid substring, though the approach is slow.
# 时间: O(n * m) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-without-duplicates.md
class SolutionV3:
    def lengthOfLongestSubstring(self, s: str) -> int:
        res = 0
        for i in range(len(s)):
            charSet = set()
            for j in range(i, len(s)):
                if s[j] in charSet:
                    break
                charSet.add(s[j])
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, len(charSet))
        return res

Solution = SolutionV1
