# LT_0557_字符串专项_反转字符串中的单词_III

[Java（3 解）](<java/LT0557ReverseWordsInAStringIII.java>) · [Python（3 解）](<python/lt0557_reverse_words_in_a_string_iii.py>) · [C++（3 解）](<cpp/LT0557ReverseWordsInAStringIII.cpp>)

全局 **#0503 / 2000** · **40.70 分** · 简单 · 17_字符串专项 / 02_字符扫描与构造

中国站 557 · 美国站 557 · Reverse Words in a String III · 双指针、字符串

[中国站](https://leetcode.cn/problems/reverse-words-in-a-string-iii/) · [美国站](https://leetcode.com/problems/reverse-words-in-a-string-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个字符串 s ，你需要反转字符串中每个单词的字符顺序，同时仍保留空格和单词的初始顺序。

1 <= s.length <= 5 * 10^(4)
s 包含可打印的 ASCII 字符。
s 不包含任何开头或结尾空格。
s 里 至少 有一个词。
s 中的所有单词都用一个空格隔开。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "Let's take LeetCode contest"` | `"s'teL ekat edoCteeL tsetnoc"` |
| 2 | `s = "Mr Ding"` | `"rM gniD"` |

`split` 得到单词数组，每个单词 `[::-1]` 后用空格连接。

## 03 · 先想一个直接做法

要反转每个单词，单词之间的空格保留。

## 04 · 找到瓶颈

按空格切开、逐词反转再拼回即可。

## 05 · 推导算法

<details>
<summary>查看推导 · 模拟</summary>

要反转每个单词，单词之间的空格保留。按空格切开、逐词反转再拼回即可。
`split` 得到单词数组，每个单词 `[::-1]` 后用空格连接。不必自己维护双指针，除非题目禁止库函数。

我们可以将字符串 $s$ 按照空格分割成单词数组 $words$，然后将每个单词反转后再拼接成字符串。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `s = "Let's take LeetCode contest"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 逐项计算 `t[::-1]` | `t="Let's"` | `"s'teL"` |
| 逐项计算 `t[::-1]` | `t="take"` | `"ekat"` |
| 逐项计算 `t[::-1]` | `t="LeetCode"` | `"edoCteeL"` |
| 逐项计算 `t[::-1]` | `t="contest"` | `"tsetnoc"` |
| 返回 `' '.join((t[::-1] for t in s.split()))` | — | `"s'teL ekat edoCteeL tsetnoc"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

保持单词顺序，只反转单词内部。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **模拟**。

不必自己维护双指针，除非题目禁止库函数。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 s 推导 words 的取值
2. 用 words 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String reverseWords(String s) {
        String[] words = /* TODO 1 · 用 s 推导 words 的取值 */;
        for (int i = 0; i < words.length; ++i) {
            words[i] = new StringBuilder(words[i]).reverse().toString();
        }
        return /* TODO 2 · 用 words 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 模拟</summary>

```java
class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        for (int i = 0; i < words.length; ++i) {
            words[i] = new StringBuilder(words[i]).reverse().toString();
        }
        return String.join(" ", words);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0557ReverseWordsInAStringIII`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.parsing`。题目入口 `reverseWords`。各语言的实现编号见第 11 节。

`python3 run.py --id 557 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 557 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 保持单词顺序，只反转单词内部。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。 |
| Java 2 · Python 2 · C++ 2 | 双指针 - I | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 双指针 - II | 时间: O(n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **模拟** 与 **双指针 - I**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>模拟 · 补充实现</summary>

```python
class Solution:
    def reverseWords(self, s: str) -> str:
        return " ".join(t[::-1] for t in s.split())
```

</details>

<details>
<summary>双指针 - I</summary>

We can reverse each word in place by identifying word boundaries and using two pointers to swap characters within each word. As we scan through the string, we track where each word starts. When we encounter a space or reach the end, we know the word boundaries and can reverse that segment. This approach modifies a character array copy of the string directly.

</details>

<details>
<summary>双指针 - II</summary>

This is a cleaner variation of the two-pointer approach. Instead of checking for word boundaries at every position, we explicitly find each word by scanning for non-space characters. Once we locate a word's start, we scan to find its end, reverse the word in place, then jump to the next word. This makes the logic more explicit and easier to follow.

</details>

## 13 · 面试追问

**把条件换成「541 反转字符串 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

每 2k 个字符反转前 k 个

</details>

## 14 · 英文回答

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

> Let me test `reverseWords` with `s = "Let's take LeetCode contest"`. The sample gives `"s'teL ekat edoCteeL tsetnoc"`. I would trace the step that produces this result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [541 反转字符串 II](<LT_0541_字符串专项_反转字符串_II.md>) | 每 2k 个字符反转前 k 个 |
| [151 反转字符串中的单词](<LT_0151_字符串专项_反转字符串中的单词.md>) | 反转单词顺序并规范空格 |
| [792 匹配子序列的单词数](<LT_0792_字符串专项_匹配子序列的单词数.md>) | 分桶：s 长 5\times 10^4，对每个词在 s 上双指针可能反复扫 s。把词按「下一个待匹配字母」分到 26 个桶，扫 s 时只推进当前字母的桶。   词匹配完则计数，否则把剩余后缀丢进新首字母的桶。每个词的每个字符只处理一次 |
| [345 反转字符串中的元音字母](<../../02_双指针/01_相向与同向指针/LT_0345_双指针_反转字符串中的元音字母.md>) | 仅交换两端元音 |
| [392 判断子序列](<../../02_双指针/01_相向与同向指针/LT_0392_双指针_判断子序列.md>) | 只向前推进目标指针，判断子序列 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/reverse-words-in-a-string-iii/) · [美国站](https://leetcode.com/problems/reverse-words-in-a-string-iii/) · [中文官方正文](https://leetcode.cn/problems/reverse-words-in-a-string-iii/solutions/fan-zhuan-zi-fu-chuan-zhong-de-dan-ci-iii-by-lee-2/)

官方正文列出 方法一：使用额外空间、方法二：原地解法。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0557.Reverse%20Words%20in%20a%20String%20III/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-words-in-a-string-iii.md)

公司样本命中 Google、Amazon、Meta。F 频率 13.80，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

</details>
