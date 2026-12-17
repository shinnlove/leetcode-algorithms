# LT_0212_Trie与字典检索_单词搜索_II

[Java（3 解）](<java/LT0212WordSearchII.java>) · [Python（3 解）](<python/lt0212_word_search_ii.py>) · [C++（3 解）](<cpp/LT0212WordSearchII.cpp>)

全局 **#0122 / 2000** · **69.59 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 212 · 美国站 212 · Word Search II · 字典树、数组、字符串、回溯、矩阵

[中国站](https://leetcode.cn/problems/word-search-ii/) · [美国站](https://leetcode.com/problems/word-search-ii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个 m x n 二维字符网格 board 和一个单词（字符串）列表 words ， 返回所有二维网格上的单词 。

单词必须按照字母顺序，通过 相邻的单元格 内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母在一个单词中不允许被重复使用。

m == board.length
n == board[i].length
1 <= m, n <= 12
board[i][j] 是一个小写英文字母
1 <= words.length <= 3 * 10^(4)
1 <= words[i].length <= 10
words[i] 由小写英文字母组成
words 中的所有字符串互不相同

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]` | `["eat","oath"]` |
| 2 | `board = [["a","b"],["c","d"]], words = ["abcb"]` | `[]` |

从左上角 o 向右、向下、再向下拼成 oath。第二行从最右侧 e 连续向左两步能拼出 eat。棋盘没有 p，r 的相邻位置也没有 a，因此 pea 和 rain 都找不到。

## 03 · 先想一个直接做法

对词表中的每个词，独立从棋盘所有可能起点进行一次单词搜索。

## 04 · 找到瓶颈

词表中多个单词可能共享很长的前缀。每个词都独立搜索会反复走过同一条前缀路径，也难以及时排除所有不可能的词。

## 05 · 推导算法

<details>
<summary>查看推导 · 前缀树 + DFS</summary>

对每个单词在棋盘上单独 DFS，会在相同前缀上重复搜索。先把 $words$ 建成前缀树，即可在格子扩展时同步走树并剪枝。
从每个格子出发，沿树上存在的边四向搜索；走到词尾则记录答案，并将 $ref$ 置为 $-1$ 以免重复输出。

我们首先将 $words$ 中的单词构建成前缀树，前缀树的每个节点包含一个长度为 $26$ 的数组 `children`，表示该节点的子节点，数组的下标表示子节点对应的字符，数组的值表示子节点的引用。同时，每个节点还包含一个整数 $ref$，表示该节点对应的单词在 $words$ 中的引用，如果该节点不是单词的结尾，则 $ref$ 的值为 $-1$。

接下来，我们对于 `board` 中的每个单元格，从该单元格出发，进行深度优先搜索，搜索过程中，如果当前单词不是前缀树中的单词，则剪枝，如果当前单词是前缀树中的单词，则将该单词加入答案，并将该单词在前缀树中的引用置为 $-1$，表示该单词已经被找到，不需要再次搜索。

最后，我们将答案返回即可。

**对照 Java 的关键语句**

1. 对每个单词在棋盘上单独 DFS，会在相同前缀上重复搜索。先把 words 建成前缀树，即可在格子扩展时同步走树并剪枝。 从每个格子出发，沿树上存在的边四向搜索；走到词尾则记录答案，并将 ref 置为 -1 以免重复输出。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `self.children: list[TrieV1 \| None] = [None] * 26` | — | `self.children=[None,None,None,None,None,None,None,None,…]` |
| `idx = ord(c) - ord('a')` | `c="o"` | `idx=14` |
| `m, n = (len(board), len(board[0]))` | `board[0]=["o","a","a","n"]` | `m=4, n=4` |
| `ans.append(words[node.ref])` | `words[0]="oath", node.ref=0, ans=[]` | `ans=["oath"]` |
| 判断 `0 <= x < m and 0 <= y < n and (board[x][y] != '#')` | `x=0, m=4, y=0` | `True` |
| `ans.append(words[node.ref])` | `words[2]="eat", node.ref=2, ans=["oath"]` | `ans=["oath","eat"]` |
| `idx = ord(board[i][j]) - ord('a')` | `board[3][2]="l", i=3, j=2` | `idx=11` |
| 返回 `ans` | `words=["oath","pea","eat","rain"]` | `["oath","eat"]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

