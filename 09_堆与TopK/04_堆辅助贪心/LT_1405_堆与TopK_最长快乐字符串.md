# LT_1405_堆与TopK_最长快乐字符串

[Java（3 解）](<java/LT1405LongestHappyString.java>) · [Python（3 解）](<python/lt1405_longest_happy_string.py>) · [C++（3 解）](<cpp/LT1405LongestHappyString.cpp>)

全局 **#1039 / 2000** · **29.73 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 1405 · 美国站 1405 · Longest Happy String · 贪心、字符串、堆（优先队列）

[中国站](https://leetcode.cn/problems/longest-happy-string/) · [美国站](https://leetcode.com/problems/longest-happy-string/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

如果字符串中不含有任何 'aaa' ， 'bbb' 或 'ccc' 这样的字符串作为子串，那么该字符串就是一个「快乐字符串」。

给你三个整数 a ， b ， c ，请你返回 任意一个 满足下列全部条件的字符串 s ：

s 是一个尽可能长的快乐字符串。
s 中 最多 有 a 个字母 'a' 、 b 个字母 'b' 、 c 个字母 'c' 。
s 中只含有 'a' 、 'b' 、 'c' 三种字母。

如果不存在这样的字符串 s ，请返回一个空字符串 "" 。

0 <= a, b, c <= 100
a + b + c > 0

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `a = 1, b = 1, c = 7` | `"ccaccbcc"` |
| 2 | `a = 7, b = 1, c = 0` | `"aabaa"` |

对照这两组输入时，先固定相同的 `b`，再观察其余参数如何影响判断。

## 03 · 先想一个直接做法

每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。

## 04 · 找到瓶颈

没有其他字符时必须结束，不能非法续接。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列</summary>

每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。

贪心，优先选择剩余最多的字符，通过优先队列或排序，确保每次选到的字符都是剩余最多的（为了避免出现连续 3 个一样的字符，一些情况需要选择剩余第二多的字符）。

**对照 Java 的关键语句**

1. 每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。
2. next 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
3. 样例 1 中，观察本行执行后 pq 的变化（节选）  [[99,5],[98,1]] → [[99,3]]。
4. cur 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `a = 1, b = 1, c = 7`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `heappush(h, [-a, 'a'])` | `h=[], a=1` | `h=[[-1,"a"]]` |
| `heappush(h, [-b, 'b'])` | `h=[[-1,"a"]], b=1` | `h=[[-1,"a"],[-1,"b"]]` |
| `ans.append(cur[1])` | `cur[1]="c", ans=[]` | `ans=["c"]` |
| `ans.append(nxt[1])` | `nxt[1]="a", ans=["c","c"]` | `ans=["c","c","a"]` |
| `ans.append(cur[1])` | `cur[1]="c", ans=["c","c","a","c"]` | `ans=["c","c","a","c","c"]` |
| `ans.append(nxt[1])` | `nxt[1]="b", ans=["c","c","a","c","c"]` | `ans=["c","c","a","c","c","b"]` |
| 判断 `len(h) == 0` | `h=[], a=1, b=1` | `True` |
| 返回 `''.join(ans)` | `a=1, b=1, c=7` | `"ccaccbcc"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列**。

每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. pq 满足什么边界关系才继续循环？
2. pq 满足什么条件后可提前终止？
3. 向 sb 追加本轮生成的内容，检查 next
4. next 如何比较？注意等号归哪一侧

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String longestDiverseString(int a, int b, int c) {
        Queue<int[]> pq = new PriorityQueue<>((x, y) -> y[1] - x[1]);
        if (a > 0) {
            pq.offer(new int[] {'a', a});
        }
        if (b > 0) {
            pq.offer(new int[] {'b', b});
        }
        if (c > 0) {
            pq.offer(new int[] {'c', c});
        }

        StringBuilder sb = new StringBuilder();
        while (/* TODO 1 · pq 满足什么边界关系才继续循环？ */) {
            int[] cur = pq.poll();
            int n = sb.length();
            if (n >= 2 && sb.codePointAt(n - 1) == cur[0] && sb.codePointAt(n - 2) == cur[0]) {
                if (/* TODO 2 · pq 满足什么条件后可提前终止？ */) {
                    break;
                }

                int[] next = pq.poll();
                /* TODO 3 · 向 sb 追加本轮生成的内容，检查 next */;
                if (/* TODO 4 · next 如何比较？注意等号归哪一侧 */) {
                    /* TODO 5 · 更新 next[1]，判断该处应增加还是减少 */;
                    pq.offer(next);
                }
                /* TODO 6 · 向 pq 放入下一个候选，考虑 cur */;
            } else {
                sb.append((char) cur[0]);
                if (/* TODO 7 · cur 如何比较？注意等号归哪一侧 */) {
                    cur[1]--;
                    pq.offer(cur);
                }
            }
        }
        return sb.toString();
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列</summary>

```java
class Solution {
    public String longestDiverseString(int a, int b, int c) {
        Queue<int[]> pq = new PriorityQueue<>((x, y) -> y[1] - x[1]);
        if (a > 0) {
            pq.offer(new int[] {'a', a});
        }
        if (b > 0) {
            pq.offer(new int[] {'b', b});
        }
        if (c > 0) {
            pq.offer(new int[] {'c', c});
        }

        StringBuilder sb = new StringBuilder();
        while (pq.size() > 0) {
            int[] cur = pq.poll();
            int n = sb.length();
            if (n >= 2 && sb.codePointAt(n - 1) == cur[0] && sb.codePointAt(n - 2) == cur[0]) {
                if (pq.size() == 0) {
                    break;
                }

                int[] next = pq.poll();
                sb.append((char) next[0]);
                if (next[1] > 1) {
                    next[1]--;
                    pq.offer(next);
                }
                pq.offer(cur);
            } else {
                sb.append((char) cur[0]);
                if (cur[1] > 1) {
                    cur[1]--;
                    pq.offer(cur);
                }
            }
        }
        return sb.toString();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1405LongestHappyString`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `longestDiverseString`。各语言的实现编号见第 11 节。

`python3 run.py --id 1405 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1405 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接。

**改错一处会怎样？** 在 Python 解法 1 中，把 `c > 0` 改为 `c >= 0`，两边相等时这个条件会从假变真。本地样例 2 的参数为 `[7,1,0]`，修改后得到 `"aabaacaa"`，参考结果为 `"aabaa"`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列 | 总字符数N=a+b+c，堆最多3项，时间O(N)，辅助空间O(1)，输出O(N)。 |
| Java 2 · Python 2 · C++ 2 | 贪心 (递归) | 时间: O(n) 空间: |
| Java 3 · Python 3 · C++ 3 | 贪心 | 时间: O(n) 空间: |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列** 与 **贪心 (递归)**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列 · 补充实现</summary>

```python
class Solution:
    def longestDiverseString(self, a: int, b: int, c: int) -> str:
        h = []
        if a > 0:
            heappush(h, [-a, 'a'])
        if b > 0:
            heappush(h, [-b, 'b'])
        if c > 0:
            heappush(h, [-c, 'c'])

        ans = []
        while len(h) > 0:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            cur = heappop(h)
            if len(ans) >= 2 and ans[-1] == cur[1] and ans[-2] == cur[1]:
                if len(h) == 0:
                    break
                nxt = heappop(h)
                ans.append(nxt[1])
                if -nxt[0] > 1:
                    nxt[0] += 1
                    heappush(h, nxt)
                heappush(h, cur)
            else:
                ans.append(cur[1])
                if -cur[0] > 1:
                    cur[0] += 1
                    heappush(h, cur)

        return ''.join(ans)
```

</details>

<details>
<summary>贪心 (递归)</summary>

We can express the greedy logic recursively. At each step, we sort the characters by count (keeping the largest first) and decide how many of the most frequent character to use. If the most frequent character still dominates after using two of it, we insert one of the second character to break it up. Then we recurse on the reduced counts.

</details>

<details>
<summary>贪心</summary>

A "happy" string has no three consecutive identical characters. To maximize length, we should greedily use the most abundant character whenever possible. However, if we just used the same character twice in a row, we must switch to a different one to avoid three in a row. By always picking the character with the highest remaining count (that we're allowed to use), we maximize our chances of using all characters.

</details>

## 13 · 面试追问

**把条件换成「767 重构字符串」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

当前最高频字符不能与上一个相同，用堆或隔位填充

</details>

## 14 · 英文回答

> I’ll walk through one step of `longestDiverseString` using the Python version. With `h=[], a=1, b=1`, the condition `len(h) == 0` evaluates to `True`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [767 重构字符串](<LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [2558 从数量最多的堆取走礼物](<../05_优先队列模拟/LT_2558_堆与TopK_从数量最多的堆取走礼物.md>) | 优先队列（大根堆）：每次把当前最多的一堆礼物改成 \lfloor\sqrt{\,\cdot\,}\rfloor，共 k 次，求剩余总和。每次扫描找最大堆， k,n\le 10^3 尚可，但堆能直接给出当前最大。   大根堆弹出堆顶、压回其平方根（向下取整），重复 k 次后再求和 |
| [632 最小区间](<../02_多路归并与调度/LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [2593 标记所有元素后数组的分数](<../05_优先队列模拟/LT_2593_堆与TopK_标记所有元素后数组的分数.md>) | 优先队列（小根堆）：反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。   小根堆按 (值,下标) 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次 |
| [1424 对角线遍历 II](<../02_多路归并与调度/LT_1424_堆与TopK_对角线遍历_II.md>) | 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/longest-happy-string/) · [美国站](https://leetcode.com/problems/longest-happy-string/) · [中文官方正文](https://leetcode.cn/problems/longest-happy-string/solutions/zui-chang-kuai-le-zi-fu-chuan-by-leetcod-5nde/)

官方正文列出 方法一：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1405.Longest%20Happy%20String/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-happy-string.md)

公司样本命中 Google、Amazon、TikTok。F 频率 7.58，B 覆盖 9.15，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。

</details>
