# LeetCode 3664 · 两个字母卡牌游戏 / Two-Letter Card Game · Medium
# 配套笔记  ../LT_3664_字符串专项_两个字母卡牌游戏.md
# 手算样例 1（参数列表 → 参考结果）  [["aa","ab","ba","ac"],"a"] → 2
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1866
# https://leetcode.cn/problems/two-letter-card-game/
# 按匹配位置分组计数、优化前
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/two-letter-card-game.cpp
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/164/b/README.md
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

# 解法 1 · 按匹配位置分组计数
# x 在首位和末位的牌分开组对。每组最多配 min(总数/2, 总数−最高频) 对；xx 先匹配余牌，再用两张 xx 拆开一个已有牌对。
# 时间 O(n + 26)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/two-letter-card-game.cpp
# Time:  O(n + 26)
# Space: O(26)

# freq table, math
class SolutionV1(object):
    def score(self, cards, x):
        cnt1 = [0]*26
        cnt2 = [0]*26
        cnt3 = 0
        for s in cards:
            if x not in s:
                continue
            if s[0] == x == s[1]:
                # 1. 样例 1 中的一步  cnt3=0 → cnt3=1。
                cnt3 += 1
            elif s[0] == x:
                # 2. cnt1 以 ord(s[1])-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt1[ord(s[1])-ord('a')] += 1
            elif s[1] == x:
                # 3. cnt2 以 ord(s[0])-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt2[ord(s[0])-ord('a')] += 1
        total1, total2 = sum(cnt1), sum(cnt2)
        mx1, mx2 = max(cnt1), max(cnt2)
        pair1, pair2 = min(total1-mx1, total1//2), min(total2-mx2, total2//2)
        pair3 = min((total1-2*pair1)+(total2-2*pair2), cnt3)
        return (pair1+pair2)+pair3+min(pair1+pair2, (cnt3-pair3)//2)

# 解法 2 · 优化前
# 注意字符串长度只有 $2$。 题目要求所选字符串必须包含 $x$，所以我们能选的字符串有两组： - 第一组：字符串的第一个字母是 $x$，即 $xa,xb,xc,\ldots$ - 第二组：字符串的第二个字母是 $x$，即 $ax,bx,cx,\ldots$ 比如从第一组中选一个 $xa$ 和 $xb$，这两个字符串恰好有一个下标上的字母不同，根据题意，它们是兼容的，可以消除，得分加一。 比如从第一组中选一个 $xa$，从第二组中选一个 $bx$，这两个字符串有两个下标上的字母不同，不符合要求，所以不能这么选。 看上去，第一组和第二组互相独立？然而字符串 $xx$ 在两组中都有。 从特殊到一般。首先思考，在没有 $xx$ 字符串的情况下，要怎么做。 在这种情况下，第一组和第二组是互相独立的，可以分别计算。 对于每一组，问题相当于： - 给定数组 $a$，每次操作，删除 $a$ 中的两个不同元素（配对）。
# 时间复杂度：O(n + ／\Sigma／)，其中 n 是 cards 的长度，／\Sigma／=10 是字符集合的大小。 空间复杂度：O(／\Sigma／)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/164/b/README.md
class SolutionV2:
    # 计算除了 x 以外的出现次数之和 sum_cnt，出现次数最大值 max_cnt
    def get_sum_and_max(self, cnt: Dict[str, int]) -> Tuple[int, int]:
        sum_cnt = sum(cnt.values())
        max_cnt = max(cnt.values(), default=0)
        return sum_cnt, max_cnt

    # 计算这一组在得到 k 个 xx 后的得分
    def calc_score(self, s: int, mx: int, k: int) -> int:
        s += k
        # 1. mx 是滚动维护的历史最大值。新候选 k 不能改进时保留原值。
        mx = max(mx, k)
        return min(s // 2, s - mx)

    def score(self, cards: List[str], x: str) -> int:
        cnt = Counter(cards)
        cnt_xx = cnt.pop(x + x, 0)
        cnt1 = {b: c for (a, b), c in cnt.items() if a == x}  # 统计 "x?" 中的 ? 的出现次数
        cnt2 = {a: c for (a, b), c in cnt.items() if b == x}  # 统计 "?x" 中的 ? 的出现次数

        sum1, max1 = self.get_sum_and_max(cnt1)
        sum2, max2 = self.get_sum_and_max(cnt2)

        ans = 0
        # 枚举分配 k 个 xx 给第一组，其余的 xx 给第二组
        for k in range(cnt_xx + 1):
            score1 = self.calc_score(sum1, max1, k)
            score2 = self.calc_score(sum2, max2, cnt_xx - k)
            # 2. ans 是滚动维护的历史最大值。新候选 score1 + score2 不能改进时保留原值。
            ans = max(ans, score1 + score2)
        return ans

Solution = SolutionV1
