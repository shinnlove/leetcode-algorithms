# LeetCode 1186 · 删除一次得到子数组最大和 / Maximum Subarray Sum with One Deletion · Medium
# 配套笔记  ../LT_1186_动态规划_删除一次得到子数组最大和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,-2,0,3]] → 4
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #810
# https://leetcode.cn/problems/maximum-subarray-sum-with-one-deletion/
# 预处理 + 枚举、$O(1)$ 动态规划、三、递归 + 记录返回值 = 记忆化搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1186.Maximum%20Subarray%20Sum%20with%20One%20Deletion/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1186.%20Maximum%20Subarray%20Sum%20with%20One%20Deletion
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/153/c/1186.md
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
# 子数组至多删一个元素。Kadane 给出以某端为界的最大子段和；不删时答案即这些值的最大。删 $arr[i]$ 时，左侧以 $i-1$ 结尾的最大段与右侧以 $i+1$ 开头的最大段相加。两端预处理 $left$、 $right$ 后枚举删除点即可，两端元素无法作为「中间删除」。 我们可以先预处理出数组 $arr$ 以每个元素结尾和开头的最大子数组和，分别存入数组 $left$ 和 $right$ 中。 如果我们不删除任何元素，那么最大子数组和就是 $left[i]$ 或 $right[i]$ 中的最大值；如果我们删除一个元素，我们可以枚举 $[1..n-2]$ 中的每个位置 $i$，计算 $left[i-1] + right[i+1]$ 的值，取最大值即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1186.Maximum%20Subarray%20Sum%20with%20One%20Deletion/README.md
class SolutionV1:
    def maximumSum(self, arr: list[int]) -> int:
        n = len(arr)
        # 1. 样例 1 中的一步  n=4 → left=[0,0,0,0]。
        left = [0] * n
        right = [0] * n
        s = 0
        for i, x in enumerate(arr):
            s = max(s, 0) + x
            left[i] = s
        s = 0
        for i in range(n - 1, -1, -1):
            s = max(s, 0) + arr[i]
            right[i] = s
        ans = max(left)
        for i in range(1, n - 1):
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, left[i - 1] + right[i + 1])
        return ans

# 解法 2 · $O(1)$ 动态规划
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1186.%20Maximum%20Subarray%20Sum%20with%20One%20Deletion
class SolutionV2:
  # Similar to 53. Maximum Subarray
  def maximumSum(self, arr: list[int]) -> int:
    # dp[0][i] := the maximum sum subarray ending in i (no deletion)
    # dp[1][i] := the maximum sum subarray ending in i (at most 1 deletion)
    dp = [[0] * len(arr) for _ in range(2)]

    dp[0][0] = arr[0]
    dp[1][0] = arr[0]
    for i in range(1, len(arr)):
      # 写入 dp[0][i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
      dp[0][i] = max(arr[i], dp[0][i - 1] + arr[i])
      dp[1][i] = max(arr[i], dp[1][i - 1] + arr[i], dp[0][i - 1])

    return max(dp[1])

# 解法 3 · 三、递归 + 记录返回值 = 记忆化搜索
# 以 dfs(i - 1, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 详见 动态规划入门：从记忆化搜索到递推【基础算法精讲 17】 最暴力的做法是枚举子数组的左右端点，以及要删除的元素。这种做法显然会超时。 保留「枚举子数组的右端点」这一想法，看看有没有可以优化的地方。 对于示例 1 中的数组 $[1,-2,0,3]$，假设元素和最大的连续子数组的右端点下标是 $3$。那么原问题为：「子数组的右端点下标是 $3$，且至多删除一个数，子数组元素和的最大值是多少？」 这个原问题可以拆分成两个问题： 1. 子数组的右端点下标是 $3$，且不能删除数字，子数组元素和的最大值是多少？ - 如果子数组长度为 $1$，那么子数组就是 $[3]$。
# 时间复杂度：O(n)，其中 n 为 arr 的长度。动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题中状态个数等于 O(n)，单个状态的计算时间为 O(1)，所以动态规划的时间复杂度为 O(n)。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/153/c/1186.md
class SolutionV3:
    def maximumSum(self, arr: List[int]) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache  # 缓存装饰器，避免重复计算 dfs（一行代码实现记忆化）
        def dfs(i: int, j: int) -> int:
            if i < 0:
                return -inf  # 子数组至少要有一个数，不合法
            if j == 0:
                return max(dfs(i - 1, 0), 0) + arr[i]
            return max(dfs(i - 1, 1) + arr[i], dfs(i - 1, 0))

        return max(max(dfs(i, 0), dfs(i, 1)) for i in range(len(arr)))

Solution = SolutionV1
