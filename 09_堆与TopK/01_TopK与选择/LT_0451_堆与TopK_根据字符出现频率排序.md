# LT_0451_堆与TopK_根据字符出现频率排序

[Java（3 解）](<java/LT0451SortCharactersByFrequency.java>) · [Python（3 解）](<python/lt0451_sort_characters_by_frequency.py>) · [C++（3 解）](<cpp/LT0451SortCharactersByFrequency.cpp>)

全局 **#0315 / 2000** · **50.01 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 451 · 美国站 451 · Sort Characters By Frequency · 哈希表、字符串、桶排序、计数、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/sort-characters-by-frequency/) · [美国站](https://leetcode.com/problems/sort-characters-by-frequency/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个字符串 s ，根据字符出现的 频率 对其进行 降序排序 。一个字符出现的 频率 是它出现在字符串中的次数。

返回 已排序的字符串 。如果有多个答案，返回其中任何一个。

1 <= s.length <= 5 * 10^(5)
s 由大小写英文字母和数字组成

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "tree"` | `"eert"` |
| 2 | `s = "cccaaa"` | `"aaaccc"` |

先试算 `frequencySort` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

按出现次数降序重排字符，相同次数的相对次序任意。计数后若用桶按次数收集，需要次数上界；字符种类很少，直接排序键值对即可。

## 04 · 找到瓶颈

哈希表统计频次，按次数降序排序，再把字符重复 $v$ 次拼接。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表 + 排序</summary>

按出现次数降序重排字符，相同次数的相对次序任意。计数后若用桶按次数收集，需要次数上界；字符种类很少，直接排序键值对即可。
哈希表统计频次，按次数降序排序，再把字符重复 $v$ 次拼接。
排序对象是不同字符而不是整个串，复杂度随字符集而非 $nlog n$ 的全串排序。

我们用哈希表 $cnt$ 统计字符串 $s$ 中每个字符出现的次数，然后将 $cnt$ 中的键值对按照出现次数降序排序，最后按照排序后的顺序拼接字符串即可。

**对照 Java 的关键语句**

1. 按出现次数降序重排字符，相同次数的相对次序任意。计数后若用桶按次数收集，需要次数上界；字符种类很少，直接排序键值对即可。 哈希表统计频次，按次数降序排序，再把字符重复 v 次拼接。 排序对象是不同字符而不是整个串，复杂度随字符集而非 n\log n 的全串排序。
2. cnt 用 s.charAt(i) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。

</details>

## 06 · 手动推演

这道题存在多种合法输出或不同的输出顺序。按题意检查结果，第 02 节只展示一种可能。

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `s = "tree"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 计算 `Counter(s)` | `s="tree"` | `{"t":1,"r":1,"e":2}` |
| `cnt = Counter(s)` | `s="tree"` | `cnt={"t":1,"r":1,"e":2}` |
| 逐项计算 `c * v` | `c="e", v=2` | `"ee"` |
| 逐项计算 `c * v` | `c="t", v=1` | `"t"` |
| 逐项计算 `c * v` | `c="r", v=1` | `"r"` |
| 返回 `''.join((c * v for c, v in sorted(cnt.items(), key=lambda x: -x[1])))` | `s="tree", cnt={"t":1,"r":1,"e":2}` | `"eetr"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

输出对象改为完整频率排序字符串。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表 + 排序**。

按出现次数降序重排字符，相同次数的相对次序任意。计数后若用桶按次数收集，需要次数上界；字符种类很少，直接排序键值对即可。 哈希表统计频次，按次数降序排序，再把字符重复 v 次拼接。 排序对象是不同字符而不是整个串，复杂度随字符集而非 n\log n 的全串排序。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 更新 cnt 的键值映射，考虑 s、i
2. 为 cs 选择排序键和方向，考虑相等情况
3. 向 ans 追加本轮生成的内容，检查 c

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> cnt = new HashMap<>(52);
        for (int i = 0; i < s.length(); ++i) {
            /* TODO 1 · 更新 cnt 的键值映射，考虑 s、i */;
        }
        List<Character> cs = new ArrayList<>(cnt.keySet());

        /* TODO 2 · 为 cs 选择排序键和方向，考虑相等情况 */;
        StringBuilder ans = new StringBuilder();
        for (char c : cs) {
            for (int v = cnt.get(c); v > 0; --v) {
                /* TODO 3 · 向 ans 追加本轮生成的内容，检查 c */;
            }
        }
        return ans.toString();
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表 + 排序</summary>

```java
class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> cnt = new HashMap<>(52);
        for (int i = 0; i < s.length(); ++i) {
            cnt.merge(s.charAt(i), 1, Integer::sum);
        }
        List<Character> cs = new ArrayList<>(cnt.keySet());

        cs.sort((a, b) -> cnt.get(b) - cnt.get(a));
        StringBuilder ans = new StringBuilder();
        for (char c : cs) {
            for (int v = cnt.get(c); v > 0; --v) {
                ans.append(c);
            }
        }
        return ans.toString();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0451SortCharactersByFrequency`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `frequencySort`。各语言的实现编号见第 11 节。

`python3 run.py --id 451 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 451 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 输出对象改为完整频率排序字符串。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 排序 | 时间复杂度 O(n + k log k)，空间复杂度 O(n + k)。其中 n 为字符串 s 的长度，而 k 为不同字符的个数。 |
| Java 2 · Python 2 · C++ 2 | Bucket Sort | 时间: O(n) 空间: O(n) |
| Java 3 | 排序 | 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm. |
| Python 3 | Frequency 排序 | 时间: O(n) 空间: O(n) for the output string. |
| C++ 3 | 优先级队列 | n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。 |

