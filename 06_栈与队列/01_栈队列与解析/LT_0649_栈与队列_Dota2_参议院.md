# LT_0649_栈与队列_Dota2_参议院

[Java（3 解）](<java/LT0649Dota2Senate.java>) · [Python（3 解）](<python/lt0649_dota2_senate.py>) · [C++（3 解）](<cpp/LT0649Dota2Senate.cpp>)

全局 **#0343 / 2000** · **48.85 分** · 中等 · 06_栈与队列 / 01_栈队列与解析

中国站 649 · 美国站 649 · Dota2 Senate · 贪心、队列、字符串

[中国站](https://leetcode.cn/problems/dota2-senate/) · [美国站](https://leetcode.com/problems/dota2-senate/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

Dota2 的世界里有两个阵营： Radiant （天辉）和 Dire （夜魇）

Dota2 参议院由来自两派的参议员组成。现在参议院希望对一个 Dota2 游戏里的改变作出决定。他们以一个基于轮为过程的投票进行。在每一轮中，每一位参议员都可以行使两项权利中的 一 项：

剥夺一名参议员的权利 ：一名参议员可以使另一名参议员在本轮及所有后续轮次中失去所有权利。
宣布胜利 ：如果参议员发现有权利投票的参议员都是 同一个阵营的 ，他可以宣布胜利并决定在游戏中的有关变化。

给你一个字符串 senate 代表每个参议员的阵营。字母 'R' 和 'D' 分别代表了 Radiant （天辉）和 Dire （夜魇）。然后，如果有 n 个参议员，给定字符串的大小将是 n 。

以轮为基础的过程从给定顺序的第一个参议员开始到最后一个参议员结束。这一过程将持续到投票结束。所有失去权利的参议员将在过程中被跳过。

假设每一位参议员都足够聪明，会为自己的政党做出最好的策略，你需要预测哪一方最终会宣布胜利并在 Dota2 游戏中决定改变。输出应该是 "Radiant" 或 "Dire" 。

n == senate.length
1 <= n <= 10^(4)
senate[i] 为 'R' 或 'D'

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `senate = "RD"` | `"Radiant"` |
| 2 | `senate = "RDD"` | `"Dire"` |

队首较小者先手，把对方弹出，自己下标加 $n$ 回到队尾表示下一轮。

## 03 · 先想一个直接做法

参议员按顺序行使「禁止下一名对方」的权利，直到一方清空。直接在字符串里反复删人，最坏接近平方。

## 04 · 找到瓶颈

两队下标分别入队。

## 05 · 推导算法

<details>
<summary>查看推导 · 队列 + 模拟</summary>

参议员按顺序行使「禁止下一名对方」的权利，直到一方清空。直接在字符串里反复删人，最坏接近平方。
两队下标分别入队。队首较小者先手，把对方弹出，自己下标加 $n$ 回到队尾表示下一轮。一队空即胜。

我们创建两个队列 $qr$ 和 $qd$，分别记录天辉和夜魇阵营的参议员的下标。然后我们开始进行模拟，每一轮各从队首取出一位参议员，然后根据他的阵营进行不同的操作：

- 如果天辉阵营的参议员编号小于夜魇阵营的参议员编号，那么该天辉阵营的参议员就可以将夜魇阵营的参议员票权永久取消，我们将天辉阵营的参议员的下标加 $n$ 后重新放回队尾，表示该参议员会参与下一轮的投票。
- 如果夜魇阵营的参议员编号小于天辉阵营的参议员编号，那么该夜魇阵营的参议员就可以将天辉阵营的参议员票权永久取消，我们将夜魇阵营的参议员的下标加 $n$ 后重新放回队尾，表示该参议员会参与下一轮的投票。

最后当队列中只剩一种阵营的参议员时，该阵营的参议员获胜。

**对照 Java 的关键语句**

1. 参议员按顺序行使「禁止下一名对方」的权利，直到一方清空。直接在字符串里反复删人，最坏接近平方。 两队下标分别入队。队首较小者先手，把对方弹出，自己下标加 n 回到队尾表示下一轮。一队空即胜。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `senate = "RD"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `c == 'R'` | `c="R", senate="RD"` | `True` |
| `qr.append(i)` | `i=0, qr=[]` | `qr=[0]` |
| `qd.append(i)` | `i=1, qd=[]` | `qd=[1]` |
| 判断 `qr[0] < qd[0]` | `qr[0]=0, qd[0]=1, senate="RD"` | `True` |
| `qr.append(qr[0] + n)` | `qr[0]=0, n=2` | `qr=[0,2]` |
| `qr.popleft()` | `qr=[0,2]` | `qr=[2]` |
| `qd.popleft()` | `qd=[1]` | `qd=[]` |
| 返回 `'Radiant' if qr else 'Dire'` | `senate="RD", qr=[2]` | `"Radiant"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

两个队列比较当前回合的行动顺序。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **队列 + 模拟**。

参议员按顺序行使「禁止下一名对方」的权利，直到一方清空。直接在字符串里反复删人，最坏接近平方。 两队下标分别入队。队首较小者先手，把对方弹出，自己下标加 n 回到队尾表示下一轮。一队空即胜。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. senate、i 应满足哪种字符匹配条件？
2. 向 qd 放入下一个候选，考虑 i
3. qr、qd 满足什么条件时还有元素可处理？
4. 区分两种返回情况，检查 qr

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Deque<Integer> qr = new ArrayDeque<>();
        Deque<Integer> qd = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (/* TODO 1 · senate、i 应满足哪种字符匹配条件？ */) {
                qr.offer(i);
            } else {
                /* TODO 2 · 向 qd 放入下一个候选，考虑 i */;
            }
        }
        while (/* TODO 3 · qr、qd 满足什么条件时还有元素可处理？ */) {
            if (qr.peek() < qd.peek()) {
                qr.offer(qr.peek() + n);
            } else {
                qd.offer(qd.peek() + n);
            }

            qr.poll();
            qd.poll();
        }
        return /* TODO 4 · 区分两种返回情况，检查 qr */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 队列 + 模拟</summary>

