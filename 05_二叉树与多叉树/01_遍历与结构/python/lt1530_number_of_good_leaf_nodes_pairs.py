# LeetCode 1530 · 好叶子节点对的数量 / Number of Good Leaf Nodes Pairs · Medium
# 配套笔记  ../LT_1530_二叉树与多叉树_好叶子节点对的数量.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,4],3] → 1
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1169
# https://leetcode.cn/problems/number-of-good-leaf-nodes-pairs/
# 递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1530.Number%20of%20Good%20Leaf%20Nodes%20Pairs/README.md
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

# 解法 1 · 递归
# 统计叶到叶距离不超过 $distance$ 的对数。若对每对叶子求 LCA，叶子数平方再乘树高，在最坏链状树上偏大。一对好叶子要么同在一侧子树，要么分属左右子树。 答案拆成左子树内部、右子树内部、以及跨越根的三部分。跨越部分只需左右两侧「到当前根距离为 $d$」的叶子计数，对距离之和不超过限制的桶做乘积。 $distance≤ 10$，桶很小，递归统计即可。
# 时间复杂度 O(nd^2h)，空间复杂度 O(h)。其中 n 是二叉树的节点数，而 h 和 d 分别是二叉树的高度和距离限制。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1530.Number%20of%20Good%20Leaf%20Nodes%20Pairs/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def countPairs(self, root: TreeNode, distance: int) -> int:
        def dfs(root, cnt, i):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None or i >= distance:
                return
            if root.left is None and root.right is None:
                # 2. 样例 1 中的一步  i=1 → cnt[1]=1。
                cnt[i] += 1
                return
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, cnt, i + 1)
            dfs(root.right, cnt, i + 1)

        if root is None:
            return 0
        ans = self.countPairs(root.left, distance) + self.countPairs(
            root.right, distance
        )
        cnt1 = Counter()
        cnt2 = Counter()
        dfs(root.left, cnt1, 1)
        # 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root.right, cnt2, 1)

        for k1, v1 in cnt1.items():
            for k2, v2 in cnt2.items():
                if k1 + k2 <= distance:
                    ans += v1 * v2
        return ans

Solution = SolutionV1



# 解法 2 · 哈希计数、栈
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-good-leaf-nodes-pairs.cpp
# Time:  O(n)
# Space: O(h)

import collections


# Definition for a binary tree node.
class TreeNodeV2(object):
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right


class SolutionV2(object):
    def countPairs(self, root, distance):
        """
        :type root: TreeNodeV2
        :type distance: int
        :rtype: int
        """
        def iter_dfs(distance, root):
            result = 0
            stk = [(1, (root, [collections.Counter()]))]
            while stk:
                step, params = stk.pop()
                if step == 1:
                    node, ret = params
                    if not node:
                        continue
                    if not node.left and not node.right:
                        ret[0][0] = 1
                        continue
                    left, right = [collections.Counter()], [collections.Counter()]
                    stk.append((2, (left, right, ret)))
                    stk.append((1, (node.right, right)))
                    stk.append((1, (node.left, left)))
                else:
                    left, right, ret = params
                    for left_d, left_c in left[0].items():
                        for right_d,right_c in right[0].items():
                            if left_d+right_d+2 <= distance:
                                result += left_c*right_c
                    ret[0] = collections.Counter({k+1:v for k,v in (left[0]+right[0]).items()})
            return result
        
        return iter_dfs(distance, root)


# Time:  O(n)
# Space: O(h)
import collections


