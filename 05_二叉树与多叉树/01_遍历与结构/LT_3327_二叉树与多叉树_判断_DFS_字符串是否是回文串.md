# LT_3327_二叉树与多叉树_判断_DFS_字符串是否是回文串

[Java（3 解）](<LT3327CheckIfDfsStringsArePalindromes.java>) · [Python（3 解）](<lt3327_check_if_dfs_strings_are_palindromes.py>) · [C++（3 解）](<LT3327CheckIfDfsStringsArePalindromes.cpp>)

全局 **#1870 / 2000** · **19.50 分** · 困难 · 05_二叉树与多叉树 / 01_遍历与结构

中国站 3327 · 美国站 3327 · Check if DFS Strings Are Palindromes · 树、深度优先搜索、数组、哈希表、字符串、哈希函数

## 题意与边界

给你一棵 n 个节点的树，树的根节点为 0 ， n 个节点的编号为 0 到 n - 1 。这棵树用一个长度为 n 的数组 parent 表示，其中 parent[i] 是节点 i 的父节点。由于节点 0 是根节点，所以 parent[0] == -1 。 

 给你一个长度为 n 的字符串 s ，其中 s[i] 是节点 i 对应的字符。 

 一开始你有一个空字符串 dfsStr ，定义一个递归函数 dfs(int x) ，它的输入是节点 x ，并依次执行以下操作： 

 
 按照 节点编号升序 遍历 x 的所有孩子节点 y ，并调用 dfs(y) 。 
 将 字符 s[x] 添加到字符串 dfsStr 的末尾。 
 

 注意， 所有递归函数 dfs 都共享全局变量 dfsStr 。 

 你需要求出一个长度为 n 的布尔数组 answer ，对于 0 到 n - 1 的每一个下标 i ，你需要执行以下操作： 

 
 清空字符串 dfsStr 并调用 dfs(i) 。 
 如果结果字符串 dfsStr 是一个 回文串 ， answer[i] 为 true ，否则 answer[i] 为 false 。 
 

 请你返回数组 answer 。

n == parent.length == s.length 
 1 <= n <= 10^(5) 
 对于所有 i >= 1 ，都有 0 <= parent[i] <= n - 1 。 
 parent[0] == -1 
 parent 表示一棵合法的树。 
 s 只包含小写英文字母。

输入 `[[-1,0,0,1,1,2],"aababa"]` → `[true,true,false,true,true,true]`

输入 `[[-1,0,0,0,0],"aabcb"]` → `[true,true,true,true,true]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | DFS + 字符串哈希 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。 |
| Java 2 · Python 2 · C++ 2 | 显式栈 + 字符串哈希 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。 |
| Java 3 · Python 3 · C++ 3 | DFS | 时间 O(n)，空间 O(n) |

### DFS + 字符串哈希

每个子树的 $dfsStr$ 是一段连续区间，需判断其是否回文。 $n ≤ 10^5$，不能对每个节点再扫描一遍字符串。 一次 DFS 按遍历顺序写出整棵树的 $dfsStr$，并记下每个节点对应的 $[l, r]$。 对正串与反串分别建哈希后， $O(1)$ 比较区间前半与反串对应前半是否相等，即可判断回文。

```python
class HashingV1:
    __slots__ = ["mod", "h", "p"]

    def __init__(self, s: list[str], base: int, mod: int):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class Solution:
    def findAnswer(self, parent: list[int], s: str) -> list[bool]:
        def dfs(i: int):
            l = len(dfsStr) + 1
            for j in g[i]:
                dfs(j)
            dfsStr.append(s[i])
            r = len(dfsStr)
            pos[i] = (l, r)

        n = len(s)
        g = [[] for _ in range(n)]
        for i in range(1, n):
            g[parent[i]].append(i)
        dfsStr = []
        pos = {}
        dfs(0)

        base, mod = 13331, 998244353
        h1 = HashingV1(dfsStr, base, mod)
        h2 = HashingV1(dfsStr[::-1], base, mod)
        ans = []
        for i in range(n):
            l, r = pos[i]
            k = r - l + 1
            v1 = h1.query(l, l + k // 2 - 1)
            v2 = h2.query(n - r + 1, n - r + 1 + k // 2 - 1)
            ans.append(v1 == v2)
        return ans
```

### 显式栈 + 字符串哈希

每个子树的 $dfsStr$ 是一段连续区间，要判断它是不是回文。 $n ≤ 10^5$，对每个节点再扫一遍字符串是 $O(n^2)$；从根递归写下遍历序，链上的调用深度就是 $n$，会超出递归栈。 后序离开节点时才把自己的字符接到串尾，所以一个节点的区间正好盖住它先写完的所有子孙。孩子必须按邻接表原来的顺序处理，区间的左右端点才和递归遍历一致。 显式栈按 $(\text{节点}, \text{状态})$ 做后序。进入时先压出栈标记，再逆序压孩子，这样孩子仍从左到右弹出。离开时记下 $[l, r]$。正串和反串各建一次哈希， $O(1)$ 比较区间前半与反串对应前半。

### DFS

先把关系映射到代表元，再对代表元做合并或比较。

## 三语源码与本地验证

Java 类 `LT3327CheckIfDfsStringsArePalindromes`，包名 `com.shinnlove.springall.algorithm.leetcode.tree_05.traversal`。题目入口 `findAnswer`。每种语言的编号与上表一致。

`python3 run.py --id 3327 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1110 删点成林](<LT_1110_二叉树与多叉树_删点成林.md>) | 同一专题。比较「删点成林」的DFS与本题的DFS + 字符串哈希各自维护什么状态。 |
| [690 员工的重要性](<LT_0690_二叉树与多叉树_员工的重要性.md>) | 同一专题。比较「员工的重要性」的哈希表 + DFS与本题的DFS + 字符串哈希各自维护什么状态。 |
| [582 杀掉进程](<LT_0582_二叉树与多叉树_杀掉进程.md>) | 同一专题。比较「杀掉进程」的DFS与本题的DFS + 字符串哈希各自维护什么状态。 |
| [572 另一棵树的子树](<LT_0572_二叉树与多叉树_另一棵树的子树.md>) | 同一专题。比较「另一棵树的子树」的DFS与本题的DFS + 字符串哈希各自维护什么状态。 |
| [987 二叉树的垂序遍历](<LT_0987_二叉树与多叉树_二叉树的垂序遍历.md>) | 同一专题。比较「二叉树的垂序遍历」的DFS + 排序与本题的DFS + 字符串哈希各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/check-if-dfs-strings-are-palindromes/) · [美国站](https://leetcode.com/problems/check-if-dfs-strings-are-palindromes/) · [官方正文未核实](https://leetcode.com/problems/check-if-dfs-strings-are-palindromes/editorial/)

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md) · [C++3 / Java3 / Python3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3327.%20Check%20if%20DFS%20Strings%20Are%20Palindromes)

公司样本命中 Google。F 频率 5.20，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。
