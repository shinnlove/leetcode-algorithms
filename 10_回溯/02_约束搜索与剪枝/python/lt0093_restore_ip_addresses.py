# LeetCode 93 · 复原 IP 地址 / Restore IP Addresses · Medium
# 配套笔记  ../LT_0093_回溯_复原_IP_地址.md
# IP 段长度和值范围限制，注意前导零。
# 手算样例 1（参数列表 → 参考结果）  ["25525511135"] → ["255.255.11.135","255.255.111.35"]
# 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
# 10_回溯 / 02_约束搜索与剪枝 · 全局 #300
# https://leetcode.cn/problems/restore-ip-addresses/
# DFS、Iteration
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0093.Restore%20IP%20Addresses/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/restore-ip-addresses.md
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

# 解法 1 · DFS
# 以 dfs(j + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 合法 IP 必须切成恰好四段，每段取值在 $0$– $255$ 且不能有前导零。 $n ≤ 20$，枚举三个切点在时间上可行，但前导零、越界、段数不足等边界分散在三重循环里，实现容易疏漏。 更自然的结构是回溯：从位置 $i$ 起尝试取 $1$– $3$ 位作为下一段，合法再继续往下切。段数恰为 $4$ 且字符串用尽才收入答案；段数已满或下标越界则停止。非法前缀尽早剪掉。 我们定义一个函数 $dfs(i)$，表示从字符串 $s$ 的第 $i$ 位开始，搜索能够组成的 IP 地址列表。 函数 $dfs(i)$ 的执行步骤如下： 如果 $i$ 大于等于字符串 $s$ 的长度，说明已经完成了四段 IP 地址的拼接，判断是否满足四段 IP 地址的要求，如果满足则将当前 $IP$ 加入答案。 如果 $i$ 小于字符串 $s$ 的长度，此时还需要拼接 $IP$ 地址的一段，此时需要确定这一段 $IP$ 地址的值。
# 时间复杂度 O(3^4 n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0093.Restore%20IP%20Addresses/README.md
class SolutionV1:
    def restoreIpAddresses(self, s: str) -> list[str]:
        def check(i: int, j: int) -> int:
            if s[i] == "0" and i != j:
                return False
            return 0 <= int(s[i : j + 1]) <= 255

        def dfs(i: int):
            if i >= n and len(t) == 4:
                ans.append(".".join(t))
                return
            if i >= n or len(t) >= 4:
                return
            for j in range(i, min(i + 3, n)):
                if check(i, j):
                    t.append(s[i : j + 1])
                    dfs(j + 1)
                    # 样例 1 中的一步  t=["25","52","5"] → t=["25","52"]。
                    t.pop()

        n = len(s)
        ans = []
        t = []
        dfs(0)
        return ans

# 解法 2 · 逐项维护状态
# Since there are exactly four segments and each can have 1, 2, or 3 characters, we can enumerate all 81 combinations (3^4) of segment lengths directly. For each combination, we check if the total length matches the input string and whether each resulting segment is valid. This avoids recursion overhead while still exploring all possibilities.
# 时间: O(m ^ n * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/restore-ip-addresses.md
class SolutionV2:
    def restoreIpAddresses(self, s: str) -> List[str]:
        res = []
        if len(s) > 12:
            return res

        def valid(num):
            return len(num) == 1 or (int(num) < 256 and num[0] != "0")

        def add(s1, s2, s3, s4):
            if s1 + s2 + s3 + s4 != len(s):
                return

            num1 = s[:s1]
            num2 = s[s1:s1+s2]
            num3 = s[s1+s2:s1+s2+s3]
            num4 = s[s1+s2+s3:]
            if valid(num1) and valid(num2) and valid(num3) and valid(num4):
                res.append(num1 + "." + num2 + "." + num3 + "." + num4)

        for seg1 in range(1, 4):
            for seg2 in range(1, 4):
                for seg3 in range(1, 4):
                    for seg4 in range(1, 4):
                        add(seg1, seg2, seg3, seg4)

        return res

Solution = SolutionV1
