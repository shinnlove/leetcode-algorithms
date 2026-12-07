# LT_0732_数据结构设计_我的日程安排表_III

[Java（2 解）](<LT0732MyCalendarIii.java>) · [Python（2 解）](<lt0732_my_calendar_iii.py>) · [C++（2 解）](<LT0732MyCalendarIii.cpp>)

全局 **#1912 / 2000** · **19.00 分** · 困难 · 14_数据结构设计 / 02_容器与交互设计

中国站 732 · 美国站 732 · My Calendar III · 设计、线段树、二分查找、有序集合、前缀和

## 题意与边界

当 k 个日程存在一些非空交集时（即, k 个日程包含了一些相同时间），就会产生 k 次预订。 

 给你一些日程安排 [startTime, endTime) ，请你在每个日程安排添加后，返回一个整数 k ，表示所有先前日程安排会产生的最大 k 次预订。 

 实现一个 MyCalendarThree 类来存放你的日程安排，你可以一直添加新的日程安排。 

 
 MyCalendarThree() 初始化对象。 
 int book(int startTime, int endTime) 返回一个整数 k ，表示日历中存在的 k 次预订的最大值。

0 <= startTime < endTime <= 10^(9) 
 每个测试用例，调用 book 函数最多不超过 400 次

输入 `[["MyCalendarThree","book","book","book","book","book","book"],[[],[10,20],[50,60],[10,40],[5,15],[5,10],[25,55]]]` → `[null,1,1,2,3,3,3]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 线段树 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示日程安排的数量。 |
| Java 2 · Python 2 · C++ 2 | 有序集合 | 时间 O(nlog n)，空间 O(n) |

### 线段树

每次预订后要返回当前最大重叠次数，调用不超过 $400$。差分扫描也能做，但每次仍需扫完全部关键点。 与「我的日程 II」相同，这是区间加一后的全局最大覆盖。动态开点线段树维护区间最大值，预订即修改，再查询整段即可。 节点存最大值与懒加标记，值域仍是 $10^9$。单次 $O(log n)$。

```python
class NodeV1:
    def __init__(self, l, r):
        self.left = None
        self.right = None
        self.l = l
        self.r = r
        self.mid = (l + r) >> 1
        self.v = 0
        self.add = 0


class SegmentTreeV1:
    def __init__(self):
        self.root = NodeV1(1, int(1e9 + 1))

    def modify(self, l: int, r: int, v: int, node: NodeV1 = None):
        if l > r:
            return
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            node.v += v
            node.add += v
            return
        self.pushdown(node)
        if l <= node.mid:
            self.modify(l, r, v, node.left)
        if r > node.mid:
            self.modify(l, r, v, node.right)
        self.pushup(node)

    def query(self, l: int, r: int, node: NodeV1 = None) -> int:
        if l > r:
            return 0
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            return node.v
        self.pushdown(node)
        v = 0
        if l <= node.mid:
            v = max(v, self.query(l, r, node.left))
        if r > node.mid:
            v = max(v, self.query(l, r, node.right))
        return v

    def pushup(self, node: NodeV1):
        node.v = max(node.left.v, node.right.v)

    def pushdown(self, node: NodeV1):
        if node.left is None:
            node.left = NodeV1(node.l, node.mid)
        if node.right is None:
            node.right = NodeV1(node.mid + 1, node.r)
        if node.add:
            node.left.v += node.add
            node.right.v += node.add
            node.left.add += node.add
            node.right.add += node.add
            node.add = 0


class MyCalendarThreeV1:
    def __init__(self):
        self.tree = SegmentTreeV1()

    def book(self, start: int, end: int) -> int:
        self.tree.modify(start + 1, end, 1)
        return self.tree.query(1, int(1e9 + 1))


# Your MyCalendarThreeV1 object will be instantiated and called as such:
# obj = MyCalendarThreeV1()
# param_1 = obj.book(start,end)
```

### 有序集合

完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT0732MyCalendarIii`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `MyCalendarThree`。每种语言的编号与上表一致。

`python3 run.py --id 732 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [729 我的日程安排表 I](<../../12_区间与扫描线/03_日程与动态区间/LT_0729_区间与扫描线_我的日程安排表_I.md>) | 题面列出的相似题。对照「我的日程安排表 I」的有序集合，观察输入条件与返回值的变化。 |
| [731 我的日程安排表 II](<../../12_区间与扫描线/03_日程与动态区间/LT_0731_区间与扫描线_我的日程安排表_II.md>) | 题面列出的相似题。对照「我的日程安排表 II」的差分，观察输入条件与返回值的变化。 |
| [2424 最长上传前缀](<LT_2424_数据结构设计_最长上传前缀.md>) | 同一专题。比较「最长上传前缀」的模拟与本题的线段树各自维护什么状态。 |
| [3508 设计路由器](<LT_3508_数据结构设计_设计路由器.md>) | 同一专题。比较「设计路由器」的哈希表 + 队列 + 二分查找与本题的线段树各自维护什么状态。 |
| [3369 设计数组统计跟踪器](<LT_3369_数据结构设计_设计数组统计跟踪器.md>) | 同一专题。比较「设计数组统计跟踪器」的队列 + 哈希表 + 有序集合与本题的线段树各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/my-calendar-iii/) · [美国站](https://leetcode.com/problems/my-calendar-iii/) · [中文官方正文](https://leetcode.cn/problems/my-calendar-iii/solutions/wo-de-ri-cheng-an-pai-biao-iii-by-leetco-9rif/)

官方正文列出 方法一：差分数组、方法二：线段树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0732.My%20Calendar%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/732.%20My%20Calendar%20III)

公司样本命中 Google。F 频率 4.70，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。
