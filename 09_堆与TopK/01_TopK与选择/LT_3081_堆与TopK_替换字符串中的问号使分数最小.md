# LT_3081_堆与TopK_替换字符串中的问号使分数最小

[Java（3 解）](<java/LT3081ReplaceQuestionMarksInStringToMinimizeItsValue.java>) · [Python（3 解）](<python/lt3081_replace_question_marks_in_string_to_minimize_its_value.py>) · [C++（2 解）](<cpp/LT3081ReplaceQuestionMarksInStringToMinimizeItsValue.cpp>)

全局 **#1671 / 2000** · **21.04 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3081 · 美国站 3081 · Replace Question Marks in String to Minimize Its Value · 贪心、哈希表、字符串、计数、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/replace-question-marks-in-string-to-minimize-its-value/) · [美国站](https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个字符串 s 。 s[i] 要么是小写英文字母，要么是问号 '?' 。

对于长度为 m 且 只 含有小写英文字母的字符串 t ，我们定义函数 cost(i) 为下标 i 之前（也就是范围 [0, i - 1] 中）出现过与 t[i] 相同 字符出现的次数。

字符串 t 的 分数 为所有下标 i 的 cost(i) 之 和 。

比方说，字符串 t = "aab" ：

cost(0) = 0
cost(1) = 1
cost(2) = 0
所以，字符串 "aab" 的分数为 0 + 1 + 0 = 1 。

你的任务是用小写英文字母 替换 s 中 所有 问号，使 s 的 分数 最小 。

请你返回替换所有问号 '?' 之后且分数最小的字符串。如果有多个字符串的 分数最小 ，那么返回字典序最小的一个。

1 <= s.length <= 10^(5)
s[i] 要么是小写英文字母，要么是 '?' 。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "???"` | `"abc"` |
| 2 | `s = "a?a?"` | `"abac"` |

留意样例 1。第 10 节会用同一组输入，验证一处容易写错的细节。

## 03 · 先想一个直接做法

把 `?` 换成小写字母，使 $\sum freq(freq-1)/2$ 最小，且结果字典序尽量小。该平方和在频次越均衡时越小，因此每次应把一个 `?` 给当前出现次数最少的字母。

## 04 · 找到瓶颈

得到的字母多重集再按字典序填回 `?` 的位置。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列</summary>

把 `?` 换成小写字母，使 $\sum freq(freq-1)/2$ 最小，且结果字典序尽量小。 $n ≤ 10^5$。 该平方和在频次越均衡时越小，因此每次应把一个 `?` 给当前出现次数最少的字母。得到的字母多重集再按字典序填回 `?` 的位置。 小根堆维护 $26$ 个 $(cnt,c)$，弹出写入列表后排序，再按原串顺序替换问号。

**对照 Java 的关键语句**

1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
2. 先确定 t 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `s = "???"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pq = [(cnt[c], c) for c in ascii_lowercase]` | `cnt={"?":3}` | `pq=[(0,"a"),(0,"b"),(0,"c"),(0,"d"),(0,"e"),…]` |
| `heapify(pq)` | `pq=[(0,"a"),(0,"b"),(0,"c"),(0,"d"),(0,"e"),…]` | `pq=[(0,"a"),(0,"b"),(0,"c"),(0,"d"),(0,"e"),…]` |
| `v, c = pq[0]` | `pq[0]=(0,"a")` | `v=0, c="a"` |
| `heapreplace(pq, (v + 1, c))` | `v=0, c="a"` | `pq=[(0,"b"),(0,"d"),(0,"c"),(0,"h"),(0,"e"),…]` |
| `t.sort()` | `t=["a","b","c"]` | `t=["a","b","c"]` |
| `cs[i] = t[j]` | `i=0, t[0]="a", j=0` | `cs[0]="a"` |
| `j += 1` | `j=1` | `j=2` |
| 返回 `''.join(cs)` | `s="???", cs=["a","b","c"]` | `"abc"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

小根堆维护 $26$ 个 $(cnt,c)$，弹出写入列表后排序，再按原串顺序替换问号。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列**。

cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. c 满足什么条件才执行下面的操作？
2. 更新 cnt[c - 'a']，判断该处应增加还是减少
3. 向 pq 放入下一个候选，考虑 cnt、i
4. 用 p 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String minimizeStringValue(String s) {
        int[] cnt = new int[26];
        int n = s.length();
        int k = 0;
        char[] cs = s.toCharArray();
        for (char c : cs) {
            if (/* TODO 1 · c 满足什么条件才执行下面的操作？ */) {
                ++k;
            } else {
                /* TODO 2 · 更新 cnt[c - 'a']，判断该处应增加还是减少 */;
            }
        }
        PriorityQueue<int[]> pq
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        for (int i = 0; i < 26; ++i) {
            /* TODO 3 · 向 pq 放入下一个候选，考虑 cnt、i */;
        }
        int[] t = new int[k];
        for (int j = 0; j < k; ++j) {
            int[] p = pq.poll();
            t[j] = /* TODO 4 · 用 p 选取正确的下标并计算本轮的值 */;
            pq.offer(new int[] {p[0] + 1, p[1]});
        }

        Arrays.sort(t);
        for (int i = 0, j = 0; i < n; ++i) {
            if (cs[i] == '?') {
                cs[i] = /* TODO 5 · 用 t、j 选取正确的下标并计算本轮的值 */;
            }
        }
        return /* TODO 6 · 按方法返回类型构造结果，考虑 cs */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列</summary>

```java
class Solution {
    public String minimizeStringValue(String s) {
        int[] cnt = new int[26];
        int n = s.length();
        int k = 0;
        char[] cs = s.toCharArray();
        for (char c : cs) {
            if (c == '?') {
                ++k;
            } else {
                ++cnt[c - 'a'];
            }
        }
        PriorityQueue<int[]> pq
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        for (int i = 0; i < 26; ++i) {
            pq.offer(new int[] {cnt[i], i});
        }
        int[] t = new int[k];
        for (int j = 0; j < k; ++j) {
            int[] p = pq.poll();
            t[j] = p[1];
            pq.offer(new int[] {p[0] + 1, p[1]});
        }

        Arrays.sort(t);
        for (int i = 0, j = 0; i < n; ++i) {
            if (cs[i] == '?') {
                cs[i] = (char) (t[j++] + 'a');
            }
        }
        return new String(cs);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3081ReplaceQuestionMarksInStringToMinimizeItsValue`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `minimizeStringValue`。各语言的实现编号见第 11 节。

`python3 run.py --id 3081 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3081 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `v + 1` 改为 `v`，漏掉了一次偏移。本地样例 1 的参数为 `["???"]`，修改后得到 `"aaa"`，参考结果为 `"abc"`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。 |
| Java 2 · Python 2 | 贪心 | 时间复杂度：O(n + ／\Sigma／log ／\Sigma／)，其中 n 为 s 的长度，／\Sigma／ 为字符集合的大小，本题字符均为小写字母，所以 ／\Sigma／=26。 空间复杂度：O(n + ／\Sigma／)，或者 O(／\Sigma／)，如果可以像 C++ 那样原地修改的话。 |
| Java 3 | 计数表 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 3 | 贪心, 计数排序 | 时间 O(n + n * 26)，空间 O(26) |
| C++ 2 | 贪心, 计数排序, 堆 | 时间 O(n + n * log(26))，空间 O(26) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列** 与 **贪心**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列 · 补充实现</summary>

```python
class Solution:
    def minimizeStringValue(self, s: str) -> str:
        cnt = Counter(s)
        pq = [(cnt[c], c) for c in ascii_lowercase]
        heapify(pq)
        t = []
        for _ in range(s.count("?")):
            v, c = pq[0]
            t.append(c)
            heapreplace(pq, (v + 1, c))
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        t.sort()
        cs = list(s)
        j = 0
        for i, c in enumerate(s):
            if c == "?":
                cs[i] = t[j]
                j += 1
        return "".join(cs)
```

</details>

<details>
<summary>贪心</summary>

- 时间复杂度：$O(nlog n + nlog |\Sigma|)$，其中 $n$ 为 $s$ 的长度，$|\Sigma|$ 为字符集合的大小，本题字符均为小写字母，所以 $|\Sigma|=26$。
- 空间复杂度：$O(n + |\Sigma|)$。

下面介绍更快的做法，时间复杂度可以视作线性。

举例说明。为方便描述，假设字母表只有 $`a'$ 到 $`d'$ 四种字母。

1. 统计每种字母的出现次数 $freq$，假设为 $[6,8,4,2]$。
2. 复制一份 $f = freq$，将 $f$ 从小到大排序，得 $f=[2,4,6,8]$。
3. 设问号的个数 $q=5$。按照方法一的做法，我们实际上要找到一个最小的数 $limit$，把小于 $limit$ 的出现次数改成 $limit$。遍历 $f$ 数组可以计算出，当 $limit=5$ 时，我们可以把 $f$ 中的 $2$ 变成 $5$，把 $4$ 变成 $5$，这一共会消耗 $4$ 个问号。多出的 $extra=1$ 个问号，给到目前出现次数不超过 $limit$ 的最小字母，即 $`c'$。
4. 按照上述做法，创建一个数组 $target$，作为替换完所有问号后，每种字母的出现次数。
5. 遍历字符串 $s$，比较 $freq$ 和 $target$ 来替换字母。

</details>

<details>
<summary>计数表</summary>

完整实现位于本题的 Java 文件。返回处 `return new String(str)` 给出了这一版最终取值的位置。

</details>

<details>
<summary>贪心, 计数排序</summary>

完整实现位于本题的 Python 文件。返回处 `return "".join(result)` 给出了这一版最终取值的位置。

</details>

<details>
<summary>贪心, 计数排序, 堆</summary>

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minimizeStringValue` using the Python version. With `s="???", cs=["a","b","c"]`, the expression `''.join(cs)` returns `"abc"`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [358 K 距离间隔重排字符串](<LT_0358_堆与TopK_K_距离间隔重排字符串.md>) | 同一专题。比较「K 距离间隔重排字符串」的贪心 + 哈希表 + 优先队列（大根堆）与本题的贪心 + 优先队列各自维护什么状态。 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 同一专题。比较「根据字符出现频率排序」的哈希表 + 排序与本题的贪心 + 优先队列各自维护什么状态。 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的贪心 + 优先队列各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的贪心 + 优先队列各自维护什么状态。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/replace-question-marks-in-string-to-minimize-its-value/) · [美国站](https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/) · [官方正文未核实](https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3081.Replace%20Question%20Marks%20in%20String%20to%20Minimize%20Its%20Value/README.md) · [Java2 / Python2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/126/c/README.md) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3081_replace_question_marks_in_string_to_minimize_its_value/Solution.java) · [C++2 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/replace-question-marks-in-string-to-minimize-its-value.cpp)

公司样本命中 Amazon。F 频率 4.74，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>
