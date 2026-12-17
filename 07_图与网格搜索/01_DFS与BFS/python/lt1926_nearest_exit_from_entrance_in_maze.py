# LeetCode 1926 · 迷宫中离入口最近的出口 / Nearest Exit from Entrance in Maze · Medium
# 配套笔记  ../LT_1926_图与网格搜索_迷宫中离入口最近的出口.md
# 四方向最近出口，入口本身不能算出口。
# 手算样例 1（参数列表 → 参考结果）  [[["+","+",".","+"],[".",".",".","+"],["+","+","+","."]],[1,2]] → 1
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #310
# https://leetcode.cn/problems/nearest-exit-from-entrance-in-maze/
# BFS、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1926.Nearest%20Exit%20from%20Entrance%20in%20Maze/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/56/b/1926.md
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

# 解法 1 · BFS
# 最近出口是无权网格最短路。DFS 或按路径长度排序都不如按层扩展稳定。入口本身若在边界上也不算出口。 从入口 BFS，把走过的空格改为墙以免再入队。首次走到边界空格时的层数即为答案；队列空则不可达。 层内先弹出再扩四邻，保证步数按距离递增。 我们可以从入口开始，进行广度优先搜索，每次搜索到一个新的空格子，就将其标记为已访问，并将其加入队列，直到找到一个边界上的空格子，返回步数。 具体地，我们定义一个队列 $q$，初始时我们将 $entrance$ 加入队列。定义一个变量 $ans$ 记录步数，初始为 $1$。然后我们开始进行广度优先搜索，每一轮我们取出队列中的所有元素，遍历这些元素，对于每个元素，我们尝试向四个方向移动，如果移动后的位置是一个空格子，我们将其加入队列，并将其标记为已访问。如果移动后的位置是边界上的空格子，我们返回 $ans$。如果队列为空，我们返回 $-1$。这一轮搜索结束后，我们将 $ans$ 加一，继续进行下一轮搜索。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是迷宫的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1926.Nearest%20Exit%20from%20Entrance%20in%20Maze/README.md
class SolutionV1:
    def nearestExit(self, maze: list[list[str]], entrance: list[int]) -> int:
        m, n = len(maze), len(maze[0])
        i, j = entrance
        # 1. 样例 1 中的一步  i=1, j=2 → q=[(1,2)]。
        q = deque([(i, j)])
        maze[i][j] = "+"
        ans = 0
        while q:
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
            for _ in range(len(q)):
                i, j = q.popleft()
                for a, b in [[0, -1], [0, 1], [-1, 0], [1, 0]]:
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and maze[x][y] == ".":
                        if x == 0 or x == m - 1 or y == 0 or y == n - 1:
                            return ans
                        q.append((x, y))
                        maze[x][y] = "+"
        return -1

# 解法 2 · 逐项维护状态
# 首先，请先学会更简单的二叉树 BFS，讲解请看【基础算法精讲 13】，本文用双列表实现。 网格图 BFS 与二叉树 BFS 的区别是，二叉树只会往下访问左右儿子，不会往上访问父节点；而网格图存在左右横跳的可能，我们要避免重复访问之前访问过的格子。 为此，我们可以在格子坐标 $(i,j)$ 入队前，用一个二维布尔数组 $vis$ 标记 $vis[i][j] = true$。 这样做的好处是，如果发现要入队的格子坐标的 $vis[i][j] = true$，那么就不入队。 这可以避免反复横跳，或者重复访问之前访问过的格子。也能保证队列（列表）中没有重复的格子坐标。
# 时间复杂度：O(mn)，其中 m 和 n 分别为 maze 的行数和列数。 空间复杂度：O(mn)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/56/b/1926.md
class SolutionV2:
    def nearestExit(self, maze: List[List[str]], entrance: List[int]) -> int:
        m, n = len(maze), len(maze[0])
        vis = [[False] * n for _ in range(m)]

        sx, sy = entrance  # 起点
        vis[sx][sy] = True  # 访问标记
        q = [(sx, sy)]

        ans = 1
        while q:
            tmp = q
            q = []
            for i, j in tmp:
                # 注意起点不算终点，不能在这里判断 (i,j) 是不是终点
                for x, y in (i, j - 1), (i, j + 1), (i - 1, j), (i + 1, j):  # 访问相邻的格子
                    if 0 <= x < m and 0 <= y < n and maze[x][y] == '.' and not vis[x][y]:  # 之前没有访问过
                        if x == 0 or y == 0 or x == m - 1 or y == n - 1:  # 到达终点
                            return ans
                        vis[x][y] = True  # 访问标记
                        q.append((x, y))
            # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return -1  # 无法到达终点

Solution = SolutionV1



# 解法 3 · bi-广度优先搜索 solution
# 时间 O(m * n)，空间 O(m + n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/nearest-exit-from-entrance-in-maze.cpp
# Time:  O(m * n)
# Space: O(m + n)

# bi-bfs solution
class SolutionV3(object):
    def nearestExit(self, maze, entrance):
        """
        :type maze: List[List[str]]
        :type entrance: List[int]
        :rtype: int
        """
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(0, 1), (1, 0), (0, -1), (-1, 0)]
        visited = ' '
        entrance = tuple(entrance)
        left = set([entrance])
        right = set([(r, 0) for r in range(len(maze)-1) if maze[r][0] == '.' and (r, 0) != entrance] +
                    [(len(maze)-1, c) for c in range(len(maze[0])-1) if maze[len(maze)-1][c] == '.' and (len(maze)-1, c) != entrance] +
                    [(r, len(maze[0])-1) for r in reversed(range(1, len(maze))) if maze[r][len(maze[0])-1] == '.' and (r, len(maze[0])-1) != entrance] +
                    [(0, c) for c in reversed(range(1, len(maze[0]))) if maze[0][c] == '.' and (0, c) != entrance])
        steps = 0
        while left:
            for (r, c) in left:
                maze[r][c] = visited
            new_left = set()
            for (r, c) in left:
                if (r, c) in right: 
                    return steps
                for dr, dc in directions:
                    nr, nc = r+dr, c+dc
                    if not (0 <= nr < len(maze) and
                            0 <= nc < len(maze[0]) and
                            maze[nr][nc] == '.'):
                        continue
                    new_left.add((nr, nc))
            left = new_left
            steps += 1
            if len(left) > len(right): 
                left, right = right, left
        return -1


