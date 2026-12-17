# LeetCode 124 · 二叉树中的最大路径和 / Binary Tree Maximum Path Sum · Hard
# 配套笔记  ../LT_0124_二叉树与多叉树_二叉树中的最大路径和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 6
# 自测  向父节点延伸的路径至多选择一条子链，经过当前节点的完整路径却可以同时取两侧。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #43
# https://leetcode.cn/problems/binary-tree-maximum-path-sum/
# 后序递归维护向下单臂与全局路径、显式后序栈与单臂贡献表、逐个选最高节点，分别计算两侧单臂
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0124.Binary%20Tree%20Maximum%20Path%20Sum/README.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 后序递归维护向下单臂与全局路径
# 路径可以经过任意节点，不必过根，也可以在某节点「拐弯」同时走左右子树。枚举所有路径在 $n ≤ 3× 10^4$ 下不可行。 对每个节点，能向上贡献的只是「节点值加上左右中较大的一条非负链」；左右都接上的和只用于更新全局答案，不能再往上传。负贡献应丢弃，因此递归返回前对子树结果与 $0$ 取最大。 我们思考二叉树递归问题的经典套路： 1. 终止条件（何时终止递归） 2. 递归处理左右子树 3. 合并左右子树的计算结果 对于本题，我们设计一个函数 $dfs(root)$，它返回以 $root$ 为根节点的二叉树的最大路径和。 函数 $dfs(root)$ 的执行逻辑如下： 如果 $root$ 不存在，那么 $dfs(root)$ 返回 $0$； 否则，我们递归计算 $root$ 的左子树和右子树的最大路径和，分别记为 $left$ 和 $right$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0124.Binary%20Tree%20Maximum%20Path%20Sum/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def maxPathSum(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode]) -> int:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            left = max(0, dfs(root.left))
            right = max(0, dfs(root.right))
            nonlocal ans
            # 3. ans 是滚动维护的历史最大值。新候选 root.val + left + right 不能改进时保留原值。
            ans = max(ans, root.val + left + right)
            return root.val + max(left, right)

        ans = -inf
        dfs(root)
        return ans

# 解法 2 · 显式后序栈与单臂贡献表
# 入栈时先安排一次退出事件。退出时左右孩子的单臂贡献已经确定；穿过当前节点的完整路径可取两边，传给父节点的量只能取一边。
# 时间 O(n)，辅助 O(n)，可处理深链。
# 本版依据题面独立实现
class SolutionV2:
    def maxPathSum(self,root):
        gain={None:0}; work=[(root,False)];best=-math.inf
        while work:
            u,done=work.pop()
            if not u: continue
            if done:
                a=max(0,gain[u.left]);b=max(0,gain[u.right])
                best=max(best,u.val+a+b);gain[u]=u.val+max(a,b)
            else: work.extend(((u,True),(u.right,False),(u.left,False)))
        return best

# 解法 3 · 逐个选最高节点，分别计算两侧单臂
# 每条非空简单路径有唯一的最高节点。把每个节点都当最高点，重新计算其两侧向下的最佳收益，用于验证单次后序为何能去掉重复计算。
# 时间 O(nh)，偏斜树最坏 O(n²)，递归栈 O(h)。
# 本版依据题面独立实现
class SolutionV3:
    def maxPathSum(self,root):
        def arm(u):
            if not u: return 0
            return max(0,u.val+max(arm(u.left),arm(u.right)))
        best=-math.inf; work=[root]
        while work:
            u=work.pop()
            # best 是滚动维护的历史最大值。新候选 u.val+arm(u.left)+arm(u.right) 不能改进时保留原值。
            best=max(best,u.val+arm(u.left)+arm(u.right))
            if u.left: work.append(u.left)
            if u.right: work.append(u.right)
        return best

Solution = SolutionV1
