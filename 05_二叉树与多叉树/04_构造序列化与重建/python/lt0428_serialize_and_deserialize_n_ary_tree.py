# LeetCode 428 · 序列化和反序列化 N 叉树 / Serialize and Deserialize N-ary Tree · Hard
# 配套笔记  ../LT_0428_二叉树与多叉树_序列化和反序列化_N_叉树.md
# 手算样例 2（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,null,3,2,4,null,5,6]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #874
# https://leetcode.cn/problems/serialize-and-deserialize-n-ary-tree/
# 层序遍历、Parent Child relationships、深度优先搜索 with Children Sizes
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0428.Serialize%20and%20Deserialize%20N-ary%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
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

# 解法 1 · 层序遍历
# N 叉树孩子个数不定，前序若只写值无法知道一棵子树在何处结束。需要在每个节点的孩子列表后加入结束标记。 层序遍历：写出根值，弹出节点时依次写出孩子并入队，再写 $\#$。反序列化按同一顺序：队列中的节点不断领取后续值作为孩子，直到遇到 $\#$。 结束符与出队顺序一一对应，保证多叉列表可以还原，且空树写成空串。 我们可以采用层序遍历对 N 叉树进行序列化。从根节点开始，将其值加入结果，再将根节点入队。每次弹出一个节点时，依次将其所有孩子的值加入结果并入队，然后加入特殊字符 `#` 表示该节点的孩子列表结束。最后用逗号拼接成字符串返回。 反序列化时，将序列化字符串按分隔符切分。先根据第一个值创建根节点并入队，然后对队列中的每个节点，不断取出后续元素作为孩子，直到遇到 `#`。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 N 叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0428.Serialize%20and%20Deserialize%20N-ary%20Tree/README.md
"""
# Definition for a Node.
class Node(object):
    def __init__(self, val: Optional[int] = None, children: Optional[list['Node']] = None):
        self.val = val
        self.children = children
"""


class CodecV1:
    def serialize(self, root: 'Node') -> str:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return ''
        # 2. 样例 1 中的一步  root.val=1, root=节点(1) → ans=["1"]。
        ans = [str(root.val)]
        q = deque([root])
        while q:
            node = q.popleft()
            for child in node.children or []:
                ans.append(str(child.val))
                q.append(child)
            ans.append('#')
        return ','.join(ans)

    def deserialize(self, data: str) -> 'Node':
        if not data:
            return None
        vals = data.split(',')
        root = Node(int(vals[0]), [])
        q = deque([root])
        i = 1
        while q:
            node = q.popleft()
            while vals[i] != '#':
                child = Node(int(vals[i]), [])
                node.children.append(child)
                q.append(child)
                i += 1
            i += 1
        return root


# Your CodecV1 object will be instantiated and called as such:
# codec = CodecV1()
# codec.deserialize(codec.serialize(root))

# 解法 2 · 记录父子映射
# One way to serialize an n-ary tree is to record each node along with a unique identifier and its parent's identifier. During serialization, we assign each node an `ID`, store its value, and record its parent's `ID`. During deserialization, we first create all nodes, then link children to their parents using the stored parent `ID`s. This approach explicitly encodes the tree structure through parent references.
# n 个 N 叉树节点、序列化长度 L。逐节点编码或解析 O(n+L) 时间，存储缓冲和栈最坏 O(L+n)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
class WrappableIntV2:
        def __init__(self, x):
            self.value = x
        def getValue(self):
            return self.value
        def increment(self):
            self.value += 1

class CodecV2:

    def serialize(self, root: 'Node') -> str:
        serializedList = []
        self._serializeHelper(root, serializedList, WrappableIntV2(1), None)
        return "".join(serializedList)

    def _serializeHelper(self, root, serializedList, identity, parentId):
        if not root:
            return

        # Own identity
        serializedList.append(chr(identity.getValue() + 48))

        # Actual value
        serializedList.append(chr(root.val + 48))

        # Parent's identity
        serializedList.append(chr(parentId + 48) if parentId else 'N')

        parentId = identity.getValue()
        for child in root.children:
            identity.increment()
            self._serializeHelper(child, serializedList, identity, parentId)

    def deserialize(self, data: str) -> 'Node':
        if not data:
            return None

        return self._deserializeHelper(data)

    def _deserializeHelper(self, data):

        nodesAndParents = {}
        for i in range(0, len(data), 3):
            identity = ord(data[i]) - 48
            orgValue = ord(data[i + 1]) - 48
            parentId = ord(data[i + 2]) - 48
            nodesAndParents[identity] = (parentId, Node(orgValue, []))

        for i in range(3, len(data), 3):

            # Current node
            identity = ord(data[i]) - 48
            node = nodesAndParents[identity][1]

            # Parent node
            parentId = ord(data[i + 2]) - 48
            parentNode = nodesAndParents[parentId][1]

            # Attach!
            parentNode.children.append(node)

        return nodesAndParents[ord(data[0]) - 48][1]

# 解法 3 · DFS 记录节点和子节点数
# Instead of storing parent IDs, we can store each node's value followed by its number of children. This gives us enough information to reconstruct the tree during DFS deserialization. When we encounter a node, we know exactly how many children to expect, so we can recursively build each subtree. This approach is more space-efficient since we only need 2 characters per node.
# n 个 N 叉树节点、序列化长度 L。逐节点编码或解析 O(n+L) 时间，存储缓冲和栈最坏 O(L+n)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
class WrappableIntV3:
        def __init__(self, x):
            self.value = x
        def getValue(self):
            return self.value
        def increment(self):
            self.value += 1

class CodecV3:

    def serialize(self, root: 'Node') -> str:
        serializedList = []
        self._serializeHelper(root, serializedList)

        return "".join(serializedList)

    def _serializeHelper(self, root, serializedList):
        if not root:
            return

        # Actual value
        serializedList.append(chr(root.val + 48))

        # Number of children
        serializedList.append(chr(len(root.children) + 48))

        for child in root.children:
            self._serializeHelper(child, serializedList)

    def deserialize(self, data: str) -> 'Node':
        if not data:
            return None

        return self._deserializeHelper(data, WrappableIntV3(0))

    def _deserializeHelper(self, data, index):

        if index.getValue() == len(data):
            return None

        # The invariant here is that the "index" always
        # points to a node and the value next to it
        # represents the number of children it has.
        node = Node(ord(data[index.getValue()]) - 48, [])
        index.increment()
        numChildren = ord(data[index.getValue()]) - 48
        for _ in range(numChildren):
            index.increment()
            node.children.append(self._deserializeHelper(data, index))

        return node

Codec = CodecV1
