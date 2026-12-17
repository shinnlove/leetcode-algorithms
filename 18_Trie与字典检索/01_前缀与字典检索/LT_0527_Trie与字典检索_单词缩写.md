# LT_0527_Trie与字典检索_单词缩写

[Java（3 解）](<java/LT0527WordAbbreviation.java>) · [Python（3 解）](<python/lt0527_word_abbreviation.py>) · [C++（3 解）](<cpp/LT0527WordAbbreviation.cpp>)

全局 **#1806 / 2000** · **20.11 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 527 · 美国站 527 · Word Abbreviation · 贪心、字典树、数组、字符串、排序

[中国站](https://leetcode.cn/problems/word-abbreviation/) · [美国站](https://leetcode.com/problems/word-abbreviation/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个字符串数组 words ，该数组由 互不相同 的若干字符串组成，请你找出并返回每个单词的 最小缩写 。

生成缩写的规则如下 ：

初始缩写由起始字母+省略字母的数量+结尾字母组成。
若存在冲突，亦即多于一个单词有同样的缩写，则使用更长的前缀代替首字母，直到从单词到缩写的映射唯一。换而言之，最终的缩写必须只能映射到一个单词。
若缩写并不比原单词更短，则保留原样。

1 <= words.length <= 400
2 <= words[i].length <= 400
words[i] 由小写英文字母组成
words 中的所有字符串 互不相同

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `words = ["like","god","internal","me","internet","interval","intension","face","intrusion"]` | `["l2e","god","internal","me","i6t","interval","inte4n","f2e","intr4n"]` |
| 2 | `words = ["aa","aaa"]` | `["aa","aaa"]` |

先试算 `wordsAbbreviation` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

缩写形如「首字母 + 中间长度 + 尾字母」，冲突时要加长前缀直到唯一。对每对单词比较前缀在 $n ≤ 400$ 时尚可，但要反复求最长公共前缀。

## 04 · 找到瓶颈

只有长度与尾字母都相同的单词才会缩写冲突，故按 $(|w|, w[-1])$ 分组。

## 05 · 推导算法

<details>
<summary>查看推导 · 分组字典树</summary>

缩写形如「首字母 + 中间长度 + 尾字母」，冲突时要加长前缀直到唯一。对每对单词比较前缀在 $n ≤ 400$ 时尚可，但要反复求最长公共前缀。 只有长度与尾字母都相同的单词才会缩写冲突，故按 $(|w|, w[-1])$ 分组。组内插入字典树并在节点上计数；查询时走到计数为 $1$ 的深度就是可区分前缀长度。短于「缩写所能节省」时退回原词。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `words = ["like","god","internal","me","internet","interval","intension","face","intrusion"]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `(m, w[-1]) not in tries` | `m=4, w[-1]="e", tries={}` | `True` |
| 计算 `[None] * 26` | — | `[None,None,None,None,None,None,None,None,None,…]` |
| 判断 `not node.children[idx]` | `idx=21, w="interval"` | `True` |
| `ans.append(w if cnt + 2 >= len(w) else w[:cnt] + str(len(w) - cnt - 1) + w[-1])` | `cnt=1, w="like", w[-1]="e"` | `ans=["l2e"]` |
| `ans.append(w if cnt + 2 >= len(w) else w[:cnt] + str(len(w) - cnt - 1) + w[-1])` | `cnt=1, w="internet", w[-1]="t"` | `ans=["l2e","god","internal","me","i6t"]` |
| `ans.append(w if cnt + 2 >= len(w) else w[:cnt] + str(len(w) - cnt - 1) + w[-1])` | `cnt=6, w="interval", w[-1]="l"` | `ans=["l2e","god","internal","me","i6t",…]` |
| 判断 `node.cnt == 1` | `w="intrusion"` | `True` |
| 返回 `ans` | `words=["like","god","internal","me","internet",…]` | `["l2e","god","internal","me","i6t","interval","inte4n",…]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

组内插入字典树并在节点上计数；查询时走到计数为 $1$ 的深度就是可区分前缀长度。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **分组字典树**。

短于「缩写所能节省」时退回原词。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、idx 满足什么条件才执行下面的操作？
2. 用 node、idx 选取正确的下标并计算本轮的值
3. node 满足什么条件可立即得出结果？
4. 推导 search 的返回值，考虑 w

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    private final Trie[] children = new Trie[26];
    private int cnt;

    public void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            int idx = c - 'a';
            if (/* TODO 1 · node、idx 满足什么条件才执行下面的操作？ */) {
                node.children[idx] = new Trie();
            }
            node = /* TODO 2 · 用 node、idx 选取正确的下标并计算本轮的值 */;
            ++node.cnt;
        }
    }

    public int search(String w) {
        Trie node = this;
        int ans = 0;
        for (char c : w.toCharArray()) {
            ++ans;
            int idx = c - 'a';
            node = node.children[idx];
            if (/* TODO 3 · node 满足什么条件可立即得出结果？ */) {
                return ans;
            }
        }
        return /* TODO 4 · 推导 search 的返回值，考虑 w */;
    }
}

