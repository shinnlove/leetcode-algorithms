# LT_0900_数据结构设计_RLE_迭代器

[Java（1 解）](<java/LT0900RleIterator.java>) · [Python（1 解）](<python/lt0900_rle_iterator.py>) · [C++（1 解）](<cpp/LT0900RleIterator.cpp>)

全局 **#1821 / 2000** · **19.91 分** · 中等 · 14_数据结构设计 / 02_容器与交互设计

中国站 900 · 美国站 900 · RLE Iterator · 设计、数组、计数、迭代器

[中国站](https://leetcode.cn/problems/rle-iterator/) · [美国站](https://leetcode.com/problems/rle-iterator/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

我们可以使用游程编码(即 RLE )来编码一个整数序列。在偶数长度 encoding ( 从 0 开始 )的游程编码数组中，对于所有偶数 i ， encoding[i] 告诉我们非负整数 encoding[i + 1] 在序列中重复的次数。

例如，序列 arr = [8,8,8,5,5] 可以被编码为 encoding =[3,8,2,5] 。 encoding =[3,8,0,9,2,5] 和 encoding =[2,8,1,8,2,5] 也是 arr 有效的 RLE 。

给定一个游程长度的编码数组，设计一个迭代器来遍历它。

实现 RLEIterator 类:

RLEIterator(int[] encoded) 用编码后的数组初始化对象。
int next(int n) 以这种方式耗尽后 n 个元素并返回最后一个耗尽的元素。如果没有剩余的元素要耗尽，则返回 -1 。

2 <= encoding.length <= 1000
encoding.length 为偶
0 <= encoding[i] <= 10^(9)
1 <= n <= 10^(9)
每个测试用例调用 next 不高于 1000 次

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["RLEIterator","next","next","next","next"]，参数 [[[3,8,0,9,2,5]],[2],[1],[1],[2]]` | `[null,8,8,5,-1]` |

因此必须直接在压缩表示上消耗。

## 03 · 先想一个直接做法

游程次数可达 $10^9$，若将编码展开成完整序列，空间无法承受；每次 `next` 的 $n$ 同样可达 $10^9$，按元素逐个消耗也不现实。

## 04 · 找到瓶颈

两个指针只向前移动，全部查询合计线性扫描一遍编码。

## 05 · 推导算法

<details>
<summary>查看推导 · 维护两个指针</summary>

游程次数可达 $10^9$，若将编码展开成完整序列，空间无法承受；每次 `next` 的 $n$ 同样可达 $10^9$，按元素逐个消耗也不现实。 因此必须直接在压缩表示上消耗。当前游程剩余量为 $encoding[i]-j$，若小于待消耗的 $n$，则整段跳过并把 $i$ 前进 $2$；否则只在本段内推进 $j$。两个指针只向前移动，全部查询合计线性扫描一遍编码。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `([3,8,0,9,2,5])` | `encoding=[3,8,0,9,2,5], i=0, j=0` | — |
| `next(2)` | `encoding=[3,8,0,9,2,5], i=0, j=2` | `8` |
| `next(1)` | `encoding=[3,8,0,9,2,5], i=0, j=3` | `8` |
| `next(1)` | `encoding=[3,8,0,9,2,5], i=4, j=1` | `5` |
| `next(2)` | `encoding=[3,8,0,9,2,5], i=6, j=0` | `-1` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

当前游程剩余量为 $encoding[i]-j$，若小于待消耗的 $n$，则整段跳过并把 $i$ 前进 $2$；否则只在本段内推进 $j$。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **维护两个指针**。

两个指针只向前移动，全部查询合计线性扫描一遍编码。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. encoding、i、j 如何比较？注意等号归哪一侧
2. 用 encoding、i、j 计算这一轮的贡献
3. 推导 next 的返回值，考虑 encoding、i

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class RLEIterator {
    private int[] encoding;
    private int i;
    private int j;

    public RLEIterator(int[] encoding) {
        this.encoding = encoding;
    }

    public int next(int n) {
        while (i < encoding.length) {
            if (/* TODO 1 · encoding、i、j 如何比较？注意等号归哪一侧 */) {
                n -= /* TODO 2 · 用 encoding、i、j 计算这一轮的贡献 */;
                i += 2;
                j = 0;
            } else {
                j += n;
                return /* TODO 3 · 推导 next 的返回值，考虑 encoding、i */;
            }
        }
        return -1;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 维护两个指针</summary>

```java
class RLEIterator {
    private int[] encoding;
    private int i;
    private int j;

    public RLEIterator(int[] encoding) {
        this.encoding = encoding;
    }

    public int next(int n) {
        while (i < encoding.length) {
            if (encoding[i] - j < n) {
                n -= (encoding[i] - j);
                i += 2;
                j = 0;
            } else {
                j += n;
                return encoding[i + 1];
            }
        }
        return -1;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0900RleIterator`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `RLEIterator`。各语言的实现编号见第 11 节。

`python3 run.py --id 900 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 900 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `encoding[i] - j < n`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　数组删除中间元素后，后面的下标会改变。若用末尾元素补位，记得同步更新被移动元素的位置记录。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 维护两个指针 | 时间复杂度 O(n + q)，空间复杂度 O(n)。其中 n 是游程编码的长度，而 q 是调用 `next(n)` 的次数。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>维护两个指针 · 补充实现</summary>

```python
class RLEIteratorV1:
    def __init__(self, encoding: list[int]):
        self.encoding = encoding
        self.i = 0
        self.j = 0

    def next(self, n: int) -> int:
        while self.i < len(self.encoding):
            if self.encoding[self.i] - self.j < n:
                n -= self.encoding[self.i] - self.j
                self.i += 2
                self.j = 0
            else:
                self.j += n
                return self.encoding[self.i + 1]
        return -1

# Your RLEIteratorV1 object will be instantiated and called as such:
# obj = RLEIteratorV1(encoding)
# param_1 = obj.next(n)
```

</details>

## 13 · 面试追问

**为什么要测试一连串操作，不能只把每个接口单测一次？**

<details>
<summary>展开参考思路</summary>

一次删除可能留下过期索引，直到下次读取或重新插入同一个键才会暴露。可用慢速列表作为对照逐步检查。

</details>

## 14 · 英文回答

**专题表达练习**

> I would trace `next` on one instance of `RLEIterator`. Which fields have to survive the call? The next operation must see the updated state.

> I define what must stay consistent after each operation, then test sequences that insert, update, remove, and reuse the same key.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2013 检测正方形](<LT_2013_数据结构设计_检测正方形.md>) | 同一专题。比较「检测正方形」的哈希表与本题的维护两个指针各自维护什么状态。 |
| [281 锯齿迭代器](<LT_0281_数据结构设计_锯齿迭代器.md>) | 同一专题。比较「锯齿迭代器」的Two-Pointers与本题的维护两个指针各自维护什么状态。 |
| [604 迭代压缩字符串](<LT_0604_数据结构设计_迭代压缩字符串.md>) | 同一专题。比较「迭代压缩字符串」的解析存储与本题的维护两个指针各自维护什么状态。 |
| [380 O(1) 时间插入、删除和获取随机元素](<LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素」的稠密数组与位置哈希，交换末项删除与本题的维护两个指针各自维护什么状态。 |
| [348 设计井字棋](<LT_0348_数据结构设计_设计井字棋.md>) | 同一专题。比较「设计井字棋」的计数与本题的维护两个指针各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/rle-iterator/) · [美国站](https://leetcode.com/problems/rle-iterator/) · [中文官方正文](https://leetcode.cn/problems/rle-iterator/solutions/rle-die-dai-qi-by-leetcode/)

官方正文列出 方法一：维护下一个元素的位置和删除次数。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0900.RLE%20Iterator/README.md)

公司样本命中 Google。F 频率 6.61，B 覆盖 3.30，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
