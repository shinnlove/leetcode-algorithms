# LeetCode 1711 · 大餐计数 / Count Good Meals · Medium
# 配套笔记  ../LT_1711_数组与哈希_大餐计数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,5,7,9]] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1932
# https://leetcode.cn/problems/count-good-meals/
# 哈希表 + 枚举二的幂、题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1711.Count%20Good%20Meals/README.md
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

# 解法 1 · 哈希表 + 枚举二的幂
# 两数之和为 $2$ 的幂的无序对，若枚举全部下标对则需 $O(n^2)$。 $n≤ 10^5$ 不可行。 元素上界为 $2^{20}$，可能的幂次只有 $O(log M)$ 个。对每个已出现的数 $d$，枚举幂 $s$ 并在哈希表中查 $s-d$。 边遍历边把 $d$ 写入计数表，只与左侧配对，避免重复。答案对 $10^9+7$ 取模。
# 根据题意，我们需要统计数组中两个数的和为 2 的幂的组合数。直接暴力枚举所有的组合数，时间复杂度为 O(n^2) ，肯定会超时。 时间复杂度 O(n log M)。其中 n 是数组 deliciousness 的长度，而 M 是元素的上限，对于本题，上限 M=2^{20}。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1711.Count%20Good%20Meals/README.md
class SolutionV1:
    def countPairs(self, deliciousness: list[int]) -> int:
        mod = 10**9 + 7
        # 1. 样例 1 中的一步  deliciousness=[1,3,5,7,9] → mx=18。
        mx = max(deliciousness) << 1
        cnt = Counter()
        ans = 0
        for d in deliciousness:
            s = 1
            while s <= mx:
                ans = (ans + cnt[s - d]) % mod
                s <<= 1
            # 2. cnt 以 d 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[d] += 1
        return ans

# 解法 2 · 哈希计数与位运算
# 方法一按元素顺序边扫边查。也可以先统计全部频次，再枚举幂与哈希表中的 $a$，用 $cnt[s-a]$ 成对累加。 当 $a=s-a$ 时用 $m(m-1)$，否则用 $m· cnt[s-a]$；每对被算两次，最后右移一位再取模。复杂度同为 $O(n log M)$。
# n 个数、可行的二次幂有 B 个。逐项枚举目标和并查频数，期望 O(nB)，辅助 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1711.Count%20Good%20Meals/README.md
class SolutionV2:
    def countPairs(self, deliciousness: list[int]) -> int:
        mod = 10**9 + 7
        cnt = Counter(deliciousness)
        ans = 0
        for i in range(22):
            s = 1 << i
            for a, m in cnt.items():
                if (b := s - a) in cnt:
                    ans += m * (m - 1) if a == b else m * cnt[b]
        return (ans >> 1) % mod

Solution = SolutionV1
