# LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计

[Java（2 解）](<java/LT0211DesignAddAndSearchWordsDataStructure.java>) · [Python（1 解）](<python/lt0211_design_add_and_search_words_data_structure.py>) · [C++（2 解）](<cpp/LT0211DesignAddAndSearchWordsDataStructure.cpp>)

全局 **#0136 / 2000** · **68.02 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 211 · 美国站 211 · Design Add and Search Words Data Structure · 深度优先搜索、设计、字典树、字符串

[中国站](https://leetcode.cn/problems/design-add-and-search-words-data-structure/) · [美国站](https://leetcode.com/problems/design-add-and-search-words-data-structure/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

请你设计一个数据结构，支持 添加新单词 和 查找字符串是否与任何先前添加的字符串匹配 。

实现词典类 WordDictionary ：

WordDictionary() 初始化词典对象
void addWord(word) 将 word 添加到数据结构中，之后可以对它进行匹配
bool search(word) 如果数据结构中存在字符串与 word 匹配，则返回 true ；否则，返回 false 。 word 中可能包含一些 '.' ，每个 . 都可以表示任何一个字母。

1 <= word.length <= 25
addWord 中的 word 由小写英文字母组成
search 中的 word 由 '.' 或小写英文字母组成
最多调用 10^(4) 次 addWord 和 search

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["WordDictionary","addWord","addWord","addWord","search","search","search","search"]，参数 [[],["bad"],["dad"],["mad"],["pad"],["bad"],[".ad"],["b.."]]` | `[null,null,null,null,false,true,true,true]` |

添加 bad、dad、mad 后，没有以 p 开头的路径，所以 pad 失败。.ad 可以沿 b、d 或 m 分支匹配，b.. 也可以匹配 bad。

## 03 · 先想一个直接做法

把词存在列表里。每次查询都检查所有等长词，逐位比较字母，遇到点号就跳过这一位的字符限制。

## 04 · 找到瓶颈

查询会反复检查很多相同前缀。Trie 复用公共前缀，普通字符只走一个分支，遇到通配符才尝试多个现有孩子。

## 05 · 推导算法

<details>
<summary>查看推导 · Trie 分支搜索通配符</summary>

精确匹配可用哈希表，但模式中的 $.$ 可代表任一字母，按词枚举无法高效处理通配。单词由小写字母构成，适合前缀树。 添加时沿 $26$ 叉路径建结点；搜索遇到普通字符则走固定边，遇到 $.$ 则对所有非空孩子分支，终点需为词尾。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。第二列按操作推演本例中的逻辑状态。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | 空词典 | — |
| `addWord("bad")` | bad | — |
| `addWord("dad")` | bad、dad | — |
| `addWord("mad")` | bad、dad、mad | — |
| `search("pad")` | 没有 p 分支 | `False` |
| `search("bad")` | 精确命中 bad | `True` |
| `search(".ad")` | 首个字符可选 b、d 或 m | `True` |
| `search("b..")` | 从 b 出发再走两步可到词尾 | `True` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

只有 bad 时，查询 ba 已经走完输入，却只到达一个前缀。必须检查 isEnd 才能确认确有这个单词。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **Trie 分支搜索通配符**。

添加时沿 $26$ 叉路径建结点；搜索遇到普通字符则走固定边，遇到 $.$ 则对所有非空孩子分支，终点需为词尾。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、idx 满足什么条件才执行下面的操作？
2. 用 node、idx 选取正确的下标并计算本轮的值
3. 补全递归参数和返回值，考虑 word、trie
4. c、node、idx 何时已能断定条件不成立？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    Trie[] children = new Trie[26];
    boolean isEnd;
}

class WordDictionary {
    private Trie trie;

    public WordDictionary() {
        trie = new Trie();
    }

    public void addWord(String word) {
        Trie node = trie;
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
        return /* TODO 3 · 补全递归参数和返回值，考虑 word、trie */;
    }

    private boolean search(String word, Trie node) {
        for (int i = 0; i < word.length(); ++i) {
            char c = word.charAt(i);
            int idx = c - 'a';
            if (/* TODO 4 · c、node、idx 何时已能断定条件不成立？ */) {
                return false;
            }
            if (c == '.') {
                for (Trie child : node.children) {
                    if (/* TODO 5 · child、word、i 何时可直接判定成功？ */) {
                        return true;
                    }
                }
                return false;
            }
            node = node.children[idx];
        }
        return node.isEnd;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · Trie 分支搜索通配符</summary>

```java
class Trie {
    Trie[] children = new Trie[26];
    boolean isEnd;
}

class WordDictionary {
    private Trie trie;

    public WordDictionary() {
        trie = new Trie();
    }

    public void addWord(String word) {
        Trie node = trie;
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
        return search(word, trie);
    }

    private boolean search(String word, Trie node) {
        for (int i = 0; i < word.length(); ++i) {
            char c = word.charAt(i);
            int idx = c - 'a';
            if (c != '.' && node.children[idx] == null) {
                return false;
            }
            if (c == '.') {
                for (Trie child : node.children) {
                    if (child != null && search(word.substring(i + 1), child)) {
                        return true;
                    }
                }
                return false;
            }
            node = node.children[idx];
        }
        return node.isEnd;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0211DesignAddAndSearchWordsDataStructure`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `WordDictionary`。各语言的实现编号见第 11 节。

`python3 run.py --id 211 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 211 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 点可以匹配任意字母，需要分支 DFS。

只有 bad 时，查询 ba 已经走完输入，却只到达一个前缀。必须检查 isEnd 才能确认确有这个单词。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | Trie 分支搜索通配符 | 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。 |
| Java 2 | 字典树 | 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。 |
| C++ 2 | param_2 = obj.search(word) | 时间复杂度：添加单词为 O(字符串长度)，查询为 O(26 ^ {字符串长度})。 空间复杂度： O(所有添加了单词的字符串长度 * 26)。 |

## 12 · 解法与取舍

先对照 **Trie 分支搜索通配符** 与 **字典树**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>Trie 分支搜索通配符 · 补充实现</summary>

```python
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

class WordDictionaryV1:
    def __init__(self):
        self.trie = TrieV1()

    def addWord(self, word: str) -> None:
        node = self.trie
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, word: str) -> bool:
        def search(word, node):
            for i in range(len(word)):
                c = word[i]
                idx = ord(c) - ord('a')
                if c != '.' and node.children[idx] is None:
                    return False
                if c == '.':
                    for child in node.children:
                        if child is not None and search(word[i + 1 :], child):
                            return True
                    return False
                node = node.children[idx]
            return node.is_end

        return search(word, self.trie)

# Your WordDictionaryV1 object will be instantiated and called as such:
# obj = WordDictionaryV1()
# obj.addWord(word)
# param_2 = obj.search(word)
```

</details>

<details>
<summary>字典树</summary>

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。

</details>

<details>
<summary>param_2 = obj.search(word)</summary>

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。

</details>

## 13 · 面试追问

**点号能匹配空串或多个字符吗？**

<details>
<summary>展开参考思路</summary>

不能。一次点号恰好消耗一个字符，因此递归要同时进入下一层节点，并从模式的下一位开始匹配。

</details>

## 14 · 英文回答

> I follow one trie edge for a literal and try existing child edges for a dot. After consuming the pattern, I check the end-of-word flag.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 插入查找前缀，终止标记区分完整词与前缀 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 网格路径与 Trie 节点同步推进 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 每个前缀输出字典序最小三个候选 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [386 字典序排数](<LT_0386_Trie与字典检索_字典序排数.md>) | 迭代：输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。   从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/design-add-and-search-words-data-structure/) · [美国站](https://leetcode.com/problems/design-add-and-search-words-data-structure/) · [中文官方正文](https://leetcode.cn/problems/design-add-and-search-words-data-structure/solutions/tian-jia-yu-sou-suo-dan-ci-shu-ju-jie-go-n4ud/)

官方正文列出 方法一：字典树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/211.%20Add%20and%20Search%20Word%20-%20Data%20structure%20design) · [C++2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/211.%20Design%20Add%20and%20Search%20Words%20Data%20Structure%20%E6%B7%BB%E5%8A%A0%E4%B8%8E%E6%90%9C%E7%B4%A2%E5%8D%95%E8%AF%8D%20-%20%E6%95%B0%E6%8D%AE%E7%BB%93%E6%9E%84%E8%AE%BE%E8%AE%A1.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 22.57，B 覆盖 12.45，C 官方清单 14.0，T 迁移 15.0，E 学习成本 4.0。

</details>
