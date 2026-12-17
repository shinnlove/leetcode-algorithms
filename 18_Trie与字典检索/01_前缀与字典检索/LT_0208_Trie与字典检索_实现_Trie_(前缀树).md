# LT_0208_Trie与字典检索_实现_Trie_(前缀树)

[Java（3 解）](<java/LT0208ImplementTriePrefixTree.java>) · [Python（3 解）](<python/lt0208_implement_trie_prefix_tree.py>) · [C++（3 解）](<cpp/LT0208ImplementTriePrefixTree.cpp>)

全局 **#0076 / 2000** · **75.75 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 208 · 美国站 208 · Implement Trie (Prefix Tree) · 设计、字典树、哈希表、字符串

[中国站](https://leetcode.cn/problems/implement-trie-prefix-tree/) · [美国站](https://leetcode.com/problems/implement-trie-prefix-tree/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

Trie （发音类似 "try"）或者说 前缀树 是一种树形数据结构，用于高效地存储和检索字符串数据集中的键。这一数据结构有相当多的应用情景，例如自动补全和拼写检查。

请你实现 Trie 类：

Trie() 初始化前缀树对象。
void insert(String word) 向前缀树中插入字符串 word 。
boolean search(String word) 如果字符串 word 在前缀树中，返回 true （即，在检索之前已经插入）；否则，返回 false 。
boolean startsWith(String prefix) 如果之前已经插入的字符串 word 的前缀之一为 prefix ，返回 true ；否则，返回 false 。

1 <= word.length, prefix.length <= 2000
word 和 prefix 仅由小写英文字母组成
insert 、 search 和 startsWith 调用次数 总计 不超过 3 * 10^(4) 次

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["Trie","insert","search","search","startsWith","insert","search"]，参数 [[],["apple"],["apple"],["app"],["app"],["app"],["app"]]` | `[null,null,true,false,true,null,true]` |

只插入 apple 时，从根能走完 app 三步，所以前缀存在。但第三步所在节点没有单词结束标记，完整查询要等插入 app 后才成功。

## 03 · 先想一个直接做法

把所有词放进集合。完整搜索按键查找，前缀搜索逐个调用 startsWith。

## 04 · 找到瓶颈

当词库很大、常按前几个字母检索时，一次查不到的前缀就可能迫使程序检查整个词库。

## 05 · 推导算法

<details>
<summary>查看推导 · 按字符建 Trie 节点</summary>

多次查询公共前缀时，若对每个单词扫描全部已插入词，则会重复比较相同前缀。字符均为小写，可用 $26$ 叉树按字符分层。
插入时沿路径创建结点并在末尾置 $isEnd$；查询前缀走同一路径，search 再检查终点是否为词尾。

前缀树每个节点包括两部分：

1. 指向子节点的指针数组 $children$，对于本题而言，数组长度为 $26$，即小写英文字母的数量。 $children[0]$ 对应小写字母 $a$，...， $children[25]$ 对应小写字母 $z$。
1. 布尔字段 $isEnd$，表示该节点是否为字符串的结尾。

**对照 Java 的关键语句**

1. 多次查询公共前缀时，若对每个单词扫描全部已插入词，则会重复比较相同前缀。字符均为小写，可用 26 叉树按字符分层。 插入时沿路径创建结点并在末尾置 isEnd；查询前缀走同一路径，search 再检查终点是否为词尾。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。第二列按操作推演本例中的逻辑状态。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | 空树 | — |
| `insert("apple")` | 只标记 apple 的词尾 | — |
| `search("apple")` | apple 的终点带词尾标记 | `True` |
| `search("app")` | app 的终点没有词尾标记 | `False` |
| `startsWith("app")` | app 的路径存在 | `True` |
| `insert("app")` | 补上 app 的词尾标记 | — |
| `search("app")` | app 的终点已带词尾标记 | `True` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

把 apple 和 app 画成两条路径，前面三条边完全重合。若第三个节点只知道有哪些孩子，如何识别 app 自己也被插入了？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **按字符建 Trie 节点**。

多次查询公共前缀时，若对每个单词扫描全部已插入词，则会重复比较相同前缀。字符均为小写，可用 26 叉树按字符分层。 插入时沿路径创建结点并在末尾置 isEnd；查询前缀走同一路径，search 再检查终点是否为词尾。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、idx 满足什么条件才执行下面的操作？
2. 用 node、idx 选取正确的下标并计算本轮的值
3. 推导 search 的返回值，考虑 node
4. 推导 startsWith 的返回值，考虑 node

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    private Trie[] children;
    private boolean isEnd;

    public Trie() {
        children = new Trie[26];
    }

    public void insert(String word) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (/* TODO 1 · node、idx 满足什么条件才执行下面的操作？ */) {
                node.children[idx] = new Trie();
            }
            node = /* TODO 2 · 用 node、idx 选取正确的下标并计算本轮的值 */;
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        Trie node = searchPrefix(word);
        return /* TODO 3 · 推导 search 的返回值，考虑 node */;
    }

    public boolean startsWith(String prefix) {
        Trie node = searchPrefix(prefix);
        return /* TODO 4 · 推导 startsWith 的返回值，考虑 node */;
    }

    private Trie searchPrefix(String s) {
        Trie node = this;
        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            if (/* TODO 5 · node、idx 在哪些空值或边界情况下可以直接返回？ */) {
                return null;
            }
            node = node.children[idx];
        }
        return node;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 按字符建 Trie 节点</summary>

```java
class Trie {
    private Trie[] children;
    private boolean isEnd;

    public Trie() {
        children = new Trie[26];
    }

    public void insert(String word) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        Trie node = searchPrefix(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        Trie node = searchPrefix(prefix);
        return node != null;
    }

    private Trie searchPrefix(String s) {
        Trie node = this;
        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                return null;
            }
            node = node.children[idx];
        }
        return node;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0208ImplementTriePrefixTree`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `Trie`。各语言的实现编号见第 11 节。

`python3 run.py --id 208 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 208 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 插入查找前缀，终止标记区分完整词与前缀。

把 apple 和 app 画成两条路径，前面三条边完全重合。若第三个节点只知道有哪些孩子，如何识别 app 自己也被插入了？

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 按字符建 Trie 节点 | 时间复杂度方面，插入字符串的时间复杂度为 O(m／\Sigma／)，查找前缀的时间复杂度为 O(m)，其中 m 为字符串的长度，而 ／\Sigma／ 为字符集的大小（本题中为 26）。空间复杂度为 O(qm／\Sigma／)，其中 q 为插入的字符串数量。 |
| Java 2 · Python 2 · C++ 2 | 分别保存完整词与所有非空前缀 | 长度 L 的词插入最坏 O(L²) 次字符复制，查询期望 O(L)，空间按全部已保存前缀的字符总数计。 |
| Java 3 · Python 3 · C++ 3 | 对有序词表查询前缀下界 | n 个词，比较一次最多 L 个字符。Java/C++ 插入、查找 O(L log(n+1))；Python 有序数组插入另需 O(n) 次元素移动。存储所有完整词。 |

## 12 · 解法与取舍

先对照 **按字符建 Trie 节点** 与 **1. 插入字符串**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>1. 插入字符串</summary>

我们从字典树的根开始，插入字符串。对于当前字符对应的子节点，有两种情况：

- 子节点存在。沿着指针移动到子节点，继续处理下一个字符。
- 子节点不存在。创建一个新的子节点，记录在 $children$ 数组的对应位置上，然后沿着指针移动到子节点，继续搜索下一个字符。

重复以上步骤，直到处理字符串的最后一个字符，然后将当前节点标记为字符串的结尾。

</details>

<details>
<summary>2. 查找前缀</summary>

我们从字典树的根开始，查找前缀。对于当前字符对应的子节点，有两种情况：

- 子节点存在。沿着指针移动到子节点，继续搜索下一个字符。
- 子节点不存在。说明字典树中不包含该前缀，返回空指针。

```python
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, word: str) -> None:
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, word: str) -> bool:
        node = self._search_prefix(word)
        return node is not None and node.is_end

    def startsWith(self, prefix: str) -> bool:
        node = self._search_prefix(prefix)
        return node is not None

    def _search_prefix(self, prefix: str):
        node = self
        for c in prefix:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                return None
            node = node.children[idx]
        return node

# Your TrieV1 object will be instantiated and called as such:
# obj = TrieV1()
# obj.insert(word)
# param_2 = obj.search(word)
# param_3 = obj.startsWith(prefix)
```

</details>

<details>
<summary>分别保存完整词与所有非空前缀</summary>

两个集合区分完整命中和只作为前缀的命中。查询只有一次哈希查找，插入时生成每个前缀的代价要算入。

</details>

<details>
<summary>对有序词表查询前缀下界</summary>

有共同前缀的词在字典序中连续。取第一个不小于 prefix 的词，只要它以 prefix 开头，前缀就存在。无需为每个前缀建立节点。

</details>

## 13 · 面试追问

**删掉 apple 会不会顺手删掉 app？**

<details>
<summary>展开参考思路</summary>

先取消 apple 的结束标记，再向上清理没有孩子也没有结束标记的节点。在 app 处发现它仍是完整词，就要停止清理。

</details>

## 14 · 英文回答

> I follow one child per character. A prefix query only needs the path to exist, while a word query also checks the terminal flag.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 点可以匹配任意字母，需要分支 DFS |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 网格路径与 Trie 节点同步推进 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 每个前缀输出字典序最小三个候选 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [386 字典序排数](<LT_0386_Trie与字典检索_字典序排数.md>) | 迭代：输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。   从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/implement-trie-prefix-tree/) · [美国站](https://leetcode.com/problems/implement-trie-prefix-tree/) · [中文官方正文](https://leetcode.cn/problems/implement-trie-prefix-tree/solutions/shi-xian-trie-qian-zhui-shu-by-leetcode-ti500/)

官方正文列出 方法一：字典树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0208.Implement%20Trie%20%28Prefix%20Tree%29/README.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 24.30，B 覆盖 12.45，C 官方清单 20.0，T 迁移 15.0，E 学习成本 4.0。

</details>