在棋盘上走一步，同时沿前缀树走一条边。找不到子结点就停止。命中完整单词时只清空该结点的 ref，仍要继续寻找以此词开头的更长单词。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **前缀树 + DFS**。

对每个单词在棋盘上单独 DFS，会在相同前缀上重复搜索。先把 words 建成前缀树，即可在格子扩展时同步走树并剪枝。 从每个格子出发，沿树上存在的边四向搜索；走到词尾则记录答案，并将 ref 置为 -1 以免重复输出。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、j 满足什么条件才执行下面的操作？
2. 用 node、j 选取正确的下标并计算本轮的值
3. 向 tree 写入本轮所需的元素，考虑 words、i
4. 确定 dfs 的初始状态并启动搜索

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    Trie[] children = new Trie[26];
    int ref = -1;

    public void insert(String w, int ref) {
        Trie node = this;
        for (int i = 0; i < w.length(); ++i) {
            int j = w.charAt(i) - 'a';
            if (/* TODO 1 · node、j 满足什么条件才执行下面的操作？ */) {
                node.children[j] = new Trie();
            }
            node = /* TODO 2 · 用 node、j 选取正确的下标并计算本轮的值 */;
        }
        node.ref = ref;
    }
}

class Solution {
    private char[][] board;
    private String[] words;
    private List<String> ans = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {
        this.board = board;
        this.words = words;
        Trie tree = new Trie();
        for (int i = 0; i < words.length; ++i) {
            /* TODO 3 · 向 tree 写入本轮所需的元素，考虑 words、i */;
        }
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                /* TODO 4 · 确定 dfs 的初始状态并启动搜索 */;
            }
        }
        return ans;
    }

    private void dfs(Trie node, int i, int j) {
        int idx = board[i][j] - 'a';
        if (node.children[idx] == null) {
            return;
        }
        node = /* TODO 5 · 用 node、idx 选取正确的下标并计算本轮的值 */;
        if (node.ref != -1) {
            /* TODO 6 · 把符合条件的值放入 ans，考虑 words、node */;
            node.ref = -1;
        }
        char c = board[i][j];
        board[i][j] = '#';
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (/* TODO 7 · x、board、y 如何比较？注意等号归哪一侧 */) {
                /* TODO 8 · 确定进入 dfs 的下一组参数，留意 node、x、y */;
            }
        }
        board[i][j] = c;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 前缀树 + DFS</summary>

```java
class Trie {
    Trie[] children = new Trie[26];
    int ref = -1;

    public void insert(String w, int ref) {
        Trie node = this;
        for (int i = 0; i < w.length(); ++i) {
            int j = w.charAt(i) - 'a';
            if (node.children[j] == null) {
                node.children[j] = new Trie();
            }
            node = node.children[j];
        }
        node.ref = ref;
    }
}

class Solution {
    private char[][] board;
    private String[] words;
    private List<String> ans = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {
        this.board = board;
        this.words = words;
        Trie tree = new Trie();
        for (int i = 0; i < words.length; ++i) {
            tree.insert(words[i], i);
        }
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                dfs(tree, i, j);
            }
        }
        return ans;
    }

    private void dfs(Trie node, int i, int j) {
        int idx = board[i][j] - 'a';
        if (node.children[idx] == null) {
            return;
        }
        node = node.children[idx];
        if (node.ref != -1) {
            ans.add(words[node.ref]);
            node.ref = -1;
        }
        char c = board[i][j];
        board[i][j] = '#';
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (x >= 0 && x < board.length && y >= 0 && y < board[0].length && board[x][y] != '#') {
                dfs(node, x, y);
            }
        }
        board[i][j] = c;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0212WordSearchII`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `findWords`。各语言的实现编号见第 11 节。

