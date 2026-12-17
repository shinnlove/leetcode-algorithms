# LeetCode 437 · 路径总和 III / Path Sum III · Medium
# 配套笔记  ../LT_0437_二叉树与多叉树_路径总和_III.md
# 路径可从任意节点开始，前缀和频次必须回溯撤销。
# 手算样例 1（参数列表 → 参考结果）  [[10,5,-3,3,2,null,11,3,-2,null,1],8] → 3
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #95
# https://leetcode.cn/problems/path-sum-iii/
# 递归维护当前祖先路径的前缀频数、枚举起点，从起点向下累加、显式入栈与退出事件维护前缀频数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0437.Path%20Sum%20III/README.md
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

# 解法 1 · 递归维护当前祖先路径的前缀频数
# 路径必须向下，枚举每个祖先再向下扫描是 $O(n^2)$。路径和等于 $targetSum$ 可改写成「当前前缀和减去某个祖先前缀和」。 先序累加前缀和 $s$，用哈希表统计根到当前结点的前缀出现次数， $cnt[s-targetSum]$ 即以此为终点的合法路径数。回溯时撤销 $s$，避免把另一条分支算进来。 初始 $cnt[0]=1$，对应从根出发整段刚好等于目标。先查询再插入，路径不含「当前结点用两次」。 我们可以运用前缀和的思想，对二叉树进行递归遍历，同时用哈希表 $cnt$ 统计从根节点到当前节点的路径上各个前缀和出现的次数。 我们设计一个递归函数 $dfs(node, s)$，表示当前遍历到的节点为 $node$，从根节点到当前节点的路径上的前缀和为 $s$。函数的返回值是统计以 $node$ 节点及其子树节点作为路径终点且路径和为 $targetSum$ 的路径数目。那么答案就是 $dfs(root, 0)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0437.Path%20Sum%20III/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> int:
        def dfs(node, s):
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                return 0
            # 2. 本轮对 s 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
            s += node.val
            ans = cnt[s - targetSum]
            cnt[s] += 1
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            ans += dfs(node.left, s)
            ans += dfs(node.right, s)
            cnt[s] -= 1
            return ans

        cnt = Counter({0: 1})
        return dfs(root, 0)

# 解法 2 · 枚举起点，从起点向下累加
# 每条路径有唯一的起始节点。外层枚举树节点，内层沿所有向下分支累加并统计。节点值可能为负，不能在当前和超过目标时提前终止。
# 时间 O(nh)，偏斜树最坏 O(n²)，辅助 O(h)。
# 本版依据题面独立实现
class SolutionV2:
    def pathSum(self,root,targetSum):
        def count(u,remaining):
            if not u:return 0
            left=remaining-u.val
            return int(left==0)+count(u.left,left)+count(u.right,left)
        if not root:return 0
        return count(root,targetSum)+self.pathSum(root.left,targetSum)+self.pathSum(root.right,targetSum)

# 解法 3 · 显式入栈与退出事件维护前缀频数
# 进入节点时先查询 sum−target 的已有次数，再登记本节点。退出事件负责撤销登记，使左子树的前缀不会泄漏到右子树。Java 和 C++ 的累计前缀用 64 位。
# 期望时间 O(n)，辅助 O(h)，h 为树高。
# 本版依据题面独立实现
class SolutionV3:
    def pathSum(self,root,targetSum):
        if not root:return 0
        freq={0:1};work=[(root,0,False)];answer=0
        while work:
            u,p,leave=work.pop()
            if leave:
                freq[p]-=1
                if freq[p]==0: del freq[p]
                continue
            p+=u.val;answer+=freq.get(p-targetSum,0)
            freq[p]=freq.get(p,0)+1;work.append((u,p,True))
            if u.right:work.append((u.right,p,False))
            if u.left:work.append((u.left,p,False))
        return answer

Solution = SolutionV1
