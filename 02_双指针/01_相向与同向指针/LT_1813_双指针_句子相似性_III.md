# LT_1813_双指针_句子相似性_III

[Java（2 解）](<java/LT1813SentenceSimilarityIii.java>) · [Python（2 解）](<python/lt1813_sentence_similarity_iii.py>) · [C++（2 解）](<cpp/LT1813SentenceSimilarityIii.cpp>)

全局 **#1379 / 2000** · **23.92 分** · 中等 · 02_双指针 / 01_相向与同向指针

中国站 1813 · 美国站 1813 · Sentence Similarity III · 数组、双指针、字符串

[中国站](https://leetcode.cn/problems/sentence-similarity-iii/) · [美国站](https://leetcode.com/problems/sentence-similarity-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定两个字符串 sentence1 和 sentence2 ，每个表示由一些单词组成的一个句子。句子是一系列由 单个 空格分隔的 单词 ，且开头和结尾没有多余空格。每个单词都只包含大写和小写英文字母。

如果两个句子 s1 和 s2 ，可以通过往其中一个句子插入一个任意的句子（可以是空句子）而得到另一个句子，那么我们称这两个句子是 相似的 。 注意 ，插入的句子必须与现有单词用空白隔开。

比方说，

s1 = "Hello Jane" 与 s2 = "Hello my name is Jane" ，我们可以往 s1 中 "Hello" 和 "Jane" 之间插入 "my name is" 得到 s2 。
s1 = "Frog cool" 与 s2 = "Frogs are cool" 不是相似的，因为尽管往 s1 中插入 "s are" ，它没有与 "Frog" 用空格隔开。

给你两个句子 sentence1 和 sentence2 ，如果 sentence1 和 sentence2 是 相似 的，请你返回 true ，否则返回 false 。

1 <= sentence1.length, sentence2.length <= 100
sentence1 和 sentence2 都只包含大小写英文字母和空格。
sentence1 和 sentence2 中的单词都只由单个空格隔开。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `sentence1 = "My name is Haley", sentence2 = "My Haley"` | `true` |
| 2 | `sentence1 = "of", sentence2 = "A lot of words"` | `false` |

将两句按空格拆成词数组并保证第一句不短于第二句。

## 03 · 先想一个直接做法

较短句须能通过在某一处插入一段连续单词变成较长句，即较短句是较长句的一个「前缀加后缀」拼接。若枚举插入位置并逐词比较，单词数虽不大，但逻辑易与「可在多处插入」混淆。

## 04 · 找到瓶颈

将两句按空格拆成词数组并保证第一句不短于第二句。从左对齐统计公共前缀，从右对齐统计公共后缀；若二者长度之和覆盖较短句的全部单词，则中间缺口至多一段，恰为一次插入。

## 05 · 推导算法

<details>
<summary>查看推导 · 双指针</summary>

较短句须能通过在某一处插入一段连续单词变成较长句，即较短句是较长句的一个「前缀加后缀」拼接。若枚举插入位置并逐词比较，单词数虽不大，但逻辑易与「可在多处插入」混淆。 将两句按空格拆成词数组并保证第一句不短于第二句。从左对齐统计公共前缀，从右对齐统计公共后缀；若二者长度之和覆盖较短句的全部单词，则中间缺口至多一段，恰为一次插入。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `sentence1 = "My name is Haley", sentence2 = "My Haley"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `words1, words2 = (sentence1.split(), sentence2.split())` | `sentence1="My name is Haley", sentence2="My Haley"` | `words1=["My","name","is","Haley"], words2=["My","Haley"]` |
| `m, n = (len(words1), len(words2))` | `words1=["My","name","is","Haley"]` | `m=4, n=2` |
| 判断 `m < n` | `m=4, n=2, sentence1="My name is Haley"` | `False` |
| `i = j = 0` | — | `i=0, j=0` |
| `i += 1` | `i=0` | `i=1` |
| `j += 1` | `j=0` | `j=1` |
| 返回 `i + j >= n` | `sentence1="My name is Haley", sentence2="My Haley"` | `True` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

比较“我 今天 去 上班”和“我 上班”，从两头划去相同的词后，较短的句子还剩什么？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **双指针**。

从左对齐统计公共前缀，从右对齐统计公共后缀；若二者长度之和覆盖较短句的全部单词，则中间缺口至多一段，恰为一次插入。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. words1、words2 如何比较？注意等号归哪一侧
2. i、n、words1 满足什么边界关系才继续循环？
3. j、n、words1 满足什么边界关系才继续循环？
4. 用 i、j、n 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        var words1 = sentence1.split(" ");
        var words2 = sentence2.split(" ");
        if (/* TODO 1 · words1、words2 如何比较？注意等号归哪一侧 */) {
            var t = words1;
            words1 = words2;
            words2 = t;
        }
        int m = words1.length, n = words2.length;
        int i = 0, j = 0;
        while (/* TODO 2 · i、n、words1 满足什么边界关系才继续循环？ */) {
            ++i;
        }
        while (/* TODO 3 · j、n、words1 满足什么边界关系才继续循环？ */) {
            ++j;
        }
        return /* TODO 4 · 用 i、j、n 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 双指针</summary>

```java
class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        var words1 = sentence1.split(" ");
        var words2 = sentence2.split(" ");
        if (words1.length < words2.length) {
            var t = words1;
            words1 = words2;
            words2 = t;
        }
        int m = words1.length, n = words2.length;
        int i = 0, j = 0;
        while (i < n && words1[i].equals(words2[i])) {
            ++i;
        }
        while (j < n && words1[m - 1 - j].equals(words2[n - 1 - j])) {
            ++j;
        }
        return i + j >= n;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1813SentenceSimilarityIii`，包名 `com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite`。题目入口 `areSentencesSimilar`。各语言的实现编号见第 11 节。

`python3 run.py --id 1813 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 1813 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `i + j >= n` 改为 `i + j > n`，两边相等时这个条件会从真变假。本地样例 3 的参数为 `["Eating right now","Eating"]`，修改后得到 `False`，参考结果为 `True`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 双指针 | 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为两个句子的长度之和。 |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间 O(n)，空间 O(n) |

## 12 · 解法与取舍

先对照 **双指针** 与 **逐项维护状态**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>双指针 · 补充实现</summary>

```python
class Solution:
    def areSentencesSimilar(self, sentence1: str, sentence2: str) -> bool:
        words1, words2 = sentence1.split(), sentence2.split()
        m, n = len(words1), len(words2)
        if m < n:
            words1, words2 = words2, words1
            m, n = n, m
        i = j = 0
        while i < n and words1[i] == words2[i]:
            i += 1
        while j < n and words1[m - 1 - j] == words2[n - 1 - j]:
            j += 1
        return i + j >= n
```

</details>

<details>
<summary>逐项维护状态</summary>

完整实现位于本题的 Python 文件。返回处 `return i == m` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**两个指针放在同一层循环里，就一定是线性时间吗？**

<details>
<summary>展开参考思路</summary>

要看移动总次数。若两者只单向走完数组，总移动次数至多约 2n。若每一轮都重置另一个指针，仍可能是平方时间。

</details>

## 14 · 英文回答

> I’ll walk through one step of `areSentencesSimilar` using the Python version. With `m=4, n=2, sentence1="My name is Haley"`, the condition `m < n` evaluates to `False`.

> I keep two indices and use the current comparison to decide which one moves. I check where they stop, especially on very short inputs.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2109 向字符串添加空格](<LT_2109_双指针_向字符串添加空格.md>) | 同一专题。比较「向字符串添加空格」的双指针与本题的双指针各自维护什么状态。 |
| [821 字符的最短距离](<LT_0821_双指针_字符的最短距离.md>) | 同一专题。比较「字符的最短距离」的两次遍历与本题的双指针各自维护什么状态。 |
| [522 最长特殊序列 II](<LT_0522_双指针_最长特殊序列_II.md>) | 同一专题。比较「最长特殊序列 II」的判断子序列与本题的双指针各自维护什么状态。 |
| [809 情感丰富的文字](<LT_0809_双指针_情感丰富的文字.md>) | 同一专题。比较「情感丰富的文字」的遍历计数 + 双指针与本题的双指针各自维护什么状态。 |
| [524 通过删除字母匹配到字典里最长单词](<LT_0524_双指针_通过删除字母匹配到字典里最长单词.md>) | 同一专题。比较「通过删除字母匹配到字典里最长单词」的判断子序列与本题的双指针各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/sentence-similarity-iii/) · [美国站](https://leetcode.com/problems/sentence-similarity-iii/) · [中文官方正文](https://leetcode.cn/problems/sentence-similarity-iii/solutions/ju-zi-xiang-si-xing-iii-by-leetcode-solu-vjy7/)

官方正文列出 方法一：字符串按空格分割 + 双指针。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1813.Sentence%20Similarity%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1813.%20Sentence%20Similarity%20III)

公司样本命中 Google、TikTok。F 频率 8.07，B 覆盖 5.85，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
