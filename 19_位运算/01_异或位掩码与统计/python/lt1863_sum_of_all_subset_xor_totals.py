# LeetCode 1863 · 找出所有子集的异或总和再求和 / Sum of All Subset XOR Totals · Easy
# 配套笔记  ../LT_1863_位运算_找出所有子集的异或总和再求和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3]] → 6
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #890
# https://leetcode.cn/problems/sum-of-all-subset-xor-totals/
# 二进制枚举、DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1863.Sum%20of%20All%20Subset%20XOR%20Totals/README.md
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

# 解法 1 · 二进制枚举
# 求所有子集异或和的总和。 $n≤ 12$，子集只有 $2^n$ 个，枚举可以通过。 用掩码 $i\in[0,2^n)$ 表示子集，按位把选中元素异或起来并累加。实现无需递归。 我们可以用二进制枚举的方法，枚举出所有的子集，然后计算每个子集的异或总和。 具体地，我们在 $[0, 2^n)$ 的范围内枚举 $i$，其中 $n$ 是数组 $nums$ 的长度。如果 $i$ 的二进制表示的第 $j$ 位为 $1$，那么代表着 $nums$ 的第 $j$ 个元素在当前枚举的子集中；如果第 $j$ 位为 $0$，那么代表着 $nums$ 的第 $j$ 个元素不在当前枚举的子集中。我们可以根据 $i$ 的二进制表示，得到当前子集对应的异或总和，将其加到答案中即可。
# 时间复杂度 O(n 2^n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1863.Sum%20of%20All%20Subset%20XOR%20Totals/README.md
class SolutionV1:
    def subsetXORSum(self, nums: list[int]) -> int:
        ans, n = 0, len(nums)
        for i in range(1 << n):
            s = 0
            for j in range(n):
                # 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                if i >> j & 1:
                    s ^= nums[j]
            # 2. 本轮对 ans 的贡献是 s。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += s
        return ans

# 解法 2 · DFS
# 以 dfs(i + 1, s) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 方法一用整数掩码，需要再开一层循环检查每一位。也可以 DFS：对第 $i$ 个元素选择「不选」或「异或进去」，到达末尾把当前异或和加入答案。时间同阶，写成选或不选更直观。 我们也可以使用深度优先搜索的方法，枚举出所有的子集，然后计算每个子集的异或总和。 我们设计一个函数 $dfs(i, s)$，其中 $i$ 表示当前搜索到数组 $nums$ 的第 $i$ 个元素， $s$ 表示当前子集的异或总和。初始时， $i=0$, $s=0$。在搜索的过程中，每次我们都有两种选择： - 将 $nums$ 的第 $i$ 个元素加入当前子集，即 $dfs(i+1, s \oplus nums[i])$； - 将 $nums$ 的第 $i$ 个元素不加入当前子集，即 $dfs(i+1, s)$。 当我们搜索完数组 $nums$ 的所有元素时，即 $i=n$ 时，当前子集的异或总和为 $s$，将其加到答案中即可。
# 时间复杂度 O(2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1863.Sum%20of%20All%20Subset%20XOR%20Totals/README.md
class SolutionV2:
    def subsetXORSum(self, nums: list[int]) -> int:
        def dfs(i: int, s: int):
            nonlocal ans
            if i >= len(nums):
                # 本轮对 ans 的贡献是 s。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += s
                return
            dfs(i + 1, s)
            dfs(i + 1, s ^ nums[i])

        ans = 0
        dfs(0, 0)
        return ans

Solution = SolutionV1



# 解法 3 · 位运算 (优化)
# Each bit position in any number contributes independently to the XOR totals. For any bit that is set in at least one number, exactly half of all subsets will have that bit set in their XOR result (because each element either flips the bit or not, and the combinations balance out). The OR of all numbers gives us all bits that appear in at least one element. Each such bit contributes its value multiplied by `2^(n-1)` subsets.
# 时间: O(n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-all-subset-xor-totals.md
class SolutionV3:
    def subsetXORSum(self, nums: List[int]) -> int:
        res = 0
        for num in nums:
            res |= num
        return res << (len(nums) - 1)
