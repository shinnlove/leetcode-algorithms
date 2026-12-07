# LT_0649_栈与队列_Dota2_参议院

[Java（3 解）](<LT0649Dota2Senate.java>) · [Python（3 解）](<lt0649_dota2_senate.py>) · [C++（3 解）](<LT0649Dota2Senate.cpp>)

全局 **#0343 / 2000** · **48.85 分** · 中等 · 06_栈与队列 / 01_栈队列与解析

中国站 649 · 美国站 649 · Dota2 Senate · 贪心、队列、字符串

## 题意与边界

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

输入 `["RD"]` → `"Radiant"`

输入 `["RDD"]` → `"Dire"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 队列 + 模拟 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为参议员的数量。 |
| Java 2 · Python 2 · C++ 2 | 贪心 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 枚举所有候选 | 时间: O(n ^ 2) 空间: O(n) |

### 队列 + 模拟

参议员按顺序行使「禁止下一名对方」的权利，直到一方清空。直接在字符串里反复删人，最坏接近平方。
两队下标分别入队。队首较小者先手，把对方弹出，自己下标加 $n$ 回到队尾表示下一轮。一队空即胜。

我们创建两个队列 $qr$ 和 $qd$，分别记录天辉和夜魇阵营的参议员的下标。然后我们开始进行模拟，每一轮各从队首取出一位参议员，然后根据他的阵营进行不同的操作：

- 如果天辉阵营的参议员编号小于夜魇阵营的参议员编号，那么该天辉阵营的参议员就可以将夜魇阵营的参议员票权永久取消，我们将天辉阵营的参议员的下标加 $n$ 后重新放回队尾，表示该参议员会参与下一轮的投票。
- 如果夜魇阵营的参议员编号小于天辉阵营的参议员编号，那么该夜魇阵营的参议员就可以将天辉阵营的参议员票权永久取消，我们将夜魇阵营的参议员的下标加 $n$ 后重新放回队尾，表示该参议员会参与下一轮的投票。

最后当队列中只剩一种阵营的参议员时，该阵营的参议员获胜。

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

### 贪心

We can track pending bans using a single counter. When we encounter a Radiant senator (`R`), they either get banned by a waiting Dire (if `cnt < 0`) or they ban a future Dire senator. Similarly, Dire senators either get banned or ban future Radiant senators. The twist is that when a senator is banned, their surviving opponent is appended to the end to act again in future rounds.

### 枚举所有候选

We can simulate the voting process directly. Each senator, when it's their turn, will ban the next opposing senator in the circular order. We keep iterating through the remaining senators until only one party remains. This approach mirrors the problem's rules exactly but requires repeatedly scanning the list to find and remove opponents.

## 手写时容易漏掉

- 两个队列比较当前回合的行动顺序。

## 三语源码与本地验证

Java 类 `LT0649Dota2Senate`，包名 `com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing`。题目入口 `predictPartyVictory`。每种语言的编号与上表一致。

`python3 run.py --id 649 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [341 扁平化嵌套列表迭代器](<LT_0341_栈与队列_扁平化嵌套列表迭代器.md>) | 惰性展开嵌套列表，hasNext 不得消费元素 |
| [682 棒球比赛](<LT_0682_栈与队列_棒球比赛.md>) | 栈保存有效回合得分 |
| [1209 删除字符串中的所有相邻重复项 II](<LT_1209_栈与队列_删除字符串中的所有相邻重复项_II.md>) | 抵消阈值从二改为 K，栈节点附带计数 |
| [1047 删除字符串中的所有相邻重复项](<LT_1047_栈与队列_删除字符串中的所有相邻重复项.md>) | 相邻相同字符两两抵消 |
| [1700 无法吃午餐的学生数量](<LT_1700_栈与队列_无法吃午餐的学生数量.md>) | 计数：若用队列模拟学生轮转，每次比较队首与栈顶，不匹配则把学生送到队尾，最坏情况下每人反复绕圈，实现冗长且依赖顺序。   注意到三明治顺序固定、学生可以任意调位：一旦栈顶种类在剩余学生中为零，后续三明治都无法被取走 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/dota2-senate/) · [美国站](https://leetcode.com/problems/dota2-senate/) · [中文官方正文](https://leetcode.cn/problems/dota2-senate/solutions/dota2-can-yi-yuan-by-leetcode-solution-jb7l/)

官方正文列出 方法一：贪心 + 「循环」队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0649.Dota2%20Senate/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/dota2-senate.md)

公司样本命中 Google、Amazon、Meta。F 频率 8.95，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。
