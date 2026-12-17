# LeetCode 842 · 将数组拆分成斐波那契序列 / Split Array into Fibonacci Sequence · Medium
# 配套笔记  ../LT_0842_回溯_将数组拆分成斐波那契序列.md
# 手算样例 1（参数列表 → 参考结果）  ["1101111"] → [11,0,11,11]
# 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
# 10_回溯 / 02_约束搜索与剪枝 · 全局 #1509
# https://leetcode.cn/problems/split-array-into-fibonacci-sequence/
# 回溯 + 剪枝
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0842.Split%20Array%20into%20Fibonacci%20Sequence/README.md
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

# 解法 1 · 回溯 + 剪枝
# 把数字串拆成至少三项的斐波那契序列，且每项为 $32$ 位整数。串长 $≤ 200$，前两项确定后其余被完全决定，适合回溯。 枚举下一项的结束位置，禁止前导零，超上界或已大于前两项之和则剪枝。已有两项时必须恰好等于其和。搜到末尾且长度大于 $2$ 即成功。
# 时间复杂度 O(n log^2 M)，空间复杂度 O(n)。其中 n 和 M 分别是字符串 num 的长度和整型数的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0842.Split%20Array%20into%20Fibonacci%20Sequence/README.md
class SolutionV1:
    def splitIntoFibonacci(self, num: str) -> list[int]:
        def dfs(i):
            if i == n:
                return len(ans) > 2
            x = 0
            for j in range(i, n):
                if j > i and num[i] == '0':
                    break
                # 1. 样例 1 中的一步  x=0, num[0]="1", j=0 → x=1。
                x = x * 10 + int(num[j])
                if x > 2**31 - 1 or (len(ans) > 2 and x > ans[-2] + ans[-1]):
                    break
                if len(ans) < 2 or ans[-2] + ans[-1] == x:
                    ans.append(x)
                    if dfs(j + 1):
                        return True
                    # 2. 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                    ans.pop()
            return False

        n = len(num)
        ans = []
        dfs(0)
        return ans

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 时间 O(n^3)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/split-array-into-fibonacci-sequence.cpp
# Time:  O(n^3)
# Space: O(n)


class SolutionV2(object):
    def splitIntoFibonacci(self, S):
        """
        :type S: str
        :rtype: List[int]
        """
        def startswith(S, k, x):
            y = 0
            for i in range(k, len(S)):
                y = 10*y + int(S[i])
                if y == x:
                    return i-k+1
                elif y > x:
                    break
            return 0

        MAX_INT = 2**31-1
        a = 0
        for i in range(len(S)-2):
            a = 10*a + int(S[i])
            b = 0
            for j in range(i+1, len(S)-1):
                b = 10*b + int(S[j])
                fib = [a, b]
                k = j+1
                while k < len(S):
                    if fib[-2] > MAX_INT-fib[-1]:
                        break
                    c = fib[-2]+fib[-1]
                    length = startswith(S, k, c)
                    if length == 0:
                        break
                    fib.append(c)
                    k += length
                else:
                    return fib
                if b == 0:
                    break
            if a == 0:
                break
        return []

