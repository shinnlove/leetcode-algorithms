# LeetCode 3661 · 可以被机器人摧毁的最大墙壁数目 / Maximum Walls Destroyed by Robots · Hard
# 配套笔记  ../LT_3661_二分查找_可以被机器人摧毁的最大墙壁数目.md
# 手算样例 1（参数列表 → 参考结果）  [[4],[3],[1,10]] → 1
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1735
# https://leetcode.cn/problems/maximum-walls-destroyed-by-robots/
# 记忆化搜索、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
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
# 每个机器人射向左或向右，射程受自身 $distance$ 与相邻机器人阻挡。枚举方向为 $2^n$，不可行。 按位置排序后，第 $i$ 个的选择只与第 $i+1$ 个的方向有关。令 $dfs(i,j)$ 为考虑完 $i$ 且下一个方向为 $j$ 时的最大摧毁数。 向左时左端被上一机器人挡住；向右时右端被下一机器人（及其若向左射出的射程）挡住。墙上二分统计区间内的墙数，记忆化避免重复状态。
# 时间复杂度 O(n log n + m log m)，空间复杂度 O(n)。其中 n 和 m 分别是机器人和墙壁的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
class SolutionV1:
    def maxWalls(self, robots: list[int], distance: list[int], walls: list[int]) -> int:
        n = len(robots)
        arr = sorted(zip(robots, distance), key=lambda x: x[0])
        # 1. 先使 walls 有序，后面的二分才能根据中点判断整侧元素。
        walls.sort()

        # 2. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i < 0:
                return 0
            # 3. 样例 1 中的一步  arr[0][0]=4, i=0, arr[0][1]=3 → left=1。
            left = arr[i][0] - arr[i][1]
            if i > 0:
                # 4. left 是滚动维护的历史最大值。新候选 arr[i - 1][0] + 1 不能改进时保留原值。
                left = max(left, arr[i - 1][0] + 1)
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            l = bisect_left(walls, left)
            r = bisect_left(walls, arr[i][0] + 1)
            ans = dfs(i - 1, 0) + r - l
            right = arr[i][0] + arr[i][1]
            if i + 1 < n:
                if j == 0:
                    right = min(right, arr[i + 1][0] - arr[i + 1][1] - 1)
                else:
                    right = min(right, arr[i + 1][0] - 1)
            l = bisect_left(walls, arr[i][0])
            r = bisect_left(walls, right + 1)
            ans = max(ans, dfs(i - 1, 1) + r - l)
            return ans

        ans = dfs(n - 1, 1)
        dfs.cache_clear()
        return ans

# 解法 2 · 动态规划
# 每个机器人射向左或向右，射程受自身 $distance$ 与相邻机器人阻挡。枚举方向为 $2^n$，在 $n≤ 10^5$ 时不可行。 按位置排序后，第 $i$ 个机器人的可达区间只与第 $i+1$ 个的方向有关。 $f[i][j]$ 表示处理到第 $i$ 个、且下一个方向为 $j$ 时的最大摧毁数，它取向左一枪加上 $f[i-1][0]$ 与向右一枪加上 $f[i-1][1]$ 中的较大值。 按这个递推做深度优先搜索仍会连成 $n$ 层调用，栈放不下。我们从 $i=0$ 起依次填这两列状态，并用二分统计被截断区间里的墙数。
# 时间复杂度 O(n log n + m log m + n log m)，空间复杂度 O(n)。其中 n 和 m 分别是机器人和墙壁的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
class SolutionV2:
    def maxWalls(self, robots: list[int], distance: list[int], walls: list[int]) -> int:
        n = len(robots)
        arr = sorted(zip(robots, distance), key=lambda x: x[0])
        # 1. 先使 walls 有序，后面的二分才能根据中点判断整侧元素。
        walls.sort()
        f = [[0, 0] for _ in range(n)]
        for i in range(n):
            for j in range(2):
                left = arr[i][0] - arr[i][1]
                if i:
                    # 2. left 是滚动维护的历史最大值。新候选 arr[i - 1][0] + 1 不能改进时保留原值。
                    left = max(left, arr[i - 1][0] + 1)
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                l = bisect_left(walls, left)
                # 3. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
                r = bisect_left(walls, arr[i][0] + 1)
                ans = (f[i - 1][0] if i else 0) + r - l
                right = arr[i][0] + arr[i][1]
                if i + 1 < n:
                    if j == 0:
                        right = min(right, arr[i + 1][0] - arr[i + 1][1] - 1)
                    else:
                        right = min(right, arr[i + 1][0] - 1)
                l = bisect_left(walls, arr[i][0])
                r = bisect_left(walls, right + 1)
                ans = max(ans, (f[i - 1][1] if i else 0) + r - l)
                f[i][j] = ans
        return f[n - 1][1]

Solution = SolutionV1



# 解法 3 · 四、1:1 翻译成递推
# - 时间复杂度：$O(nlog n + mlog m + nlog m)$，其中 $n$ 是 $robots$ 的长度，$m$ 是 $walls$ 的长度。 - 空间复杂度：$O(n)$。忽略排序的栈开销。 由于随着 $i$ 变大，二分查找中的 $left,cur,right$ 也随之变大，我们可以用双指针（多指针）优化。这样算法瓶颈就在排序上了。
# 时间复杂度：O(nlog n + mlog m)，其中 n 是 robots 的长度，m 是 walls 的长度。瓶颈在排序上。 空间复杂度：O(n)。忽略排序的栈开销。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/464/d/README.md
minV3 = lambda a, b: b if b < a else a
maxV3 = lambda a, b: b if b > a else a

class SolutionV3:
    def maxWalls(self, robots: List[int], distance: List[int], walls: List[int]) -> int:
        n, m = len(robots), len(walls)
        a = [(0, 0)] + sorted(zip(robots, distance), key=lambda p: p[0]) + [(inf, 0)]
        # 1. 先使 walls 有序，后面的二分才能根据中点判断整侧元素。
        walls.sort()

        f0 = f1 = left = cur = right0 = right1 = 0
        for i in range(1, n + 1):
            x, d = a[i]

            # 往左射，墙的坐标范围为 [left_x, x]
            left_x = maxV3(x - d, a[i - 1][0] + 1)  # +1 表示不能射到左边那个机器人
            while left < m and walls[left] < left_x:
                left += 1
            while cur < m and walls[cur] < x:
                # 2. 本轮对 cur 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cur += 1
            cur1 = cur
            if cur < m and walls[cur] == x:
                cur += 1
            left_res = f0 + cur - left  # 下标在 [left, cur-1] 中的墙都能摧毁

            # 往右射，右边那个机器人往左射，墙的坐标范围为 [x, right_x]
            x2, d2 = a[i + 1]
            right_x = minV3(x + d, x2 - d2 - 1)  # -1 表示不能射到右边那个机器人
            while right0 < m and walls[right0] <= right_x:
                right0 += 1
            f0 = maxV3(left_res, f1 + right0 - cur1)  # 下标在 [cur1, right0-1] 中的墙都能摧毁

            # 往右射，右边那个机器人往右射，墙的坐标范围为 [x, right_x]
            right_x = minV3(x + d, x2 - 1)  # -1 表示不能射到右边那个机器人
            while right1 < m and walls[right1] <= right_x:
                right1 += 1
            f1 = maxV3(left_res, f1 + right1 - cur1)  # 下标在 [cur1, right1-1] 中的墙都能摧毁
        return f1
