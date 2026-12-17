# LeetCode 388 · 文件的最长绝对路径 / Longest Absolute File Path · Medium
# 配套笔记  ../LT_0388_栈与队列_文件的最长绝对路径.md
# 手算样例 1（参数列表 → 参考结果）  ["dir＼n＼tsubdir1＼n＼tsubdir2＼n＼t＼tfile.ext"] → 20
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #639
# https://leetcode.cn/problems/longest-absolute-file-path/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0388.Longest%20Absolute%20File%20Path/README.md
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

# 解法 1 · 按目录深度维护路径长度
# 由制表符表示的目录树求最长文件绝对路径。按行模拟进目录即可，无需建整棵树。 栈保存各层目录路径长度。当前缩进浅于栈则弹出。非文件则压入「父长度+1+本名」；文件则用该长度更新答案。点号判定文件。
# 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0388.Longest%20Absolute%20File%20Path/README.md
class SolutionV1:
    def lengthLongestPath(self, input: str) -> int:
        i, n = 0, len(input)
        ans = 0
        stk = []
        while i < n:
            ident = 0
            while input[i] == '\t':
                ident += 1
                i += 1

            cur, isFile = 0, False
            while i < n and input[i] != '\n':
                # 1. 样例 1 中的一步  cur=0 → cur=1。
                cur += 1
                if input[i] == '.':
                    isFile = True
                i += 1
            i += 1

            # popd
            while len(stk) > 0 and len(stk) > ident:
                stk.pop()

            if len(stk) > 0:
                cur += stk[-1] + 1

            # pushd
            if not isFile:
                stk.append(cur)
                continue

            # 2. ans 是滚动维护的历史最大值。新候选 cur 不能改进时保留原值。
            ans = max(ans, cur)

        return ans

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n)，空间 O(d), d is the max depth of the paths
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-absolute-file-path.cpp
# Time:  O(n)
# Space: O(d), d is the max depth of the paths

class SolutionV2(object):
    def lengthLongestPath(self, input):
        """
        :type input: str
        :rtype: int
        """
        def split_iter(s, tok):
            start = 0
            for i in range(len(s)):
                if s[i] == tok:
                    yield s[start:i]
                    start = i + 1
            yield s[start:]


        max_len = 0
        path_len = {0: 0}
        for line in split_iter(input, '\n'):
            name = line.lstrip('\t')
            depth = len(line) - len(name)
            if '.' in name:
                # max_len 是滚动维护的历史最大值。新候选 path_len[depth] + len(name) 不能改进时保留原值。
                max_len = max(max_len, path_len[depth] + len(name))
            else:
                path_len[depth + 1] = path_len[depth] + len(name) + 1
        return max_len