class Solution {
    public List<String> wordsAbbreviation(List<String> words) {
        Map<List<Integer>, Trie> tries = new HashMap<>();
        for (var w : words) {
            var key = List.of(w.length(), w.charAt(w.length() - 1) - 'a');
            /* TODO 5 · 更新 tries 的键值映射，考虑 key */;
            /* TODO 6 · 向 tries.get(key) 写入本轮所需的元素，考虑 tries、key、w */;
        }
        List<String> ans = new ArrayList<>();
        for (var w : words) {
            int m = w.length();
            var key = List.of(m, w.charAt(m - 1) - 'a');
            int cnt = tries.get(key).search(w);
            /* TODO 7 · 把符合条件的值放入 ans，考虑 cnt、m、w */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 分组字典树</summary>

```java
class Trie {
    private final Trie[] children = new Trie[26];
    private int cnt;

    public void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            ++node.cnt;
        }
    }

    public int search(String w) {
        Trie node = this;
        int ans = 0;
        for (char c : w.toCharArray()) {
            ++ans;
            int idx = c - 'a';
            node = node.children[idx];
            if (node.cnt == 1) {
                return ans;
            }
        }
        return w.length();
    }
}

class Solution {
    public List<String> wordsAbbreviation(List<String> words) {
        Map<List<Integer>, Trie> tries = new HashMap<>();
        for (var w : words) {
            var key = List.of(w.length(), w.charAt(w.length() - 1) - 'a');
            tries.putIfAbsent(key, new Trie());
            tries.get(key).insert(w);
        }
        List<String> ans = new ArrayList<>();
        for (var w : words) {
            int m = w.length();
            var key = List.of(m, w.charAt(m - 1) - 'a');
            int cnt = tries.get(key).search(w);
            ans.add(cnt + 2 >= m ? w : w.substring(0, cnt) + (m - cnt - 1) + w.substring(m - 1));
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0527WordAbbreviation`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `wordsAbbreviation`。各语言的实现编号见第 11 节。

`python3 run.py --id 527 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 527 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `cnt + 2 >= len(w)` 改为 `cnt + 2 > len(w)`，两边相等时这个条件会从真变假。本地样例 2 的参数为 `[["aa","aaa"]]`，修改后得到 `["aa","a1a"]`，参考结果为 `["aa","aaa"]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 分组字典树 | 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有单词的长度和。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 | 时间 O((\Sigma ／words[i]／)^2)，空间 O(\Sigma ／words[i]／) |
| Java 3 · Python 3 · C++ 3 | Group + Least Common Prefix | 时间 O(\Sigma ／words[i]／log\Sigma ／words[i]／)，空间 O(\Sigma ／words[i]／) |

## 12 · 解法与取舍

先对照 **分组字典树** 与 **枚举所有候选**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>分组字典树 · 补充实现</summary>

```python
class TrieV1:
    __slots__ = ["children", "cnt"]

    def __init__(self):
        self.children = [None] * 26
        self.cnt = 0

    def insert(self, w: str):
        node = self
        for c in w:
            idx = ord(c) - ord("a")
            if not node.children[idx]:
                node.children[idx] = TrieV1()
            node = node.children[idx]
            node.cnt += 1

    def search(self, w: str) -> int:
        node = self
        cnt = 0
        for c in w:
            cnt += 1
            idx = ord(c) - ord("a")
            node = node.children[idx]
            if node.cnt == 1:
                return cnt
        return len(w)

class Solution:
    def wordsAbbreviation(self, words: list[str]) -> list[str]:
        tries = {}
        for w in words:
            m = len(w)
            if (m, w[-1]) not in tries:
                tries[(m, w[-1])] = TrieV1()
            tries[(m, w[-1])].insert(w)
        ans = []
        for w in words:
            cnt = tries[(len(w), w[-1])].search(w)
            ans.append(
                w if cnt + 2 >= len(w) else w[:cnt] + str(len(w) - cnt - 1) + w[-1]
            )
        return ans
```

</details>

<details>
<summary>枚举所有候选</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

<details>
<summary>Group + Least Common Prefix</summary>

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「408 有效单词缩写」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「有效单词缩写」的模拟，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `wordsAbbreviation` using the Python version. With `m=4, w[-1]="e", tries={}`, the condition `(m, w[-1]) not in tries` evaluates to `True`.

> I decide what each key represents and what information I need to keep for it. Repeated keys are a useful test of the update rule.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [408 有效单词缩写](<../../02_双指针/01_相向与同向指针/LT_0408_双指针_有效单词缩写.md>) | 题面列出的相似题。对照「有效单词缩写」的模拟，观察输入条件与返回值的变化。 |
| [411 最短独占单词缩写](<../../10_回溯/03_构造枚举与剪枝/LT_0411_回溯_最短独占单词缩写.md>) | 题面列出的相似题。对照「最短独占单词缩写」的位运算，观察输入条件与返回值的变化。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的分组字典树各自维护什么状态。 |
| [472 连接词](<LT_0472_Trie与字典检索_连接词.md>) | 同一专题。比较「连接词」的前缀树 + DFS与本题的分组字典树各自维护什么状态。 |
| [1948 删除系统中的重复文件夹](<LT_1948_Trie与字典检索_删除系统中的重复文件夹.md>) | 同一专题。比较「删除系统中的重复文件夹」的字典树 + DFS与本题的分组字典树各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/word-abbreviation/) · [美国站](https://leetcode.com/problems/word-abbreviation/) · [官方正文未核实](https://leetcode.com/problems/word-abbreviation/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0527.Word%20Abbreviation/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/527.%20Word%20Abbreviation)

公司样本命中 Google、Amazon。F 频率 5.51，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。

</details>
