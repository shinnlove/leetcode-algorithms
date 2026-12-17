# LeetCode 987 · 二叉树的垂序遍历 / Vertical Order Traversal of a Binary Tree · Hard
# 配套笔记  ../LT_0987_二叉树与多叉树_二叉树的垂序遍历.md
# 同列同行还需按值排序，不能直接照搬 314。
# 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[9],[3,15],[20],[7]]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #358
# https://leetcode.cn/problems/vertical-order-traversal-of-a-binary-tree/
# DFS + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0987.Vertical%20Order%20Traversal%20of%20a%20Binary%20Tree/README.md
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

# 解法 1 · DFS + 排序
# 按列从左到右输出结点，同列先按行、再按值排序。DFS 记下 $(col,row,val)$，一次排序即可按题目规定的三关键字分组输出。 我们设计一个函数 $dfs(root, i, j)$，其中 $i$ 和 $j$ 表示当前节点的行和列。我们可以通过深度优先搜索的方式，将节点的行和列信息记录下来，存储在一个数组或列表 $nodes$ 中，然后对 $nodes$ 按照列、行、值的顺序进行排序。 接着，我们遍历 $nodes$，将相同列的节点值放到同一个列表中，最后返回这些列表。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0987.Vertical%20Order%20Traversal%20of%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def verticalTraversal(self, root: Optional[TreeNode]) -> list[list[int]]:
        def dfs(root: Optional[TreeNode], i: int, j: int):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            nodes.append((j, i, root.val))
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, i + 1, j - 1)
            dfs(root.right, i + 1, j + 1)

        nodes = []
        dfs(root, 0, 0)
        # 3. 直接重排 nodes 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nodes.sort()
        ans = []
        prev = -2000
        for j, _, val in nodes:
            if prev != j:
                # 4. 样例 1 中的一步  ans=[] → ans=[[]]。
                ans.append([])
                prev = j
            ans[-1].append(val)
        return ans

Solution = SolutionV1



# 解法 2 · 广度优先搜索 + 排序
# DFS 需事后按列、行、值全排序。BFS 已保证行序，只需按列装桶后对每列再按 $(row,val)$ 排序。用双端队列在两侧扩展新列，避免列号平移。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0987.Vertical%20Order%20Traversal%20of%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def verticalTraversal(self, root: Optional[TreeNode]) -> list[list[int]]:
        # Format: (tree node, row, column).
        queue: deque[tuple[TreeNode, int, int]] = deque([(root, 0, 0)])

        # Deque append left speeds up indexing.
        # Each tuple format: (row, value).
        columns_values: deque[list[tuple[int, int]]] = deque([[]])

        leftmost_col, rightmost_col = 0, 0

        while queue:
            node, row, column = queue.popleft()

            if column < leftmost_col:
                leftmost_col = column
                columns_values.appendleft([])

            if column > rightmost_col:
                rightmost_col = column
                columns_values.append([])

            columns_values[column - leftmost_col].append((row, node.val))

            if node.left:
                queue.append((node.left, row + 1, column - 1))
            if node.right:
                queue.append((node.right, row + 1, column + 1))

        vertical_traversal: list[list[int]] = []

        for column_values in columns_values:
            vertical_traversal.append([])

            # 直接重排 column_values 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            column_values.sort()
            for _, value in column_values:
                vertical_traversal[-1].append(value)

        return vertical_traversal



# 解法 3 · 深度优先搜索、排序、哈希计数
# 以 dfs(node.left, x - 1, y - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(nlog n/k) = O(nlog n), 其中 k = \text{width(tree)}，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/987.%20Vertical%20Order%20Traversal%20of%20a%20Binary%20Tree
class SolutionV3:
  def verticalTraversal(self, root: TreeNode | None) -> list[list[int]]:
    ans = []
    xToNodes = collections.defaultdict(list)

    def dfs(node: TreeNode | None, x: int, y: int) -> None:
      if not node:
        return
      xToNodes[x].append((-y, node.val))
      # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
      dfs(node.left, x - 1, y - 1)
      dfs(node.right, x + 1, y - 1)

    dfs(root, 0, 0)

    for _, nodes in sorted(xToNodes.items(), key=lambda x: x[0]):
      ans.append([val for _, val in sorted(nodes)])

    return ans
