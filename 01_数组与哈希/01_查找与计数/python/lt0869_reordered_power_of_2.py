# LeetCode 869 · 重新排序得到 2 的幂 / Reordered Power of 2 · Medium
# 配套笔记  ../LT_0869_数组与哈希_重新排序得到_2_的幂.md
# 手算样例 1（参数列表 → 参考结果）  [1] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #788
# https://leetcode.cn/problems/reordered-power-of-2/
# 枚举、哈希计数、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0869.Reordered%20Power%20of%202/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/869.%20Reordered%20Power%20of%202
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

# 解法 1 · 枚举
# 判断 $n$ 的数位重排能否得到 $2$ 的幂。 $n≤ 10^9$，全排列最多 $10!$ 且有重复，而 $2^0\ldots 2^{30}$ 只有三十余个。 比较 $n$ 与每个不超过 $10^9$ 的 $2$ 的幂的数位计数是否相同。有一组相同即成功。 我们可以在 $[1, 10^9]$ 的范围内枚举所有的 $2$ 的幂，判断它们的数字组成是否与给定的数字相同。 定义一个函数 $f(x)$，表示数字 $x$ 的数字组成。我们可以将数字 $x$ 转换为一个长度为 $10$ 的数组，或者一个按数字大小排序的字符串。 首先，我们计算给定数字 $n$ 的数字组成 $target = f(n)$。然后，我们枚举 $i$ 从 1 开始，每次将 $i$ 左移一位（相当于乘以 $2$），直到 $i$ 超过 $10^9$。对于每个 $i$，我们计算它的数字组成，并与 $target$ 进行比较。
# 时间复杂度 O(log^2 M)，空间复杂度 O(log M)。其中 M 是本题的输入范围上限 {10}^9。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0869.Reordered%20Power%20of%202/README.md
class SolutionV1:
    def reorderedPowerOf2(self, n: int) -> bool:
        def f(x: int) -> list[int]:
            cnt = [0] * 10
            while x:
                x, v = divmod(x, 10)
                # cnt 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[v] += 1
            return cnt

        target = f(n)
        i = 1
        while i <= 10**9:
            if f(i) == target:
                return True
            i <<= 1
        return False

# 解法 2 · 哈希计数、位运算
# 对最多 B 个二次幂比较数位频次，d 为每个数的位数，O(Bd) 时间、固定 10 个计数；保存签名表则为 O(Bd) 空间。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/869.%20Reordered%20Power%20of%202
class SolutionV2:
  def reorderedPowerOf2(self, n: int) -> bool:
    count = collections.Counter(str(n))
    return any(Counter(str(1 << i)) == count for i in range(30))

Solution = SolutionV1
