# LeetCode 2751 · 机器人碰撞 / Robot Collisions · Hard
# 配套笔记  ../LT_2751_栈与队列_机器人碰撞.md
# 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1],[2,17,9,15,10],"RRRRR"] → [2,17,9,15,10]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1480
# https://leetcode.cn/problems/robot-collisions/
# 栈模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2751.Robot%20Collisions/README.md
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

# 解法 1 · 栈模拟
# 同一直线上的机器人相向碰撞，健康度较小者消失、较大者减一，相同则同归于尽，求按原顺序剩下的健康度。按时间模拟碰撞需要处理多对相遇，坐标范围大。 按位置排序后，向右者入栈，向左者与栈顶连续对撞，直到自身消失或栈中不再有向右者。存活者按原下标筛出健康度仍为正的项。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是机器人的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2751.Robot%20Collisions/README.md
class SolutionV1:
    def survivedRobotsHealths(self, positions, healths, directions):
        # 样例 1 中的一步  positions=[5,4,3,2,1] → idx=[4,3,2,1,0]。
        idx = sorted(range(len(positions)), key=lambda i: positions[i])
        stk = []

        for i in idx:
            if directions[i] == "R":
                stk.append(i)
                continue

            while stk and healths[i]:
                j = stk[-1]
                if healths[j] > healths[i]:
                    healths[j] -= 1
                    healths[i] = 0
                elif healths[j] < healths[i]:
                    healths[i] -= 1
                    healths[j] = 0
                    stk.pop()
                else:
                    healths[i] = healths[j] = 0
                    stk.pop()
                    break

        return [h for h in healths if h > 0]

Solution = SolutionV1



# 解法 2 · 排序
# 推荐先完成本题的简单版本：735. 行星碰撞，我的题解。 从左到右遍历这些机器人（需要先按照位置排序），向右的机器人会和向左的机器人碰撞。 遍历到一个向左的机器人时，我们需要找到左边最近的未移除的机器人。这可以用一个栈维护。 如果当前机器人向右，那么直接入栈，继续向后遍历。 如果当前机器人向左，设其健康度为 $h$，栈顶机器人的健康度为 $top$，分类讨论： - 如果 $top > h$，那么移除当前机器人，$top$ 减一。 - 如果 $top = h$，那么两个机器人都移除。 - 如果 $top < h$，那么移除栈顶机器人，$h$ 减一。 - 如此循环，直到当前机器人被移除，或者栈顶为空。 ⚠注意：比大小的这两个健康度都是正整数，所以减一的那个健康度一定大于 $1$。所以减一后，健康度大于 $0$。 代码实现时，直接在 $healths$ 上修改，移除机器人 $i$ 相当于把 $healths[i]$ 置为 $0$。
# 时间复杂度：O(nlog n)，其中 n 是 positions 的长度。瓶颈在排序上。虽然我们写了个二重循环，但每个元素至多入栈出栈各一次，所以二重循环的总循环次数是 O(n) 的。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/351/d/README.md
class SolutionV2:
    def survivedRobotsHealths(self, positions: List[int], healths: List[int], directions: str) -> List[int]:
        # 创建一个下标数组，对下标数组排序，这样不会打乱输入顺序
        idx = sorted(range(len(positions)), key=lambda i: positions[i])

        st = []
        for i in idx:
            if directions[i] == 'R':  # 机器人 i 向右
                st.append(i)
                continue
            while st:  # 栈顶机器人向右
                j = st[-1]
                if healths[j] > healths[i]:  # 栈顶机器人的健康度大
                    healths[i] = 0  # 移除机器人 i
                    healths[j] -= 1
                    break
                if healths[j] == healths[i]:  # 健康度一样大，都移除
                    healths[i] = 0
                    healths[j] = 0
                    st.pop()
                    break
                # 机器人 i 的健康度大
                healths[i] -= 1
                healths[j] = 0  # 移除机器人 j
                st.pop()

        # 返回幸存机器人的健康度
        return [h for h in healths if h > 0]
