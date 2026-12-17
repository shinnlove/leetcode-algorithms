# LeetCode 159 · 至多包含两个不同字符的最长子串 / Longest Substring with At Most Two Distinct Characters · Medium
# 配套笔记  ../LT_0159_滑动窗口_至多包含两个不同字符的最长子串.md
# 把水果改成字符，仍是至多两种。
# 手算样例 1（参数列表 → 参考结果）  ["eceba"] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #450
# https://leetcode.cn/problems/longest-substring-with-at-most-two-distinct-characters/
# 哈希表 + 滑动窗口、枚举所有候选、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0159.Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-two-distinct-characters.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/159.%20Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters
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

# 解法 1 · 哈希表 + 滑动窗口
# 求最多含两种字符的最长子串。 $n≤ 10^5$，枚举左右端点是 $O(n^2)$。种类数随右端点增加、随左端点减少，具有单调性。右指针纳入字符并计数，种类超过 $2$ 就移动左指针丢掉字符，窗口合法时更新最大长度。 我们维护一个哈希表 `cnt` 记录当前滑动窗口中各个字符出现的次数，如果哈希表中的键值对个数超过 $2$，则说明当前滑动窗口中包含了超过 $2$ 个不同的字符，此时需要移动左指针 `j`，直到哈希表中的键值对个数不超过 $2$ 为止，然后更新窗口的最大长度。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0159.Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters/README.md
class SolutionV1:
    def lengthOfLongestSubstringTwoDistinct(self, s: str) -> int:
        cnt = Counter()
        ans = j = 0
        for i, c in enumerate(s):
            # 1. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[c] += 1
            while len(cnt) > 2:
                # 2. cnt 以 s[j] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[s[j]] -= 1
                if cnt[s[j]] == 0:
                    # 3. 样例 1 中的一步  s[1]="c", j=1, cnt={"e":1,"c":0,"b":1} → cnt={"e":1,"b":1}。
                    cnt.pop(s[j])
                j += 1
            # 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, i - j + 1)
        return ans

# 解法 2 · 枚举所有候选
# The most direct approach is to examine every possible substring and check if it contains at most two distinct characters. For each starting position, we extend the substring character by character, tracking the distinct characters seen. Once we see a third distinct character, we stop and record the maximum valid length found.
# 时间: O(n ^ 2) 空间: O(1) since we have at most 52 different characters.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-two-distinct-characters.md
class SolutionV2:
    def lengthOfLongestSubstringTwoDistinct(self, s: str) -> int:
        res, n = 0, len(s)

        for i in range(n):
            seen = set()
            cnt = curLen = 0
            for j in range(i, n):
                seen.add(s[j])
                if len(seen) > 2:
                    break
                curLen += 1
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, curLen)

        return res

# 解法 3 · 逐项维护状态
# 时间 O(n)，空间 O(128) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/159.%20Longest%20Substring%20with%20At%20Most%20Two%20Distinct%20Characters
class SolutionV3:
  def lengthOfLongestSubstringTwoDistinct(self, s: str) -> int:
    ans = 0
    distinct = 0
    count = [0] * 128

    l = 0
    for r, c in enumerate(s):
      # 1. count 以 ord(c) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      count[ord(c)] += 1
      if count[ord(c)] == 1:
        distinct += 1
      while distinct == 3:
        # 2. count 以 ord(s[l]) 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
        count[ord(s[l])] -= 1
        if count[ord(s[l])] == 0:
          distinct -= 1
        l += 1
      # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1)

    return ans

Solution = SolutionV1
