# LeetCode 2096 · 从二叉树一个节点到另一个节点每一步的方向 / Step-By-Step Directions From a Binary Tree Node to Another · Medium
# 配套笔记  ../LT_2096_二叉树与多叉树_从二叉树一个节点到另一个节点每一步的方向.md
# 手算样例 1（参数列表 → 参考结果）  [[5,1,2,3,null,6,4],3,6] → "UURL"
# 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #831
# https://leetcode.cn/problems/step-by-step-directions-from-a-binary-tree-node-to-another/
# 最近公共祖先 + DFS、最近公共祖先 + DFS（优化）、显式栈求最近公共祖先
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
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

# 解法 1 · 最近公共祖先 + DFS
# 从起点到终点的路径必经过 LCA。向上一律走 `U`，再沿 LCA 到终点的左右孩子走 `L`/`R`。 $n ≤ 10^5$，三次遍历可接受。 先求 LCA，再两次 DFS 记录从 LCA 到两端的方向串，把去程改成等长的 `U` 后拼接。 我们可以先找到节点 $startValue$ 和 $destValue$ 的最近公共祖先，记为 $node$，然后分别从 $node$ 出发，找到 $startValue$ 和 $destValue$ 的路径。那么从 $startValue$ 到 $node$ 的路径就是 $U$ 的个数，从 $node$ 到 $destValue$ 的路径就是 $path$ 的路径，最后将这两个路径拼接起来即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class SolutionV1:
    def getDirections(
        self, root: Optional[TreeNode], startValue: int, destValue: int
    ) -> str:
        def lca(node: Optional[TreeNode], p: int, q: int):
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None or node.val in (p, q):
                return node
            # 2. 样例 1 中的一步  node.left=节点(3), node=节点(1), p=3 → left=节点(3)。
            left = lca(node.left, p, q)
            right = lca(node.right, p, q)
            if left and right:
                return node
            return left or right

        def dfs(node: Optional[TreeNode], x: int, path: list[str]):
            if node is None:
                return False
            if node.val == x:
                return True
            path.append("L")
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            if dfs(node.left, x, path):
                return True
            path[-1] = "R"
            # 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            if dfs(node.right, x, path):
                return True
            path.pop()
            return False

        node = lca(root, startValue, destValue)

        path_to_start = []
        path_to_dest = []

        dfs(node, startValue, path_to_start)
        dfs(node, destValue, path_to_dest)

        return "U" * len(path_to_start) + "".join(path_to_dest)

# 解法 2 · 最近公共祖先 + DFS（优化）
# 方法一先找 LCA 再走两遍。从根到两端的路径共享一段前缀，去掉该前缀后剩余即「回到 LCA 再下去」。少一次 LCA 专用搜索。 两次 DFS 得到方向串，对齐公共前缀长度 $i$，答案为 $(|start|-i)$ 个 `U` 加终点后缀。 我们可以从 $root$ 出发，找到 $startValue$ 和 $destValue$ 的路径，记为 $pathToStart$ 和 $pathToDest$，然后去除 $pathToStart$ 和 $pathToDest$ 的最长公共前缀，此时 $pathToStart$ 的路径长度就是答案中 $U$ 的个数，而 $pathToDest$ 的路径就是答案中的路径，我们只需要将这两个路径拼接起来即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class SolutionV2:
    def getDirections(
        self, root: Optional[TreeNode], startValue: int, destValue: int
    ) -> str:
        def dfs(node: Optional[TreeNode], x: int, path: list[str]):
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                return False
            if node.val == x:
                return True
            path.append("L")
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            if dfs(node.left, x, path):
                return True
            path[-1] = "R"
            # 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            if dfs(node.right, x, path):
                return True
            path.pop()
            return False

        path_to_start = []
        path_to_dest = []

        dfs(root, startValue, path_to_start)
        dfs(root, destValue, path_to_dest)
        i = 0
        while (
            i < len(path_to_start)
            and i < len(path_to_dest)
            and path_to_start[i] == path_to_dest[i]
        ):
            i += 1
        return "U" * (len(path_to_start) - i) + "".join(path_to_dest[i:])

# 解法 3 · 显式栈求最近公共祖先
# 从起点到终点的最短路径一定经过二者的最近公共祖先。祖先之上的每一步都是 `U`，从祖先到终点再按左右孩子记 `L` 或 `R`。 $n$ 可以到 $10^5$，三次线性遍历都在时限内。 求祖先和记录方向都先走进左孩子。一条左链的长度可以到 $n$，递归会在方向串写完之前溢出。 最近公共祖先要等左右子树都返回后才能决定：两边都找到目标时当前结点就是祖先，否则把非空的一侧传上去。显式栈用状态把“先展开左右孩子”和“孩子都已返回”分开，弹出完成标记时再做这个选择。方向搜索同样先压入回退标记，再压左孩子；左子树失败后把路径末尾改成 `R` 并搜索右孩子，找到目标就停。 起点到祖先的方向串长度就是 `U` 的个数，拼上祖先到终点的方向串。 我们用显式栈找到节点 $startValue$ 和 $destValue$ 的最近公共祖先，记为 $node$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class SolutionV3:
    def getDirections(
        self, root: Optional[TreeNode], startValue: int, destValue: int
    ) -> str:
        def lca(root: Optional[TreeNode], p: int, q: int):
            ret = {}
            stk = [(root, 0)]
            while stk:
                node, state = stk.pop()
                if state == 0:
                    # 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                    if node is None:
                        continue
                    if node.val in (p, q):
                        ret[id(node)] = node
                        continue
                    stk.append((node, 1))
                    stk.append((node.right, 0))
                    stk.append((node.left, 0))
                else:
                    left = ret.get(id(node.left)) if node.left is not None else None
                    right = ret.get(id(node.right)) if node.right is not None else None
                    if left and right:
                        ret[id(node)] = node
                    else:
                        ret[id(node)] = left or right
            return ret.get(id(root))

        def dfs(start: Optional[TreeNode], x: int, path: list[str]) -> bool:
            stk = [(start, 0)]
            while stk:
                node, state = stk.pop()
                if state == 0:
                    if node is None:
                        continue
                    if node.val == x:
                        return True
                    path.append('L')
                    stk.append((node, 1))
                    stk.append((node.left, 0))
                elif state == 1:
                    path[-1] = 'R'
                    stk.append((node, 2))
                    stk.append((node.right, 0))
                else:
                    path.pop()
            return False

        node = lca(root, startValue, destValue)
        path_to_start: list[str] = []
        path_to_dest: list[str] = []
        dfs(node, startValue, path_to_start)
        dfs(node, destValue, path_to_dest)
        return 'U' * len(path_to_start) + ''.join(path_to_dest)

Solution = SolutionV1
