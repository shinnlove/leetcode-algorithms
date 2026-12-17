# LeetCode 487 · 最大连续1的个数 II / Max Consecutive Ones II · Medium
# 配套笔记  ../LT_0487_滑动窗口_最大连续1的个数_II.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,1,1,0]] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1177
# https://leetcode.cn/problems/max-consecutive-ones-ii/
# 滑动窗口、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0487.Max%20Consecutive%20Ones%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones-ii.md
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

# 解法 1 · 滑动窗口
# 最多把一个 $0$ 当成 $1$，求最长连续 $1$。这是「窗口内 $0$ 的个数不超过 $1$」的最长窗口。 右端扩张，用 $x\oplus 1$ 统计窗口内的 $0$；超过一个则左端右移一格。只需最大长度，左端每次只移一步，答案为 $n-l$。 与「最多替换 $k$ 次」同类：窗口单调变长，不必把左端一次移到底。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0487.Max%20Consecutive%20Ones%20II/README.md
class SolutionV1:
    def findMaxConsecutiveOnes(self, nums: list[int]) -> int:
        l = cnt = 0
        for x in nums:
            cnt += x ^ 1
            # 1. 边界自测  令 cnt 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if cnt > 1:
                cnt -= nums[l] ^ 1
                # 2. 样例 1 中的一步  l=0 → l=1。
                l += 1
        return len(nums) - l

# 解法 2 · 枚举所有候选
# The simplest approach is to try every possible starting position and extend the window as far as we can while allowing at most one zero to be flipped. For each starting index, we scan forward and count zeros. As long as we have seen at most one zero, the current window is valid. Once we encounter a second zero, we stop extending and record the maximum length found so far. This guarantees we consider all possible substrings …
# 时间: O(n^2) 空间: O(1) constant space used
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones-ii.md
class SolutionV2:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        longest_sequence = 0

        for left in range(len(nums)):
            num_zeroes = 0
            for right in range(left, len(nums)):   # Check every consecutive sequence
                if num_zeroes == 2:
                    break
                if nums[right] == 0:               # Count how many 0's
                    num_zeroes += 1
                if num_zeroes <= 1:                 # Update answer if it's valid
                    # 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    longest_sequence = max(longest_sequence, right - left + 1)

        return longest_sequence

Solution = SolutionV1



# 解法 3 · 双端队列实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/487.%20Max%20Consecutive%20Ones%20II
class SolutionV3:
  def findMaxConsecutiveOnes(self, nums: list[int]) -> int:
    maxZeros = 1
    ans = 0
    q = collections.deque()  # Store indices of zero.

    l = 0
    for r, num in enumerate(nums):
      if num == 0:
        q.append(r)
      if len(q) > maxZeros:
        l = q.popleft() + 1
      # 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1)

    return ans
