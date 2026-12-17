# LeetCode 395 · 至少有 K 个重复字符的最长子串 / Longest Substring with At Least K Repeating Characters · Medium
# 配套笔记  ../LT_0395_滑动窗口_至少有_K_个重复字符的最长子串.md
# 限制每种字符至少出现 K 次，可枚举种类数或分治。
# 手算样例 1（参数列表 → 参考结果）  ["aaabb",3] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #317
# https://leetcode.cn/problems/longest-substring-with-at-least-k-repeating-characters/
# 分治、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0395.Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/395.%20Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters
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

# 解法 1 · 分治
# 最长子串使得其中每个出现过的字符次数都 $≥ k$。滑动窗口的种类约束不直接对应「每个都够 $k$ 次」。若某字符全局不足 $k$，则含它的串一律非法，可作分割点。 统计区间内频次，找出一个不足 $k$ 的字符，按它切开递归；若没有这样的字符则整段合法。最深 $26$ 层。 对于字符串 $s$，如果存在某个字符 $c$，其出现次数小于 $k$，则任何包含 $c$ 的子串都不可能满足题目要求。因此我们可以将 $s$ 按照每个不满足条件的字符 $c$ 进行分割，分割得到的每个子串都是原字符串的一个「子问题」，我们可以递归地求解每个子问题，最终的答案即为所有子问题的最大值。
# 时间复杂度 O(n × C)，空间复杂度 O(C^2)。其中 n 为字符串 s 的长度，而 C 为字符集的大小。本题中 C ≤ 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0395.Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters/README.md
class SolutionV1:
    def longestSubstring(self, s: str, k: int) -> int:
        def dfs(l, r):
            cnt = Counter(s[l : r + 1])
            # 1. 样例 1 中的一步  cnt={"a":3,"b":2}, k=3 → split="b"。
            split = next((c for c, v in cnt.items() if v < k), '')
            if not split:
                # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                return r - l + 1
            i = l
            ans = 0
            while i <= r:
                while i <= r and s[i] == split:
                    i += 1
                if i >= r:
                    break
                j = i
                while j <= r and s[j] != split:
                    j += 1
                t = dfs(i, j - 1)
                # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, t)
                i = j
            return ans

        return dfs(0, len(s) - 1)

# 解法 2 · 哈希计数
# 时间 O(26n) = O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/395.%20Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters
class SolutionV2:
  def longestSubstring(self, s: str, k: int) -> int:
    def longestSubstringWithNUniqueLetters(n: int) -> int:
      res = 0
      uniqueLetters = 0  # the number of unique letters
      lettersHavingKFreq = 0  # the number of letters having frequency >= k
      count = collections.Counter()

      l = 0
      for r, c in enumerate(s):
        # 1. count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[c] += 1
        if count[c] == 1:
          uniqueLetters += 1
        if count[c] == k:
          lettersHavingKFreq += 1
        while uniqueLetters > n:
          if count[s[l]] == k:
            lettersHavingKFreq -= 1
          # 2. count 以 s[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
          count[s[l]] -= 1
          if count[s[l]] == 0:
            uniqueLetters -= 1
          l += 1
        # Since both the number of unique letters and the number of letters
        # having frequency >= k are equal to n, this is a valid window.
        if lettersHavingKFreq == n:  # Implicit: uniqueLetters == n
          # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
          res = max(res, r - l + 1)

      return res

    return max(longestSubstringWithNUniqueLetters(n)
               for n in range(1, 27))

Solution = SolutionV1



# 解法 3 · 哈希集合
# 为什么第一个感觉总是错的……这次我的第一感觉是使用双指针，但是没有想好怎么移动后面的哪个指针，所以放弃。 看到大神的做法，还是比我思路更活跃，思路是这样的： 1. 如果字符串s的长度少于k，那么一定不存在满足题意的子字符串，返回0； 2. 如果一个字符在s中出现的次数少于k次，那么所有的包含这个字符的子字符串都不能满足题意。所以，应该去不包含这个字符的子字符串继续寻找。这就是分而治之的思路，返回不同子串的长度最大值。 3. 如果s中的每个字符出现的次数都大于k次，那么s就是我们要求的字符串。 虽然代码比较简短，但这个题的思路还是挺新颖的， 递归的时间复杂度不会计算，最坏为O(n^2)吧，空间复杂度O(1)。n为字符串长度。 代码如下：
# 递归的时间复杂度不会计算，最坏为O(n^2)吧，空间复杂度O(1)。n为字符串长度。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/300-399/395.%20Longest%20Substring%20with%20At%20Least%20K%20Repeating%20Characters%20%E8%87%B3%E5%B0%91%E6%9C%89%20K%20%E4%B8%AA%E9%87%8D%E5%A4%8D%E5%AD%97%E7%AC%A6%E7%9A%84%E6%9C%80%E9%95%BF%E5%AD%90%E4%B8%B2.md
class SolutionV3(object):
    def longestSubstring(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: int
        """
        if len(s) < k:
            return 0
        for c in set(s):
            if s.count(c) < k:
                return max(self.longestSubstring(t, k) for t in s.split(c))
        return len(s)
