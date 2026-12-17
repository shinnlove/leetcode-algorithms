# LeetCode 3412 · 计算字符串的镜像分数 / Find Mirror Score of a String · Medium
# 配套笔记  ../LT_3412_数组与哈希_计算字符串的镜像分数.md
# 手算样例 1（参数列表 → 参考结果）  ["aczzx"] → 5
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1565
# https://leetcode.cn/problems/find-mirror-score-of-a-string/
# 哈希表、逐项迭代、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3412.Find%20Mirror%20Score%20of%20a%20String/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3412.%20Find%20Mirror%20Score%20of%20a%20String
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/b/README.md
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
# 每个尚未配对的字符要与其左侧最近的、未标记的镜像字符配对，得分为下标差。 $n≤ 10^5$，若每次都向左扫描，最坏平方。 镜像关系是对合： $x$ 的镜像为 $y$ 当且仅当 $y$ 的镜像为 $x$。配对总是取「最近的未使用镜像」，这正是按字符分栈时的栈顶。 用哈希表把每种字符尚未配对的下标压栈。扫到 $x$ 时若镜像 $y$ 的栈非空，则弹出最近的 $j$ 并加上 $i-j$；否则把 $i$ 压入 $x$ 的栈。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3412.Find%20Mirror%20Score%20of%20a%20String/README.md
class SolutionV1:
    def calculateScore(self, s: str) -> int:
        d = defaultdict(list)
        ans = 0
        for i, x in enumerate(s):
            y = chr(ord("a") + ord("z") - ord(x))
            if d[y]:
                j = d[y].pop()
                # 1. 本轮对 ans 的贡献是 i - j。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += i - j
            else:
                # 2. 样例 1 中的一步  i=0, d={"z":[]}, x="a" → d["a"]=[0]。
                d[x].append(i)
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3412.%20Find%20Mirror%20Score%20of%20a%20String
class SolutionV2:
  def calculateScore(self, s: str) -> int:
    ans = 0
    indices = [[] for _ in range(26)]

    for i, c in enumerate(s):
      index = ord(c) - ord('a')
      oppositeIndex = 25 - index
      if indices[oppositeIndex]:
        ans += i - indices[oppositeIndex].pop()
      else:
        indices[index].append(i)

    return ans

# 解法 3 · 栈
# 对于每种字母，分别用一个栈维护未标记字母的下标。 遍历到 $s[i]$ 时，分类讨论： - 如果在 $s[i]$ 左边没有 $s[i]$ 的镜像字母，那么把下标 $i$ 加到第 $i$ 个栈中。 - 否则，弹出 $s[i]$ 的镜像字母对应的栈顶，即为我们要找的 $j$。把 $i-j$ 加入答案。
# 时间复杂度：O(n+／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(n+／\Sigma／)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/b/README.md
class SolutionV3:
    def calculateScore(self, s: str) -> int:
        stk = [[] for _ in range(26)]
        ans = 0
        for i, c in enumerate(map(ord, s)):
            c -= ord('a')
            if stk[25 - c]:
                # 本轮对 ans 的贡献是 i - stk[25 - c].pop()。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += i - stk[25 - c].pop()
            else:
                stk[c].append(i)
        return ans

Solution = SolutionV1
