# LeetCode 1458 · 两个子序列的最大点积 / Max Dot Product of Two Subsequences · Hard
# 配套笔记  ../LT_1458_动态规划_两个子序列的最大点积.md
# 动态规划：子序列须非空，元素可正可负， m,n\le 500。若按 LCS 只取正贡献会漏掉「只能选一对负数乘积」的情形。
# 手算样例 1（参数列表 → 参考结果）  [[2,1,-2,5],[3,0,-6]] → 18
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #791
# https://leetcode.cn/problems/max-dot-product-of-two-subsequences/
# 动态规划、三、递归搜索 + 保存递归返回值 = 记忆化搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1458.Max%20Dot%20Product%20of%20Two%20Subsequences/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/190/d/1458.md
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

# 解法 1 · 动态规划
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 子序列须非空，元素可正可负， $m,n≤ 500$。若按 LCS 只取正贡献会漏掉「只能选一对负数乘积」的情形。 $f[i][j]$ 表示两数组前缀的最大点积：可丢掉 $nums1[i-1]$ 或 $nums2[j-1]$，也可强制配对，并允许丢弃此前的负前缀（ $max(0,f[i-1][j-1])+x· y$）。初值 $-\infty$ 保证至少选一对。 我们定义 $f[i][j]$ 表示 $nums1$ 的前 $i$ 个元素和 $nums2$ 的前 $j$ 个元素构成的两个子序列的最大点积。初始时 $f[i][j] = -\infty$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1458.Max%20Dot%20Product%20of%20Two%20Subsequences/README.md
class SolutionV1:
    def maxDotProduct(self, nums1: list[int], nums2: list[int]) -> int:
        m, n = len(nums1), len(nums2)
        f = [[-inf] * (n + 1) for _ in range(m + 1)]
        for i, x in enumerate(nums1, 1):
            for j, y in enumerate(nums2, 1):
                v = x * y
                # 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = max(f[i - 1][j], f[i][j - 1], max(0, f[i - 1][j - 1]) + v)
        return f[m][n]

# 解法 2 · 三、递归搜索 + 保存递归返回值 = 记忆化搜索
# 以 dfs(i - 1, j - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 为方便描述，下文把 $nums_1$ 和 $nums_2$ 简称为 $a$ 和 $b$。 在示例 1 中，我们要解决的问题（原问题）是： - 从 $a=[2,1,-2,5]$ 和 $b=[3,0,-6]$ 中选两个长度相等的非空子序列 $c$ 和 $d$，计算 $c$ 和 $d$ 的点积的最大值。 ⚠注意：选出的子序列必须是非空的。 考虑从右往左选数字，用「选或不选」分类讨论： - 选 $a[3]$ 和 $b[2]$，需要解决的子问题为：从 $a=[2,1,-2]$ 和 $b=[3,0]$ 中选两个长度相等的子序列，计算两个子序列点积的最大值。由于我们选了元素，所以子序列可以为空。但这样思考的话，子问题就和原问题不相似了。为了保证子问题和原问题相似，我们可以再细分为两种情况： - 选 $a[3]$ 和 $b[2]$，且前面不再选数字。这意味着点积就是 $a[3]· b[2]$。 - 选 $a[3]$ 和 $b[2]$，且前面还要选数字。
# 时间复杂度：O(nm)，其中 n 是 nums_1 的长度，m 是 nums_2 的长度。由于每个状态只会计算一次，动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题状态个数等于 O(nm)，单个状态的计算时间为 O(1)，所以总的时间复杂度为 O(nm)。 空间复杂度：O(nm)。保存多少状态，就需要多少空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/190/d/1458.md
class SolutionV2:
    def maxDotProduct(self, nums1: List[int], nums2: List[int]) -> int:
        # 返回从 nums1[:i+1] 和 nums2[:j+1] 中选两个长度相同的【非空】子序列的最大点积
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache  # 缓存装饰器，避免重复计算 dfs（一行代码实现记忆化）
        def dfs(i: int, j: int) -> int:
            if i < 0 or j < 0:
                # 其中一个数组没有元素，无法选出非空子序列
                return -inf  # 下面计算 max 不会取到无解情况

            # 选 nums1[i] 和 nums2[j]
            # 和前面的子序列拼起来，或者不拼（作为子序列的第一个数）
            res1 = max(dfs(i - 1, j - 1), 0) + nums1[i] * nums2[j]

            # 不选 nums1[i]
            res2 = dfs(i - 1, j)

            # 不选 nums2[j]
            res3 = dfs(i, j - 1)

            return max(res1, res2, res3)

        return dfs(len(nums1) - 1, len(nums2) - 1)

Solution = SolutionV1
