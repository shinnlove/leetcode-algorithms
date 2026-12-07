# LT_2593_堆与TopK_标记所有元素后数组的分数

[Java（3 解）](<LT2593FindScoreOfAnArrayAfterMarkingAllElements.java>) · [Python（3 解）](<lt2593_find_score_of_an_array_after_marking_all_elements.py>) · [C++（3 解）](<LT2593FindScoreOfAnArrayAfterMarkingAllElements.cpp>)

全局 **#0988 / 2000** · **30.46 分** · 中等 · 09_堆与TopK / 05_优先队列模拟

中国站 2593 · 美国站 2593 · Find Score of an Array After Marking All Elements · 数组、哈希表、排序、模拟、堆（优先队列）

## 题意与边界

给你一个数组 nums ，它包含若干正整数。 

 一开始分数 score = 0 ，请你按照下面算法求出最后分数： 

 
 从数组中选择最小且没有被标记的整数。如果有相等元素，选择下标最小的一个。 
 将选中的整数加到 score 中。 
 标记 被选中元素 ，如果有相邻元素，则同时标记 与它相邻的两个元素 。 
 重复此过程直到数组中所有元素都被标记。 
 

 请你返回执行上述算法后最后的分数。

1 <= nums.length <= 10^(5) 
 1 <= nums[i] <= 10^(6)

输入 `[[2,1,3,4,5,2]]` → `7`

输入 `[[2,3,5,1,3,2]]` → `5`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。 |
| Java 2 · Python 2 · C++ 2 | 排序 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。 |
| Java 3 · Python 3 · C++ 3 | 转换 + 分组循环 | 时间复杂度：O(n)，其中 n 为 nums 的长度。注意代码中的 i 只增不减，所以整个二重循环是 O(n) 的。 空间复杂度：O(1)。仅用到若干额外变量。 |

### 优先队列（小根堆）

反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。
小根堆按 $(\text{值},\text{下标})$ 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次。

我们用一个优先队列维护数组中未被标记的元素，队列中每一项为一个二元组 $(x, i)$，其中 $x$ 和 $i$ 分别表示数组中的元素值和下标，用一个数组 $vis$ 记录数组中的元素是否被标记。

每次从队列中取出最小的元素 $(x, i)$，我们将 $x$ 加入答案，然后标记 $i$ 位置的元素，以及 $i$ 位置的左右相邻元素，即 $i - 1$ 和 $i + 1$ 位置的元素。接下来判断堆顶元素是否被标记，如果被标记则弹出堆顶元素，直到堆顶元素未被标记，或者堆为空。

最后返回答案即可。

```python
class Solution:
    def findScore(self, nums: list[int]) -> int:
        n = len(nums)
        vis = [False] * n
        q = [(x, i) for i, x in enumerate(nums)]
        heapify(q)
        ans = 0
        while q:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            x, i = heappop(q)
            ans += x
            vis[i] = True
            for j in (i - 1, i + 1):
                if 0 <= j < n:
                    vis[j] = True
            while q and vis[q[0][1]]:
                heappop(q)
        return ans
```

### 排序

方法一用堆动态取最小。操作顺序其实就是按 $(\text{值},\text{下标})$ 的静态序，事先排序后依次检查：未被邻域波及则计入并标记左右。避免堆的弹出循环。

我们可以创建一个下标数组 $idx$，其中 $idx[i]=i$，然后我们对数组 $idx$ 按照数组 $nums$ 中的元素值进行排序，如果元素值相同，则按照下标值进行排序。

接下来创建一个长度为 $n+2$ 的数组 $vis$，其中 $vis[i]=false$，表示数组中的元素是否被标记。

我们遍历下标数组 $idx$，对于数组中的每一个下标 $i$，如果 $vis[i + 1]$ 为 $false$，则表示 $i$ 位置的元素未被标记，我们将 $nums[i]$ 加入答案，然后标记 $i$ 位置的元素，以及 $i$ 位置的左右相邻元素，即 $i - 1$ 和 $i + 1$ 位置的元素。继续遍历下标数组 $idx$，直到遍历结束。

最后返回答案即可。

### 转换 + 分组循环

- 时间复杂度：$O(nlog n)$，其中 $n$ 为 $nums$ 的长度。
- 空间复杂度：$O(n)$。

把 $nums$ 视作由若干严格递减子段组成的数组。

例如示例 1 可以看成 $[2,1]+[3]+[4]+[5,2]$，示例 2 可以看成 $[2]+[3]+[5,1]+[3,2]$。

从左到右遍历 $nums$，严格递减子段的最小值 $nums[i]$ 一定可以选，因为它比 $nums[i-1]$ 小，且不会超过 $nums[i+1]$。如果等于 $nums[i+1]$，由于我们是从左到右遍历的，下标也是最小的。

$nums[i]$ 选了，那么这一段左侧的 $nums[i-2],nums[i-4],…$ 就可以一起选了（因为不能选相邻的），且 $nums[i+1]$ 不能选。

于是遍历 $nums$ 就可以算出答案了。

## 手写时容易漏掉

- 优先队列（小根堆）：反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。   小根堆按 (值,下标) 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次。

## 三语源码与本地验证

Java 类 `LT2593FindScoreOfAnArrayAfterMarkingAllElements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.simulation`。题目入口 `findScore`。每种语言的编号与上表一致。

`python3 run.py --id 2593 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2558 从数量最多的堆取走礼物](<LT_2558_堆与TopK_从数量最多的堆取走礼物.md>) | 优先队列（大根堆）：每次把当前最多的一堆礼物改成 \lfloor\sqrt{\,\cdot\,}\rfloor，共 k 次，求剩余总和。每次扫描找最大堆， k,n\le 10^3 尚可，但堆能直接给出当前最大。   大根堆弹出堆顶、压回其平方根（向下取整），重复 k 次后再求和 |
| [1405 最长快乐字符串](<../04_堆辅助贪心/LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [632 最小区间](<../02_多路归并与调度/LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [1424 对角线遍历 II](<../02_多路归并与调度/LT_1424_堆与TopK_对角线遍历_II.md>) | 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-score-of-an-array-after-marking-all-elements/) · [美国站](https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/) · [中文官方正文](https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/editorial/)

官方正文列出 Approach 1: Sorting、Approach 2: Heap、Approach 3: Sliding Window。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2593.Find%20Score%20of%20an%20Array%20After%20Marking%20All%20Elements/README.md) · [C++3 / Java3 / Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/100/c/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 7.56，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。
