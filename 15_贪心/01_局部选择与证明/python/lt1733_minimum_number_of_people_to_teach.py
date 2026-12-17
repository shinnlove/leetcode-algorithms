# LeetCode 1733 · 需要教语言的最少人数 / Minimum Number of People to Teach · Medium
# 配套笔记  ../LT_1733_贪心_需要教语言的最少人数.md
# 手算样例 1（参数列表 → 参考结果）  [2,[[1],[2],[1,2]],[[1,2],[1,3],[2,3]]] → 1
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1311
# https://leetcode.cn/problems/minimum-number-of-people-to-teach/
# 模拟 + 统计、暴力枚举、计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1733.Minimum%20Number%20of%20People%20to%20Teach/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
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

# 解法 1 · 模拟 + 统计
# 只能教一种语言，且只需让当前不能沟通的好友对变得能沟通。好友关系无跨对传递，不必考虑间接连通。 先收集所有「语言集合不相交」的好友两端，这些人构成必须被考虑的集合 $s$。 在 $s$ 中统计各语言的掌握人数，教掌握最多的那种，需教人数为 $|s|$ 减去该最大值。
# 时间复杂度 O(m^2k)。其中 m 为语言的数量，而 k 为好友关系的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1733.Minimum%20Number%20of%20People%20to%20Teach/README.md
class SolutionV1:
    def minimumTeachings(
        self, n: int, languages: list[list[int]], friendships: list[list[int]]
    ) -> int:
        def check(u: int, v: int) -> bool:
            for x in languages[u - 1]:
                for y in languages[v - 1]:
                    if x == y:
                        return True
            return False

        s = set()
        for u, v in friendships:
            if not check(u, v):
                # 1. 样例 1 中的一步  u=1, s=set() → s={1}。
                s.add(u)
                s.add(v)
        cnt = Counter()
        for u in s:
            for l in languages[u - 1]:
                # 2. cnt 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[l] += 1
        return len(s) - max(cnt.values(), default=0)

# 解法 2 · 暴力枚举
# 时间复杂度：O(nm+nf)，其中 n 是语言种数，m 是 languages 的长度，f 是 friendships 的长度。 空间复杂度：O(nm + f)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
class SolutionV2:
    def minimumTeachings(self, n: int, languages: List[List[int]], friendships: List[List[int]]) -> int:
        learned = list(map(set, languages))
        todo_list = [(u - 1, v - 1) for u, v in friendships if learned[u - 1].isdisjoint(learned[v - 1])]

        ans = inf
        for k in range(1, n + 1):  # 枚举需要教的语言 k
            st = set()
            for u, v in todo_list:
                if k not in learned[u]:  # u 需要学习语言 k
                    st.add(u)
                if k not in learned[v]:  # v 需要学习语言 k
                    st.add(v)
            ans = min(ans, len(st))  # len(st) 是需要学习语言 k 的人数
        return ans

# 解法 3 · 计数
# 时间复杂度：O(nm + nf)，其中 n 是语言种数，m 是 languages 的长度，f 是 friendships 的长度。 空间复杂度：O(nm)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
class SolutionV3:
    def minimumTeachings(self, n: int, languages: List[List[int]], friendships: List[List[int]]) -> int:
        learned = list(map(set, languages))

        total = 0
        vis = [False] * len(languages)
        cnt = [0] * (n + 1)

        def add(u: int) -> None:
            if vis[u]:
                return
            vis[u] = True  # 避免重复统计
            nonlocal total
            # 1. 本轮对 total 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            total += 1
            for x in languages[u]:
                # 2. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[x] += 1

        for u, v in friendships:
            # u 和 v 减一，下标从 0 开始
            if learned[u - 1].isdisjoint(learned[v - 1]):  # 无交集
                add(u - 1)
                add(v - 1)

        return total - max(cnt)

Solution = SolutionV1
