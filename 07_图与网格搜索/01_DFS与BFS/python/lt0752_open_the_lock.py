# LeetCode 752 · 打开转盘锁 / Open the Lock · Medium
# 配套笔记  ../LT_0752_图与网格搜索_打开转盘锁.md
# 转盘状态有禁用点，用状态字符串或整数编码。
# 手算样例 1（参数列表 → 参考结果）  [["0201","0101","0102","1212","2002"],"0202"] → 6
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #275
# https://leetcode.cn/problems/open-the-lock/
# 朴素 BFS、双向 BFS、A\*算法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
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

# 解法 1 · 朴素 BFS
# 四位转盘每次转动一位，避开死亡数字，求到目标的最少步数。状态空间 $10^4$，每点至多 $8$ 个邻居，最短路即 BFS。 死亡数字与已访问点一并加入集合，避免入队。起点本身若在死亡集合中则无解；目标为 `0000` 则零步。 按层扩展，邻居由四位各自 $\pm 1$（环形）生成。第一次到达目标的层数即答案。 直接用朴素 BFS。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
# 时间 O(V·d²)，空间 O(V·d)，V<=10^d、d=4；两种 BFS 最坏相同。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
class SolutionV1:
    def openLock(self, deadends: list[str], target: str) -> int:
        def next(s):
            res = []
            s = list(s)
            for i in range(4):
                c = s[i]
                s[i] = '9' if c == '0' else str(int(c) - 1)
                res.append(''.join(s))
                s[i] = '0' if c == '9' else str(int(c) + 1)
                res.append(''.join(s))
                s[i] = c
            return res

        if target == '0000':
            return 0
        s = set(deadends)
        if '0000' in s:
            return -1
        q = deque(['0000'])
        s.add('0000')
        ans = 0
        while q:
            # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
            for _ in range(len(q)):
                p = q.popleft()
                for t in next(p):
                    if t == target:
                        return ans
                    if t not in s:
                        q.append(t)
                        s.add(t)
        return -1

# 解法 2 · 双向 BFS
# 单向 BFS 可能扩展近半个状态空间。起点与终点已知，两端同时扩展，在中间相遇即可得到最短路，队列更短。 每次选当前更小的一侧扩一层；若邻居已在对侧出现，步数相加即答案。死亡数字两侧都跳过。 本题也可以用双向 BFS 优化搜索空间，从而提升效率。 双向 BFS 是 BFS 常见的一个优化方法，主要实现思路如下： 1. 创建两个队列 q1, q2 分别用于“起点 -> 终点”、“终点 -> 起点”两个方向的搜索； 2. 创建两个哈希表 m1, m2 分别记录访问过的节点以及对应的扩展次数（步数）； 3. 每次搜索时，优先选择元素数量较少的队列进行搜索扩展，如果在扩展过程中，搜索到另一个方向已经访问过的节点，说明找到了最短路径； 4. 只要其中一个队列为空，说明当前方向的搜索已经进行不下去了，说明起点到终点不连通，无需继续搜索。
# 时间 O(V·d²)，空间 O(V·d)，V<=10^d、d=4；两种 BFS 最坏相同。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
class SolutionV2:
    def openLock(self, deadends: list[str], target: str) -> int:
        def next(s):
            res = []
            s = list(s)
            for i in range(4):
                c = s[i]
                s[i] = '9' if c == '0' else str(int(c) - 1)
                res.append(''.join(s))
                s[i] = '0' if c == '9' else str(int(c) + 1)
                res.append(''.join(s))
                s[i] = c
            return res

        def extend(m1, m2, q):
            # 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                p = q.popleft()
                step = m1[p]
                for t in next(p):
                    if t in s or t in m1:
                        continue
                    if t in m2:
                        return step + 1 + m2[t]
                    m1[t] = step + 1
                    q.append(t)
            return -1

        def bfs():
            m1, m2 = {"0000": 0}, {target: 0}
            q1, q2 = deque(['0000']), deque([target])
            while q1 and q2:
                t = extend(m1, m2, q1) if len(q1) <= len(q2) else extend(m2, m1, q2)
                if t != -1:
                    return t
            return -1

        if target == '0000':
            return 0
        s = set(deadends)
        if '0000' in s:
            return -1
        return bfs()

# 解法 3 · A\*算法
# 双向 BFS 仍均匀扩展。每位到目标的环形距离之和是可采纳启发，A* 用 $dist+f$ 作堆键，终点首次出堆即为最短路。 $f$ 不超过真实剩余步数（忽略死亡数字），因此可采纳。死亡格不扩展；松弛时更新 $dist$ 并入堆。
# 时间保守 O(V·d² log V)，空间 O(V·d)，V<=10^d、d=4；启发式为各转盘最短转动距离之和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
class SolutionV3:
    def openLock(self, deadends: list[str], target: str) -> int:
        def next(s):
            res = []
            s = list(s)
            for i in range(4):
                c = s[i]
                s[i] = '9' if c == '0' else str(int(c) - 1)
                res.append(''.join(s))
                s[i] = '0' if c == '9' else str(int(c) + 1)
                res.append(''.join(s))
                s[i] = c
            return res

        def f(s):
            ans = 0
            for i in range(4):
                a = ord(s[i]) - ord('0')
                b = ord(target[i]) - ord('0')
                # 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                if a > b:
                    a, b = b, a
                ans += min(b - a, a + 10 - b)
            return ans

        if target == '0000':
            return 0
        s = set(deadends)
        if '0000' in s:
            return -1
        start = '0000'
        q = [(f(start), start)]
        dist = {start: 0}
        while q:
            _, state = heappop(q)
            if state == target:
                return dist[state]
            for t in next(state):
                if t in s:
                    continue
                if t not in dist or dist[t] > dist[state] + 1:
                    dist[t] = dist[state] + 1
                    heappush(q, (dist[t] + f(t), t))
        return -1

Solution = SolutionV1
