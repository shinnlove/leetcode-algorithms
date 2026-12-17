# LeetCode 3483 · 不同三位偶数的数目 / Unique 3-Digit Even Numbers · Easy
# 配套笔记  ../LT_3483_数组与哈希_不同三位偶数的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 12
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #867
# https://leetcode.cn/problems/unique-3-digit-even-numbers/
# 哈希表 + 枚举、哈希集合、回溯、枚举个位数 + 组合数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3483.Unique%203-Digit%20Even%20Numbers/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3483.%20Unique%203-Digit%20Even%20Numbers
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/152/a/README.md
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

# 解法 1 · 哈希表 + 枚举
# 从至多 $10$ 个数字里组成互不相同下标的三位偶数，统计不同数值。 $n^3≤ 10^3$，三重枚举足够。 个位必须偶数，百位不能为 $0$，三个下标两两不同。集合去重避免同一数字多种下标组合被算多次。 最外层枚举个位偶数 $a$，再枚举十位 $b$、百位 $c$，加入 $100c+10b+a$。
# 时间复杂度 O(n^3)，空间复杂度 O(n^3)。其中 n 为数组 digits 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3483.Unique%203-Digit%20Even%20Numbers/README.md
class SolutionV1:
    def totalNumbers(self, digits: list[int]) -> int:
        s = set()
        for i, a in enumerate(digits):
            if a & 1:
                continue
            for j, b in enumerate(digits):
                if i == j:
                    continue
                for k, c in enumerate(digits):
                    if c == 0 or k in (i, j):
                        continue
                    # 样例 1 中的一步  c=1, b=3, a=2 → s={312,132,412}。
                    s.add(c * 100 + b * 10 + a)
        return len(s)

# 解法 2 · 哈希集合、回溯
# 时间 O(n^3)，空间 O(n^3)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3483.%20Unique%203-Digit%20Even%20Numbers
class SolutionV2:
  def totalNumbers(self, digits: list[int]) -> int:
    nums = set()

    for a, b, c in itertools.permutations(digits, 3):
      if a != 0 and c % 2 == 0:
        nums.add(a * 100 + b * 10 + c)

    return len(nums)

# 解法 3 · 枚举个位数 + 组合数学
# - 时间复杂度：$O(n^3)$，其中 $n$ 是 $digits$ 的长度。 - 空间复杂度：$O(n^3)$。 偶数的个位数必须是偶数。 枚举个位数为 $d = 0,2,4,6,8$。 消耗一个 $d$ 后，在剩余数字中： - 设有 $kinds$ 种数字，那么十位有 $kinds$ 种填法。 - 设有 $nonZeros$ 种非零数字，那么百位有 $nonZeros$ 种填法。 - 设有 $singles$ 种恰好出现一次的非零数字，那么十位百位都填这种数字的方案是不合法的，要减去。 所以百位和十位有 $$ kinds· nonZeros - singles $$ 种填法。
# 时间复杂度：O(n) 或 O(n+D)，其中 n 是 digits 的长度，D=10。 空间复杂度：O(n) 或 O(D)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/152/a/README.md
class SolutionV3:
    def totalNumbers(self, digits: List[int]) -> int:
        cnt = Counter(digits)

        kinds = len(cnt)
        non_zeros = kinds - (0 in cnt)
        singles = sum(c == 1 for c in cnt.values()) - (cnt.get(0, 0) == 1)
        ans = 0

        # 枚举个位填偶数 d
        for d, c in cnt.items():
            if d % 2 > 0:
                continue

            # 十位填任意数字
            k = kinds - (c == 1)

            # 百位填任意非零数字
            nz = non_zeros - (d > 0 and c == 1)

            # 恰好出现一次的非零数字，不能同时填入十位和百位
            s = singles
            if d > 0:
                if c == 1:
                    s -= 1
                elif c == 2:
                    # 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += 1

            ans += k * nz - s

        return ans

Solution = SolutionV1
