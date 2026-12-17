# LeetCode 845 · 数组中的最长山脉 / Longest Mountain in Array · Medium
# 配套笔记  ../LT_0845_动态规划_数组中的最长山脉.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,4,7,3,2,5]] → 5
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #573
# https://leetcode.cn/problems/longest-mountain-in-array/
# 预处理 + 枚举、一次遍历（枚举左侧山脚）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0845.Longest%20Mountain%20in%20Array/README.md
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

# 解法 1 · 预处理 + 枚举
# 山形子数组先严格上升再严格下降，长度至少为 $3$。 $n≤ 10^4$，枚举峰并分别向两侧扩展可行，但会重复走同一段坡。 预处理 $f[i]$ 为以 $i$ 结尾的最长上升长度， $g[i]$ 为以 $i$ 开头的最长下降长度。仅当两侧都大于 $1$ 时， $f[i]+g[i]-1$ 才是一座山。 我们定义两个数组 $f$ 和 $g$，其中 $f[i]$ 表示以 $arr[i]$ 结尾的最长上升子序列的长度，而 $g[i]$ 表示以 $arr[i]$ 开头的最长下降子序列的长度。那么对于每个下标 $i$，如果 $f[i] \gt 1$ 且 $g[i] \gt 1$，那么以 $arr[i]$ 为山顶的山脉的长度为 $f[i] + g[i] - 1$，我们只需要枚举所有的 $i$，找出最大的那个值即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0845.Longest%20Mountain%20in%20Array/README.md
class SolutionV1:
    def longestMountain(self, arr: list[int]) -> int:
        n = len(arr)
        # 1. 样例 1 中的一步  n=7 → f=[1,1,1,1,1,1,1]。
        f = [1] * n
        g = [1] * n
        for i in range(1, n):
            if arr[i] > arr[i - 1]:
                f[i] = f[i - 1] + 1
        ans = 0
        for i in range(n - 2, -1, -1):
            if arr[i] > arr[i + 1]:
                g[i] = g[i + 1] + 1
                if f[i] > 1:
                    # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, f[i] + g[i] - 1)
        return ans

# 解法 2 · 一次遍历（枚举左侧山脚）
# 两个辅助数组可以省掉。从左山脚出发一次扫描：先爬升到峰，再下降到右山脚，用区间长度更新答案，然后把左指针移到当前右端。 无法形成峰的位置直接前进。整段数组每个元素至多被左右指针各经过常数次。 我们可以枚举山脉的左侧山脚，然后向右寻找山脉的右侧山脚。我们可以使用两个指针 $l$ 和 $r$，其中 $l$ 表示左侧山脚的下标， $r$ 表示右侧山脚的下标，初始时 $l=0$,$r=0$，然后我们向右移动 $r$，找到山顶的位置，此时判断 $r$ 是否满足 $r + 1 \lt n$ 并且 $arr[r] \gt arr[r + 1]$，如果满足，我们向右继续移动 $r$，直到找到右侧山脚的位置，此时山脉的长度为 $r - l + 1$，我们更新答案，然后将 $l$ 的值更新为 $r$，继续寻找下一个山脉。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0845.Longest%20Mountain%20in%20Array/README.md
class SolutionV2:
    def longestMountain(self, arr: list[int]) -> int:
        n = len(arr)
        ans = l = 0
        while l + 2 < n:
            r = l + 1
            if arr[l] < arr[r]:
                while r + 1 < n and arr[r] < arr[r + 1]:
                    r += 1
                if r < n - 1 and arr[r] > arr[r + 1]:
                    while r < n - 1 and arr[r] > arr[r + 1]:
                        r += 1
                    # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, r - l + 1)
                else:
                    r += 1
            l = r
        return ans

Solution = SolutionV1
