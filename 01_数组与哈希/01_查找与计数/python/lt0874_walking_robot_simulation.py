# LeetCode 874 · 模拟行走机器人 / Walking Robot Simulation · Medium
# 配套笔记  ../LT_0874_数组与哈希_模拟行走机器人.md
# 手算样例 1（参数列表 → 参考结果）  [[4,-1,3],[]] → 25
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1591
# https://leetcode.cn/problems/walking-robot-simulation/
# 哈希表 + 模拟、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0874.Walking%20Robot%20Simulation/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/94/b/874.md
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

# 解法 1 · 哈希表 + 模拟
# 机器人按指令转向或前进，障碍物挡住一步则停在原地。指令与障碍均 $≤ 10^4$，逐步模拟即可，但障碍查询必须 $O(1)$。 障碍放入集合，方向用循环数组。前进时每一步先看下一格是否在集合中，更新最远欧氏距离平方。
# 时间复杂度 O(C × n + m)，空间复杂度 O(m)。其中 C 表示每次可以移动的最大步数，而 n 和 m 分别表示数组 commands 和数组 obstacles 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0874.Walking%20Robot%20Simulation/README.md
class SolutionV1:
    def robotSim(self, commands: list[int], obstacles: list[list[int]]) -> int:
        dirs = (0, 1, 0, -1, 0)
        s = {(x, y) for x, y in obstacles}
        ans = k = 0
        x = y = 0
        for c in commands:
            if c == -2:
                k = (k + 3) % 4
            elif c == -1:
                k = (k + 1) % 4
            else:
                for _ in range(c):
                    nx, ny = x + dirs[k], y + dirs[k + 1]
                    if (nx, ny) in s:
                        break
                    x, y = nx, ny
                    # ans 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                    ans = max(ans, x * x + y * y)
        return ans

# 解法 2 · 哈希集合
# 总体思路：模拟机器人行走的过程。一步一步走，如果下一步是障碍物，则停止移动，继续执行下一个命令。 怎么表示机器人移动的方向？ 我们可以用一个向量数组 $$ dirs = [(0, 1), (1, 0), (0, -1), (-1, 0)] $$ 分别表示顺时针的上右下左（北东南西）四个方向。 用一个下标 $k$ 表示当前机器人的方向为 $dirs[k]$，初始 $k=0$，表示初始方向为上。 - 右转：也就是顺时针转 $90^\circ$，把 $k$ 增加一。如果 $k=4$，则绕回到 $dirs$ 数组的最左边，即 $k$ 更新为 $0$。我们可以把 $k$ 统一更新为 $(k+1)\bmod 4$，这样可以兼容 $k=3$ 加一后变成 $0$ 的情况。 - 左转：也就是逆时针转 $90^\circ$，把 $k$ 减少一。如果 $k=0$，则绕回到 $dirs$ 数组的最右边，即 $k$ 更新为 $3$。
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/94/b/874.md
DIRSV2 = (0, 1), (1, 0), (0, -1), (-1, 0)  # 上右下左（顺时针）

class SolutionV2:
    def robotSim(self, commands: List[int], obstacles: List[List[int]]) -> int:
        obstacle_set = set(map(tuple, obstacles))
        ans = x = y = k = 0
        for c in commands:
            if c == -1:  # 右转
                k = (k + 1) % 4
            elif c == -2:  # 左转
                k = (k + 3) % 4
            else:  # 直行
                while c > 0 and (x + DIRSV2[k][0], y + DIRSV2[k][1]) not in obstacle_set:
                    x += DIRSV2[k][0]
                    y += DIRSV2[k][1]
                    c -= 1
                # ans 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                ans = max(ans, x * x + y * y)
        return ans

Solution = SolutionV1