`python3 run.py --id 212 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 212 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 同时搜索多个单词，用 Trie 共享前缀并剪枝。
- 网格路径与 Trie 节点同步推进。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

**改错一处会怎样？** 在 Python 解法 1 中，把 `node.ref >= 0` 改为 `node.ref > 0`，两边相等时这个条件会从真变假。本地样例 1 中，修改后得到 `["eat"]`，参考结果为 `["eat","oath"]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀树 + DFS | 时间复杂度 O(mn 3^{l-1})，空间复杂度 O(kl)。其中 m 和 n 分别是 board 的行数和列数。而 l 和 k 分别是 words 中的单词的平均长度和单词的个数。 |
| Java 2 · Python 2 · C++ 2 | 回溯 | 时间: O(w * m * n * 4 * 3 ^ t - 1) 空间: O(t) |
| Java 3 · Python 3 · C++ 3 | 字典树 | 时间 O(m * n * 4 * 3^(h - 1)) ~= O(m * n * 3^h), h is the height of trie，空间 O(t), t is the number of nodes in trie；时间: O(m * n * 4 * 3 ^ {t - 1} + s) 空间: O(s) |

## 12 · 解法与取舍

先对照 **前缀树 + DFS** 与 **回溯**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>前缀树 + DFS · 补充实现</summary>

```python
class TrieV1:
    def __init__(self):
        self.children: list[TrieV1 | None] = [None] * 26
        self.ref: int = -1

    def insert(self, w: str, ref: int):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.ref = ref

class Solution:
    def findWords(self, board: list[list[str]], words: list[str]) -> list[str]:
        def dfs(node: TrieV1, i: int, j: int):
            idx = ord(board[i][j]) - ord('a')
            if node.children[idx] is None:
                return
            node = node.children[idx]
            if node.ref >= 0:
                ans.append(words[node.ref])
                node.ref = -1
            c = board[i][j]
            board[i][j] = '#'
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and board[x][y] != '#':
                    dfs(node, x, y)
            board[i][j] = c

        tree = TrieV1()
        for i, w in enumerate(words):
            tree.insert(w, i)
        m, n = len(board), len(board[0])
        ans = []
        for i in range(m):
            for j in range(n):
                dfs(tree, i, j)
        return ans
```

</details>

<details>
<summary>回溯</summary>

For each word, we try to trace it on the board by walking through adjacent cells (up/down/left/right).
To avoid using the same cell twice in one word path, we temporarily mark the cell as visited, and then restore it after exploring (classic backtracking).

If we can match all characters of a word in order, that word is found and added to the result.

</details>

<details>
<summary>字典树</summary>

Searching each word separately repeats the same work many times.
A Trie (prefix tree) lets us share work: while walking on the board, we only continue paths that match some prefix of the given words.
So the board `DFS` explores "possible prefixes", and whenever the Trie node says this prefix is a complete word, we record it.

We also need to avoid reusing the same cell in a single path, so we keep a visited set during the current `DFS` path (and backtrack/remove when returning).

</details>

## 13 · 面试追问

**为什么棋盘上的临时标记要恢复，而命中单词的标记不用恢复？**

<details>
<summary>展开参考思路</summary>

棋盘标记只限制同一条路径重复使用格子，其他路径仍可使用它。词尾标记记录该单词是否已经加入本次查询的全局答案，恢复它反而会产生重复结果。

</details>

## 14 · 英文回答

> I store the dictionary in a trie and follow it during the board search. I stop when the current path is no longer a prefix, and I clear a terminal marker after reporting a word to avoid duplicates.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [79 单词搜索](<../../10_回溯/02_约束搜索与剪枝/LT_0079_回溯_单词搜索.md>) | 单词搜索中每格单条路径只能使用一次，返回时恢复 |
| [37 解数独](<../../10_回溯/02_约束搜索与剪枝/LT_0037_回溯_解数独.md>) | 数独行列宫约束，选择更少候选的位置可加速 |
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 点可以匹配任意字母，需要分支 DFS |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 每个前缀输出字典序最小三个候选 |
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 插入查找前缀，终止标记区分完整词与前缀 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/word-search-ii/) · [美国站](https://leetcode.com/problems/word-search-ii/) · [中文官方正文](https://leetcode.cn/problems/word-search-ii/solutions/dan-ci-sou-suo-ii-by-leetcode-solution-7494/)

官方正文列出 方法一：回溯 + 字典树、方法二：删除被匹配的单词。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0212.Word%20Search%20II/README.md) · [C++2 / Java2 / Java3 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word-ii.md) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/word-search-ii.cpp)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 26.14，B 覆盖 12.45，C 官方清单 14.0，T 迁移 15.0，E 学习成本 2.0。

</details>