```java
class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Deque<Integer> qr = new ArrayDeque<>();
        Deque<Integer> qd = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (senate.charAt(i) == 'R') {
                qr.offer(i);
            } else {
                qd.offer(i);
            }
        }
        while (!qr.isEmpty() && !qd.isEmpty()) {
            if (qr.peek() < qd.peek()) {
                qr.offer(qr.peek() + n);
            } else {
                qd.offer(qd.peek() + n);
            }

            qr.poll();
            qd.poll();
        }
        return qr.isEmpty() ? "Dire" : "Radiant";
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0649Dota2Senate`，包名 `com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing`。题目入口 `predictPartyVictory`。各语言的实现编号见第 11 节。

`python3 run.py --id 649 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 649 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 两个队列比较当前回合的行动顺序。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 队列 + 模拟 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为参议员的数量。 |
| Java 2 · Python 2 · C++ 2 | 贪心 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 枚举所有候选 | 时间: O(n ^ 2) 空间: O(n) |

## 12 · 解法与取舍

先对照 **队列 + 模拟** 与 **贪心**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>队列 + 模拟 · 补充实现</summary>

```python
class Solution:
    def predictPartyVictory(self, senate: str) -> str:
        qr = deque()
        qd = deque()
        for i, c in enumerate(senate):
            if c == "R":
                qr.append(i)
            else:
                qd.append(i)
        n = len(senate)
        while qr and qd:
            if qr[0] < qd[0]:
                qr.append(qr[0] + n)
            else:
                qd.append(qd[0] + n)
            # 从队首取出待扩展状态；新发现的状态从队尾加入。
            qr.popleft()
            qd.popleft()
        return "Radiant" if qr else "Dire"
```

</details>

<details>
<summary>贪心</summary>

We can track pending bans using a single counter. When we encounter a Radiant senator (`R`), they either get banned by a waiting Dire (if `cnt < 0`) or they ban a future Dire senator. Similarly, Dire senators either get banned or ban future Radiant senators. The twist is that when a senator is banned, their surviving opponent is appended to the end to act again in future rounds.

</details>

<details>
<summary>枚举所有候选</summary>

We can simulate the voting process directly. Each senator, when it's their turn, will ban the next opposing senator in the circular order. We keep iterating through the remaining senators until only one party remains. This approach mirrors the problem's rules exactly but requires repeatedly scanning the list to find and remove opponents.

</details>

## 13 · 面试追问

**把条件换成「341 扁平化嵌套列表迭代器」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

惰性展开嵌套列表，hasNext 不得消费元素

</details>

## 14 · 英文回答

> I’ll walk through one step of `predictPartyVictory` using the Python version. With `c="R", senate="RD"`, the condition `c == 'R'` evaluates to `True`.

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [341 扁平化嵌套列表迭代器](<LT_0341_栈与队列_扁平化嵌套列表迭代器.md>) | 惰性展开嵌套列表，hasNext 不得消费元素 |
| [682 棒球比赛](<LT_0682_栈与队列_棒球比赛.md>) | 栈保存有效回合得分 |
| [1209 删除字符串中的所有相邻重复项 II](<LT_1209_栈与队列_删除字符串中的所有相邻重复项_II.md>) | 抵消阈值从二改为 K，栈节点附带计数 |
| [1047 删除字符串中的所有相邻重复项](<LT_1047_栈与队列_删除字符串中的所有相邻重复项.md>) | 相邻相同字符两两抵消 |
| [1700 无法吃午餐的学生数量](<LT_1700_栈与队列_无法吃午餐的学生数量.md>) | 计数：若用队列模拟学生轮转，每次比较队首与栈顶，不匹配则把学生送到队尾，最坏情况下每人反复绕圈，实现冗长且依赖顺序。   注意到三明治顺序固定、学生可以任意调位：一旦栈顶种类在剩余学生中为零，后续三明治都无法被取走 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/dota2-senate/) · [美国站](https://leetcode.com/problems/dota2-senate/) · [中文官方正文](https://leetcode.cn/problems/dota2-senate/solutions/dota2-can-yi-yuan-by-leetcode-solution-jb7l/)

官方正文列出 方法一：贪心 + 「循环」队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0649.Dota2%20Senate/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/dota2-senate.md)

公司样本命中 Google、Amazon、Meta。F 频率 8.95，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>
