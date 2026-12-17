# LeetCode 3714 · 最长的平衡子串 II / Longest Balanced Substring II · Medium
# 配套笔记  ../LT_3714_前后缀与差分_最长的平衡子串_II.md
# 手算样例 1（参数列表 → 参考结果）  ["abbac"] → 4
# 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #898
# https://leetcode.cn/problems/longest-balanced-substring-ii/
# 枚举 + 前缀和 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3714.Longest%20Balanced%20Substring%20II/README.md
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

# 解法 1 · 枚举 + 前缀和 + 哈希表
# 字符集只有 $\{a,b,c\}$ 且 $n≤ 10^5$，上一题的平方枚举不再适用。平衡子串按出现种类分成一段、两段与三段：单种即最长连续段；两种在去掉第三种后化为差分为 $0$ 的最长区间；三种则用二维差分 $(c_a-c_b,c_b-c_c)$ 首次出现的位置。 答案分为以下三种情况： 1. 平衡子串中只有一种字符，例如 `"aaa"`。 2. 平衡子串中有两种字符，例如 `"aabb"`。 3. 平衡子串中有三种字符，例如 `"abc"`。 我们分别定义三个函数 $calc1(s)$, $calc2(s, a, b)$ 和 $calc3(s)$ 来计算上述三种情况的最长平衡子串长度，最后返回三者的最大值。 对于 $calc1(s)$，我们只需要遍历字符串 $s$，统计每个连续字符的长度，取最大值即可。 对于 $calc2(s, a, b)$，我们可以使用前缀和和哈希表来计算最长的平衡子串长度。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3714.Longest%20Balanced%20Substring%20II/README.md
class SolutionV1:
    def longestBalanced(self, s: str) -> int:
        def calc1(s: str) -> int:
            res = 0
            i, n = 0, len(s)
            while i < n:
                j = i + 1
                while j < n and s[j] == s[i]:
                    j += 1
                # 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, j - i)
                i = j
            return res

        def calc2(s: str, a: str, b: str) -> int:
            res = 0
            i, n = 0, len(s)
            while i < n:
                while i < n and s[i] not in (a, b):
                    i += 1
                pos = {0: i - 1}
                d = 0
                while i < n and s[i] in (a, b):
                    d += 1 if s[i] == a else -1
                    if d in pos:
                        # 2. 样例 1 中的一步  res=0, i=1, pos[0]=-1 → res=2。
                        res = max(res, i - pos[d])
                    else:
                        pos[d] = i
                    i += 1
            return res

        def calc3(s: str) -> int:
            pos = {(0, 0): -1}
            cnt = Counter()
            res = 0
            for i, c in enumerate(s):
                # 3. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[c] += 1
                k = (cnt["a"] - cnt["b"], cnt["b"] - cnt["c"])
                if k in pos:
                    res = max(res, i - pos[k])
                else:
                    pos[k] = i
            return res

        x = calc1(s)
        y = max(calc2(s, "a", "b"), calc2(s, "b", "c"), calc2(s, "a", "c"))
        z = calc3(s)
        return max(x, y, z)

Solution = SolutionV1



# 解法 2 · 哈希表, 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-balanced-substring-ii.cpp
# Time:  O(n)
# Space: O(n)

import collections


# hash table, prefix sum
class SolutionV2(object):
    def longestBalanced(self, s):
        """
        :type s: str
        :rtype: int
        """
        def count1():
            result = cnt = 0
            for i in range(len(s)):
                # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                if i+1 == len(s) or s[i+1] != s[i]:
                    # 2. result 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                    result = max(result, cnt)
                    cnt = 0
            return result

        def count2(a, b):
            result = cnt = 0
            lookup = collections.defaultdict(int, {cnt:-1})
            for i, x in enumerate(s):
                if x == a:
                    cnt += 1
                elif x == b:
                    cnt -= 1
                else:
                    cnt = 0
                    lookup = collections.defaultdict(int, {cnt:i})
                    continue
                if cnt in lookup:
                    # 3. result 是滚动维护的历史最大值。新候选 i-lookup[cnt] 不能改进时保留原值。
                    result = max(result, i-lookup[cnt])
                else:
                    lookup[cnt] = i
            return result
    
        def count3():
            result = a = b = 0
            lookup = collections.defaultdict(int, {(a, b):-1})
            for i, x in enumerate(s):
                if x == 'a':
                    a += 1
                elif x == 'b':
                    b += 1
                else:
                    a -= 1
                    b -= 1
                if (a, b) in lookup:
                    result = max(result, i-lookup[a, b])
                else:
                    lookup[a, b] = i
            return result
        
        return max(count1(), 
                   count2('a', 'b'), count2('b', 'c'), count2('c', 'a'),
                   count3())