## 12 · 解法与取舍

先对照 **哈希表 + 排序** 与 **Bucket Sort**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 + 排序 · 补充实现</summary>

```python
class Solution:
    def frequencySort(self, s: str) -> str:
        cnt = Counter(s)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return ''.join(c * v for c, v in sorted(cnt.items(), key=lambda x: -x[1]))
```

</details>

<details>
<summary>Bucket Sort</summary>

Bucket sort avoids comparison-based sorting entirely. Since frequencies range from 1 to n (the string length), we create buckets indexed by frequency. Each bucket holds characters that appear exactly that many times. By iterating from the highest frequency bucket down to the lowest, we naturally process characters in the required order.

</details>

<details>
<summary>排序</summary>

To sort characters by frequency, we first need to know how often each character appears. Once we have the frequencies, we can sort the entire string using a custom comparator that prioritizes higher frequencies. Characters with the same frequency are sorted alphabetically for consistency.

</details>

<details>
<summary>Frequency 排序</summary>

Instead of sorting all characters individually, we can sort the unique characters by their frequencies. This is more efficient because the number of unique characters is bounded (at most 62 for alphanumeric). After sorting the unique characters, we build the result by repeating each character according to its frequency.

</details>

<details>
<summary>优先级队列</summary>

C++默认的priority_queue是大顶堆。

C++构造把字符重复多次的新字符串的一个方法是append方法，第一个参数是整形表示重复次数，第二个参数是字符。

C++代码如下：

</details>

## 13 · 面试追问

**把条件换成「347 前 K 个高频元素」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

频率排序的 TopK

</details>

## 14 · 英文回答

> I’ll walk through one step of `frequencySort` using the Python version. With `s="tree", cnt={"t":1,"r":1,"e":2}`, the expression `''.join((c * v for c, v in sorted(cnt.items(), key=lambda x: -x[1])))` returns `"eetr"`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |
| [594 最长和谐子序列](<../../01_数组与哈希/01_查找与计数/LT_0594_数组与哈希_最长和谐子序列.md>) | 候选值只能相差一，比较相邻频次 |
| [703 数据流中的第 K 大元素](<LT_0703_堆与TopK_数据流中的第_K_大元素.md>) | 数据流持续到来，固定大小 K 的堆 |
| [229 多数元素 II](<../../01_数组与哈希/01_查找与计数/LT_0229_数组与哈希_多数元素_II.md>) | 阈值改为三分之一，只需两个候选且必须验票 |
| [1365 有多少小于当前数字的数字](<../../01_数组与哈希/01_查找与计数/LT_1365_数组与哈希_有多少小于当前数字的数字.md>) | 转为小于当前值的累计频次 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/sort-characters-by-frequency/) · [美国站](https://leetcode.com/problems/sort-characters-by-frequency/) · [中文官方正文](https://leetcode.cn/problems/sort-characters-by-frequency/solutions/gen-ju-zi-fu-chu-xian-pin-lu-pai-xu-by-l-zmvy/)

官方正文列出 方法一：按照出现频率排序、方法二：桶排序。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0451.Sort%20Characters%20By%20Frequency/README.md) · [C++2 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-characters-by-frequency.md) · [C++3](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/451.%20Sort%20Characters%20By%20Frequency%20%E6%A0%B9%E6%8D%AE%E5%AD%97%E7%AC%A6%E5%87%BA%E7%8E%B0%E9%A2%91%E7%8E%87%E6%8E%92%E5%BA%8F.md)

公司样本命中 Google、Amazon、Meta。F 频率 24.11，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
