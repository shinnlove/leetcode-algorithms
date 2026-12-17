# LeetCode 2024 · 考试的最大困扰度 / Maximize the Confusion of an Exam · Medium
# 配套笔记  ../LT_2024_滑动窗口_考试的最大困扰度.md
# 手算样例 1（参数列表 → 参考结果）  ["TTFF",2] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #916
# https://leetcode.cn/problems/maximize-the-confusion-of-an-exam/
# 滑动窗口、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2024.Maximize%20the%20Confusion%20of%20an%20Exam/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2024.%20Maximize%20the%20Confusion%20of%20an%20Exam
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
# 最多改 $k$ 个位置，使最长连续段最大。 $n ≤ 5 × 10^4$，不能枚举每个区间再数修改次数。改成全 `T` 与全 `F` 互不影响，可分别求。 窗口内「异类」个数不超过 $k$ 时，窗口即可变成目标字符。右端右移，超额则左端右移。 两次滑动窗口取较大长度。代码中窗口始终合法，长度为 $n-l$。 我们设计一个函数 $f(c)$，表示最多替换 $k$ 个字符 $c$ 的情况下，最长的连续字符的长度，其中 $c$ 可以是 'T' 或 'F'。答案就是 $max(f('T'), f('F'))$。 我们遍历字符串 $answerKey$，用一个变量 $cnt$ 记录当前窗口内字符 $c$ 的个数，当 $cnt > k$ 时，我们将窗口的左指针右移一位。遍历结束后，窗口的长度即为最大连续字符的长度。 相似题目： - 487. 最大连续 1 的个数 II - 1004. 最大连续 1 的个数 III
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2024.Maximize%20the%20Confusion%20of%20an%20Exam/README.md
class SolutionV1:
    def maxConsecutiveAnswers(self, answerKey: str, k: int) -> int:
        def f(c: str) -> int:
            cnt = l = 0
            for ch in answerKey:
                cnt += ch == c
                # 边界自测  令 cnt 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                if cnt > k:
                    cnt -= answerKey[l] == c
                    l += 1
            return len(answerKey) - l

        return max(f("T"), f("F"))

# 解法 2 · 哈希计数
# 时间 O(n)，空间 O(2) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2024.%20Maximize%20the%20Confusion%20of%20an%20Exam
class SolutionV2:
  def maxConsecutiveAnswers(self, answerKey: str, k: int) -> int:
    ans = 0
    maxCount = 0
    count = collections.Counter()

    l = 0
    for r, c in enumerate(answerKey):
      # 1. count 以 c == 'T' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      count[c == 'T'] += 1
      maxCount = max(maxCount, count[c == 'T'])
      # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      while maxCount + k < r - l + 1:
        count[answerKey[l] == 'T'] -= 1
        l += 1
      ans = max(ans, r - l + 1)

    return ans

Solution = SolutionV1
