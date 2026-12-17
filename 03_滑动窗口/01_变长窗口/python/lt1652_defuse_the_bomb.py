# LeetCode 1652 · 拆炸弹 / Defuse the Bomb · Easy
# 配套笔记  ../LT_1652_滑动窗口_拆炸弹.md
# 手算样例 1（参数列表 → 参考结果）  [[5,7,1,4],3] → [12,10,16,13]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #782
# https://leetcode.cn/problems/defuse-the-bomb/
# 模拟、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1652.Defuse%20the%20Bomb/README.md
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

# 解法 1 · 模拟
# 环形数组上每个位置替换为后 $k$ 项或前 $\lvert k \rvert$ 项之和， $k=0$ 则全零。 $n$ 与 $\lvert k \rvert$ 都很小，直接按定义累加即可。 下标对 $n$ 取模处理环；正 $k$ 扫 $[i+1,i+k]$，负 $k$ 扫 $[i+k,i)$。
# 时间复杂度 O(n／k／)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1652.Defuse%20the%20Bomb/README.md
class SolutionV1:
    def decrypt(self, code: list[int], k: int) -> list[int]:
        n = len(code)
        # 1. 样例 1 中的一步  n=4 → ans=[0,0,0,0]。
        ans = [0] * n
        if k == 0:
            return ans
        for i in range(n):
            if k > 0:
                # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for j in range(i + 1, i + k + 1):
                    ans[i] += code[j % n]
            else:
                for j in range(i + k, i):
                    ans[i] += code[(j + n) % n]
        return ans

# 解法 2 · 前缀和
# 方法一对每个 $i$ 重复相加。把数组拼接一份求前缀和后，任意环形区间变成两次前缀相减，总时间 $O(n)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 code 数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1652.Defuse%20the%20Bomb/README.md
class SolutionV2:
    def decrypt(self, code: list[int], k: int) -> list[int]:
        n = len(code)
        ans = [0] * n
        if k == 0:
            return ans
        s = list(accumulate(code + code, initial=0))
        for i in range(n):
            # 边界自测  令 k 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if k > 0:
                ans[i] = s[i + k + 1] - s[i + 1]
            else:
                ans[i] = s[i + n] - s[i + k + n]
        return ans

Solution = SolutionV1
