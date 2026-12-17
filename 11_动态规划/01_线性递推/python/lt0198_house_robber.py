# LeetCode 198 · 打家劫舍 / House Robber · Medium
# 配套笔记  ../LT_0198_动态规划_打家劫舍.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1]] → 4
# 自测  [2,1,1,2] 中选择首尾得到 4。跳过当前房子只前进一步，选择它则必须跳过紧邻的下一间。
# 11_动态规划 / 01_线性递推 · 全局 #22
# https://leetcode.cn/problems/house-robber/
# 记忆化搜索、动态规划、动态规划（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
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

# 解法 1 · 记忆化搜索
# 以 dfs(i + 2) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 相邻房屋不能都偷，求最大金额。枚举子集要检查相邻约束，房屋数虽不大，重叠子问题很多。从第 $i$ 间出发：偷则跳到 $i+2$，不偷则到 $i+1$，取较大者。记忆化后每个下标只算一次。 我们设计一个函数 $dfs(i)$，表示从第 $i$ 间房屋开始偷窃能够得到的最高金额。那么答案即为 $dfs(0)$。 函数 $dfs(i)$ 的执行过程如下： - 如果 $i ≥ len(nums)$，表示所有房屋都被考虑过了，直接返回 $0$； - 否则，考虑偷窃第 $i$ 间房屋，那么 $dfs(i) = nums[i] + dfs(i+2)$；不偷窃第 $i$ 间房屋，那么 $dfs(i) = dfs(i+1)$。 - 返回 $max(nums[i] + dfs(i+2), dfs(i+1))$。 为了避免重复计算，我们使用记忆化搜索的方法，将 $dfs(i)$ 的结果保存在一个数组或哈希表中，每次计算前先查询是否已经计算过，如果计算过直接返回结果。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
class SolutionV1:
    def rob(self, nums: list[int]) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int) -> int:
            if i >= len(nums):
                return 0
            return max(nums[i] + dfs(i + 2), dfs(i + 1))

        return dfs(0)

# 解法 2 · 动态规划
# 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一是递归。 $f[i]$ 表示前 $i$ 间的最大金额，转移只看「偷第 $i$ 间则加 $f[i-2]$，否则继承 $f[i-1]$」，自底向上填表。 我们定义 $f[i]$ 表示前 $i$ 间房屋能偷窃到的最高总金额，初始时 $f[0]=0$, $f[1]=nums[0]$。 考虑 $i \gt 1$ 的情况，第 $i$ 间房屋有两个选项： - 不偷窃第 $i$ 间房屋，偷窃总金额为 $f[i-1]$； - 偷窃第 $i$ 间房屋，偷窃总金额为 $f[i-2]+nums[i-1]$； 因此，我们可以得到状态转移方程： $$ f[i]= \begin{cases} 0, & i=0 \\ nums[0], & i=1 \\ max(f[i-1],f[i-2]+nums[i-1]), & i \gt 1 \end{cases} $$ 最终的答案即为 $f[n]$，其中 $n$ 是数组的长度。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
class SolutionV2:
    def rob(self, nums: list[int]) -> int:
        n = len(nums)
        f = [0] * (n + 1)
        f[1] = nums[0]
        for i in range(2, n + 1):
            # 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i - 1], f[i - 2] + nums[i - 1])
        return f[n]

# 解法 3 · 动态规划（空间优化）
# 方法二的 $f[i]$ 只依赖前两项，两个变量滚动即可，空间降为 $O(1)$。
# 我们注意到，当 i \gt 2 时， f[i] 只和 f[i-1] 与 f[i-2] 有关，因此我们可以使用两个变量代替数组，将空间复杂度降到 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
class SolutionV3:
    def rob(self, nums: list[int]) -> int:
        f = g = 0
        for x in nums:
            f, g = max(f, g), f + x
        return max(f, g)

Solution = SolutionV1
