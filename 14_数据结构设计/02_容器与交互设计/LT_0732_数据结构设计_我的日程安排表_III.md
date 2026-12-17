# LT_0732_数据结构设计_我的日程安排表_III

[Java（2 解）](<java/LT0732MyCalendarIii.java>) · [Python（2 解）](<python/lt0732_my_calendar_iii.py>) · [C++（2 解）](<cpp/LT0732MyCalendarIii.cpp>)

全局 **#1912 / 2000** · **19.00 分** · 困难 · 14_数据结构设计 / 02_容器与交互设计

中国站 732 · 美国站 732 · My Calendar III · 设计、线段树、二分查找、有序集合、前缀和

[中国站](https://leetcode.cn/problems/my-calendar-iii/) · [美国站](https://leetcode.com/problems/my-calendar-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

当 k 个日程存在一些非空交集时（即, k 个日程包含了一些相同时间），就会产生 k 次预订。

给你一些日程安排 [startTime, endTime) ，请你在每个日程安排添加后，返回一个整数 k ，表示所有先前日程安排会产生的最大 k 次预订。

实现一个 MyCalendarThree 类来存放你的日程安排，你可以一直添加新的日程安排。

MyCalendarThree() 初始化对象。
int book(int startTime, int endTime) 返回一个整数 k ，表示日历中存在的 k 次预订的最大值。

0 <= startTime < endTime <= 10^(9)
每个测试用例，调用 book 函数最多不超过 400 次

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["MyCalendarThree","book","book","book","book","book","book"]，参数 [[],[10,20],[50,60],[10,40],[5,15],[5,10],[25,55]]` | `[null,1,1,2,3,3,3]` |

差分扫描也能做，但每次仍需扫完全部关键点。

## 03 · 先想一个直接做法

每次预订后要返回当前最大重叠次数，调用不超过 $400$。

## 04 · 找到瓶颈

差分扫描也能做，但每次仍需扫完全部关键点。与「我的日程 II」相同，这是区间加一后的全局最大覆盖。

## 05 · 推导算法

<details>
<summary>查看推导 · 线段树</summary>

每次预订后要返回当前最大重叠次数，调用不超过 $400$。差分扫描也能做，但每次仍需扫完全部关键点。 与「我的日程 II」相同，这是区间加一后的全局最大覆盖。动态开点线段树维护区间最大值，预订即修改，再查询整段即可。 节点存最大值与懒加标记，值域仍是 $10^9$。单次 $O(log n)$。

**对照 Java 的关键语句**

1. v 是滚动维护的历史最大值。新候选 query(l, r, node.left) 不能改进时保留原值。
2. v 是滚动维护的历史最大值。新候选 query(l, r, node.right) 不能改进时保留原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。第二列按操作推演本例中的逻辑状态。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | 尚无预订 | — |
| `book(10, 20)` | [10,20) 重叠 1 次 | `1` |
| `book(50, 60)` | 两个区间互不相交 | `1` |
| `book(10, 40)` | [10,20) 重叠 2 次 | `2` |
| `book(5, 15)` | [10,15) 重叠 3 次 | `3` |
| `book(5, 10)` | [5,10) 变为 2 次，峰值仍为 3 | `3` |
| `book(25, 55)` | [25,40) 变为 2 次，峰值仍为 3 | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

与「我的日程 II」相同，这是区间加一后的全局最大覆盖。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **线段树**。

v 是滚动维护的历史最大值。新候选 query(l, r, node.left) 不能改进时保留原值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、l、r 如何比较？注意等号归哪一侧
2. 确定进入 modify 的下一组参数，留意 l、r、v
3. 补全递归参数和返回值，考虑 l、r、root
4. node、l、r 满足什么条件可立即得出结果？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Node {
    Node left;
    Node right;
    int l;
    int r;
    int mid;
    int v;
    int add;
    public Node(int l, int r) {
        this.l = l;
        this.r = r;
        this.mid = (l + r) >> 1;
    }
}

class SegmentTree {
    private Node root = new Node(1, (int) 1e9 + 1);

    public SegmentTree() {
    }

    public void modify(int l, int r, int v) {
        modify(l, r, v, root);
    }

    public void modify(int l, int r, int v, Node node) {
        if (l > r) {
            return;
        }
        if (/* TODO 1 · node、l、r 如何比较？注意等号归哪一侧 */) {
            node.v += v;
            node.add += v;
            return;
        }
        pushdown(node);
        if (l <= node.mid) {
            /* TODO 2 · 确定进入 modify 的下一组参数，留意 l、r、v */;
        }
        if (r > node.mid) {
            modify(l, r, v, node.right);
        }
        pushup(node);
    }

    public int query(int l, int r) {
        return /* TODO 3 · 补全递归参数和返回值，考虑 l、r、root */;
    }

    public int query(int l, int r, Node node) {
        if (l > r) {
            return 0;
        }
        if (/* TODO 4 · node、l、r 满足什么条件可立即得出结果？ */) {
            return node.v;
        }
        /* TODO 5 · 补全 pushdown 调用，确定 node 的传参方式 */;
        int v = 0;
        if (l <= node.mid) {
            v = /* TODO 6 · 合并子树信息并选择需要的极值 */;
        }
        if (r > node.mid) {
            v = Math.max(v, query(l, r, node.right));
        }
        return v;
    }

    public void pushup(Node node) {
        node.v = Math.max(node.left.v, node.right.v);
    }

    public void pushdown(Node node) {
        if (node.left == null) {
            node.left = new Node(node.l, node.mid);
        }
        if (node.right == null) {
            node.right = new Node(node.mid + 1, node.r);
        }
        if (node.add != 0) {
            Node left = node.left, right = node.right;
            left.add += /* TODO 7 · 用 node 计算这一轮的贡献 */;
            right.add += node.add;
            left.v += node.add;
            right.v += node.add;
            node.add = 0;
        }
    }
}

class MyCalendarThree {
    private SegmentTree tree = new SegmentTree();

    public MyCalendarThree() {
    }

    public int book(int start, int end) {
        tree.modify(start + 1, end, 1);
        return /* TODO 8 · 推导 book 的返回值，考虑 tree */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 线段树</summary>

```java
class Node {
    Node left;
    Node right;
    int l;
    int r;
    int mid;
    int v;
    int add;
    public Node(int l, int r) {
        this.l = l;
        this.r = r;
        this.mid = (l + r) >> 1;
    }
}

class SegmentTree {
    private Node root = new Node(1, (int) 1e9 + 1);

    public SegmentTree() {
    }

    public void modify(int l, int r, int v) {
        modify(l, r, v, root);
    }

    public void modify(int l, int r, int v, Node node) {
        if (l > r) {
            return;
        }
        if (node.l >= l && node.r <= r) {
            node.v += v;
            node.add += v;
            return;
        }
        pushdown(node);
        if (l <= node.mid) {
            modify(l, r, v, node.left);
        }
        if (r > node.mid) {
            modify(l, r, v, node.right);
        }
        pushup(node);
    }

    public int query(int l, int r) {
        return query(l, r, root);
    }

    public int query(int l, int r, Node node) {
        if (l > r) {
            return 0;
        }
        if (node.l >= l && node.r <= r) {
            return node.v;
        }
        pushdown(node);
        int v = 0;
        if (l <= node.mid) {
            v = Math.max(v, query(l, r, node.left));
        }
        if (r > node.mid) {
            v = Math.max(v, query(l, r, node.right));
        }
        return v;
    }

    public void pushup(Node node) {
        node.v = Math.max(node.left.v, node.right.v);
    }

    public void pushdown(Node node) {
        if (node.left == null) {
            node.left = new Node(node.l, node.mid);
        }
        if (node.right == null) {
            node.right = new Node(node.mid + 1, node.r);
        }
        if (node.add != 0) {
            Node left = node.left, right = node.right;
            left.add += node.add;
            right.add += node.add;
            left.v += node.add;
            right.v += node.add;
            node.add = 0;
        }
    }
}

class MyCalendarThree {
    private SegmentTree tree = new SegmentTree();

    public MyCalendarThree() {
    }

    public int book(int start, int end) {
        tree.modify(start + 1, end, 1);
        return tree.query(1, (int) 1e9 + 1);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0732MyCalendarIii`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `MyCalendarThree`。各语言的实现编号见第 11 节。

`python3 run.py --id 732 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 732 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `l > r`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　数组删除中间元素后，后面的下标会改变。若用末尾元素补位，记得同步更新被移动元素的位置记录。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 线段树 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示日程安排的数量。 |
| Java 2 · Python 2 · C++ 2 | 有序集合 | 时间 O(nlog n)，空间 O(n) |

## 12 · 解法与取舍

先对照 **线段树** 与 **有序集合**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>线段树 · 补充实现</summary>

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

</details>

<details>
<summary>有序集合</summary>

完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「729 我的日程安排表 I」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「我的日程安排表 I」的有序集合，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I would trace `book` on one instance of `MyCalendarThree`. Which fields have to survive the call? The next operation must see the updated state.

> I keep track of which candidates are still possible. Each comparison must narrow the search even when only two candidates remain.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [729 我的日程安排表 I](<../../12_区间与扫描线/03_日程与动态区间/LT_0729_区间与扫描线_我的日程安排表_I.md>) | 题面列出的相似题。对照「我的日程安排表 I」的有序集合，观察输入条件与返回值的变化。 |
| [731 我的日程安排表 II](<../../12_区间与扫描线/03_日程与动态区间/LT_0731_区间与扫描线_我的日程安排表_II.md>) | 题面列出的相似题。对照「我的日程安排表 II」的差分，观察输入条件与返回值的变化。 |
| [2424 最长上传前缀](<LT_2424_数据结构设计_最长上传前缀.md>) | 同一专题。比较「最长上传前缀」的模拟与本题的线段树各自维护什么状态。 |
| [3508 设计路由器](<LT_3508_数据结构设计_设计路由器.md>) | 同一专题。比较「设计路由器」的哈希表 + 队列 + 二分查找与本题的线段树各自维护什么状态。 |
| [3369 设计数组统计跟踪器](<LT_3369_数据结构设计_设计数组统计跟踪器.md>) | 同一专题。比较「设计数组统计跟踪器」的队列 + 哈希表 + 有序集合与本题的线段树各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/my-calendar-iii/) · [美国站](https://leetcode.com/problems/my-calendar-iii/) · [中文官方正文](https://leetcode.cn/problems/my-calendar-iii/solutions/wo-de-ri-cheng-an-pai-biao-iii-by-leetco-9rif/)

官方正文列出 方法一：差分数组、方法二：线段树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0732.My%20Calendar%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/732.%20My%20Calendar%20III)

公司样本命中 Google。F 频率 4.70，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>
