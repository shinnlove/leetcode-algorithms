# LT_0715_高级查询数据结构_Range_模块

[Java（1 解）](<java/LT0715RangeModule.java>) · [Python（1 解）](<python/lt0715_range_module.py>) · [C++（1 解）](<cpp/LT0715RangeModule.cpp>)

全局 **#0686 / 2000** · **35.91 分** · 困难 · 22_高级查询数据结构 / 01_线段树与树状数组

中国站 715 · 美国站 715 · Range Module · 设计、线段树、有序集合

[中国站](https://leetcode.cn/problems/range-module/) · [美国站](https://leetcode.com/problems/range-module/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

Range模块是跟踪数字范围的模块。设计一个数据结构来跟踪表示为 半开区间 的范围并查询它们。

半开区间 [left, right) 表示所有 left <= x < right 的实数 x 。

实现 RangeModule 类:

RangeModule() 初始化数据结构的对象。
void addRange(int left, int right) 添加 半开区间 [left, right) ，跟踪该区间中的每个实数。添加与当前跟踪的数字部分重叠的区间时，应当添加在区间 [left, right) 中尚未跟踪的任何数字到该区间中。
boolean queryRange(int left, int right) 只有在当前正在跟踪区间 [left, right) 中的每一个实数时，才返回 true ，否则返回 false 。
void removeRange(int left, int right) 停止跟踪 半开区间 [left, right) 中当前正在跟踪的每个实数。

1 <= left < right <= 10^(9)
在单个测试用例中，对 addRange 、 queryRange 和 removeRange 的调用总数不超过 10^(4) 次

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["RangeModule","addRange","removeRange","queryRange","queryRange","queryRange"]，参数 [[],[10,20],[14,16],[10,14],[13,15],[16,17]]` | `[null,null,null,true,false,true]` |

覆盖关系是区间加、区间查的经典形态，线段树能在对数时间内处理。

## 03 · 先想一个直接做法

要维护实数轴上半开区间的添加、删除与覆盖查询，端点可达 $10^9$，操作约 $10^4$ 次。若每次把区间拆成列表再线性合并，单次可能扫过大量片段。

## 04 · 找到瓶颈

覆盖关系是区间加、区间查的经典形态，线段树能在对数时间内处理。值域太大不能预先建满整棵树，需要动态开点，并用懒标记把整段赋值下推。

## 05 · 推导算法

<details>
<summary>查看推导 · 线段树</summary>

要维护实数轴上半开区间的添加、删除与覆盖查询，端点可达 $10^9$，操作约 $10^4$ 次。若每次把区间拆成列表再线性合并，单次可能扫过大量片段。
覆盖关系是区间加、区间查的经典形态，线段树能在对数时间内处理。值域太大不能预先建满整棵树，需要动态开点，并用懒标记把整段赋值下推。
节点记录该段是否被完全覆盖。修改时若当前段被询问区间包住，打上添加或删除标记；查询则在完全覆盖时直接返回 $v$，否则下推后左右与起来。单次 $O(log n)$。

根据题目描述，我们需要维护一个区间集合，支持区间的添加、删除和查询操作。对于区间的添加和删除操作，我们可以使用线段树来维护区间集合。

线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 $log(width)$。更新某个元素的值，只需要更新 $log(width)$ 个区间，并且这些区间都包含在一个包含该元素的大区间内。区间修改时，需要使用懒标记保证效率。

**对照 Java 的关键语句**

1. 边界自测  令 left 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
2. 样例 1 中，观察本行执行后 mid 的变化（节选）  500000000 → 250000000 → 125000000 → 62500000。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。第二列按操作推演本例中的逻辑状态。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | 空集合 | — |
| `addRange(10, 20)` | 覆盖 [10,20) | — |
| `removeRange(14, 16)` | 保留 [10,14) 和 [16,20) | — |
| `queryRange(10, 14)` | 左段完整覆盖 | `True` |
| `queryRange(13, 15)` | 中间的 [14,15) 缺失 | `False` |
| `queryRange(16, 17)` | 右段完整覆盖 | `True` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

先添加区间 [2,8)，再移除 [4,6)。想判断整个区间是否仍被覆盖，只检查两端附近够吗？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **线段树**。

边界自测  令 left 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. l、left、r 如何比较？注意等号归哪一侧
2. 确定进入 modify 的下一组参数，留意 left、right、v
3. 补全递归参数和返回值，考虑 left、right、root
4. 补全递归参数和返回值，考虑 v、left、right、l

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Node {
    Node left;
    Node right;
    int add;
    boolean v;
}

class SegmentTree {
    private Node root = new Node();

    public SegmentTree() {
    }

    public void modify(int left, int right, int v) {
        modify(left, right, v, 1, (int) 1e9, root);
    }

    public void modify(int left, int right, int v, int l, int r, Node node) {
        if (/* TODO 1 · l、left、r 如何比较？注意等号归哪一侧 */) {
            node.v = v == 1;
            node.add = v;
            return;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        if (left <= mid) {
            /* TODO 2 · 确定进入 modify 的下一组参数，留意 left、right、v */;
        }
        if (right > mid) {
            modify(left, right, v, mid + 1, r, node.right);
        }
        pushup(node);
    }

    public boolean query(int left, int right) {
        return /* TODO 3 · 补全递归参数和返回值，考虑 left、right、root */;
    }

    public boolean query(int left, int right, int l, int r, Node node) {
        if (l >= left && r <= right) {
            return node.v;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        boolean v = true;
        if (left <= mid) {
            v = /* TODO 4 · 补全递归参数和返回值，考虑 v、left、right、l */;
        }
        if (right > mid) {
            v = v && query(left, right, mid + 1, r, node.right);
        }
        return v;
    }

    public void pushup(Node node) {
        node.v = /* TODO 5 · 用 node 推导 node.v 的取值 */;
    }

    public void pushdown(Node node) {
        if (node.left == null) {
            node.left = new Node();
        }
        if (node.right == null) {
            node.right = new Node();
        }
        if (node.add != 0) {
            node.left.add = /* TODO 6 · 用 node 推导 node.left.add 的取值 */;
            node.right.add = node.add;
            node.left.v = node.add == 1;
            node.right.v = node.add == 1;
            node.add = 0;
        }
    }
}

class RangeModule {
    private SegmentTree tree = new SegmentTree();

    public RangeModule() {
    }

    public void addRange(int left, int right) {
        /* TODO 7 · 补全 modify 调用，确定 left、right 的传参方式 */;
    }

    public boolean queryRange(int left, int right) {
        return /* TODO 8 · 推导 queryRange 的返回值，考虑 tree、left、right */;
    }

    public void removeRange(int left, int right) {
        tree.modify(left, right - 1, -1);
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
    int add;
    boolean v;
}

class SegmentTree {
    private Node root = new Node();

    public SegmentTree() {
    }

    public void modify(int left, int right, int v) {
        modify(left, right, v, 1, (int) 1e9, root);
    }

    public void modify(int left, int right, int v, int l, int r, Node node) {
        if (l >= left && r <= right) {
            node.v = v == 1;
            node.add = v;
            return;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        if (left <= mid) {
            modify(left, right, v, l, mid, node.left);
        }
        if (right > mid) {
            modify(left, right, v, mid + 1, r, node.right);
        }
        pushup(node);
    }

    public boolean query(int left, int right) {
        return query(left, right, 1, (int) 1e9, root);
    }

    public boolean query(int left, int right, int l, int r, Node node) {
        if (l >= left && r <= right) {
            return node.v;
        }
        pushdown(node);
        int mid = (l + r) >> 1;
        boolean v = true;
        if (left <= mid) {
            v = v && query(left, right, l, mid, node.left);
        }
        if (right > mid) {
            v = v && query(left, right, mid + 1, r, node.right);
        }
        return v;
    }

    public void pushup(Node node) {
        node.v = node.left != null && node.left.v && node.right != null && node.right.v;
    }

    public void pushdown(Node node) {
        if (node.left == null) {
            node.left = new Node();
        }
        if (node.right == null) {
            node.right = new Node();
        }
        if (node.add != 0) {
            node.left.add = node.add;
            node.right.add = node.add;
            node.left.v = node.add == 1;
            node.right.v = node.add == 1;
            node.add = 0;
        }
    }
}

class RangeModule {
    private SegmentTree tree = new SegmentTree();

    public RangeModule() {
    }

    public void addRange(int left, int right) {
        tree.modify(left, right - 1, 1);
    }

    public boolean queryRange(int left, int right) {
        return tree.query(left, right - 1);
    }

    public void removeRange(int left, int right) {
        tree.modify(left, right - 1, -1);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0715RangeModule`，包名 `com.shinnlove.springall.algorithm.leetcode.advanced_22.segment`。题目入口 `RangeModule`。各语言的实现编号见第 11 节。

`python3 run.py --id 715 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 715 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 线段树：要维护实数轴上半开区间的添加、删除与覆盖查询，端点可达 10^9，操作约 10^4 次。若每次把区间拆成列表再线性合并，单次可能扫过大量片段。   覆盖关系是区间加、区间查的经典形态，线段树能在对数时间内处理。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 线段树 | 时间复杂度方面，每次操作的时间复杂度为 O(log n)。空间复杂度为 O(m log n)。其中 m 为操作次数，而 n 为数据范围。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>线段树 · 补充实现</summary>

```python
class NodeV1:
    __slots__ = ['left', 'right', 'add', 'v']

    def __init__(self):
        self.left = None
        self.right = None
        self.add = 0
        self.v = False

class SegmentTreeV1:
    __slots__ = ['root']

    def __init__(self):
        self.root = NodeV1()

    def modify(self, left, right, v, l=1, r=int(1e9), node=None):
        if node is None:
            node = self.root
        if l >= left and r <= right:
            if v == 1:
                node.add = 1
                node.v = True
            else:
                node.add = -1
                node.v = False
            return
        self.pushdown(node)
        mid = (l + r) >> 1
        if left <= mid:
            self.modify(left, right, v, l, mid, node.left)
        if right > mid:
            self.modify(left, right, v, mid + 1, r, node.right)
        self.pushup(node)

    def query(self, left, right, l=1, r=int(1e9), node=None):
        if node is None:
            node = self.root
        if l >= left and r <= right:
            return node.v
        self.pushdown(node)
        mid = (l + r) >> 1
        v = True
        if left <= mid:
            v = v and self.query(left, right, l, mid, node.left)
        if right > mid:
            v = v and self.query(left, right, mid + 1, r, node.right)
        return v

    def pushup(self, node):
        node.v = bool(node.left and node.left.v and node.right and node.right.v)

    def pushdown(self, node):
        if node.left is None:
            node.left = NodeV1()
        if node.right is None:
            node.right = NodeV1()
        if node.add:
            node.left.add = node.right.add = node.add
            node.left.v = node.add == 1
            node.right.v = node.add == 1
            node.add = 0

class RangeModuleV1:
    def __init__(self):
        self.tree = SegmentTreeV1()

    def addRange(self, left: int, right: int) -> None:
        self.tree.modify(left, right - 1, 1)

    def queryRange(self, left: int, right: int) -> bool:
        return self.tree.query(left, right - 1)

    def removeRange(self, left: int, right: int) -> None:
        self.tree.modify(left, right - 1, -1)

# Your RangeModuleV1 object will be instantiated and called as such:
# obj = RangeModuleV1()
# obj.addRange(left,right)
# param_2 = obj.queryRange(left,right)
# obj.removeRange(left,right)
```

</details>

## 13 · 面试追问

**把条件换成「57 插入区间」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

输入已排序且不重叠，只需处理插入区间相交段

</details>

## 14 · 英文回答

> I would trace `addRange`, then `removeRange`, then `queryRange` on one instance of `RangeModule`. Which fields have to survive the call? The next operation must see the updated state.

> I keep track of which candidates are still possible. Each comparison must narrow the search even when only two candidates remain.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [57 插入区间](<../../12_区间与扫描线/01_合并插入与交集/LT_0057_区间与扫描线_插入区间.md>) | 输入已排序且不重叠，只需处理插入区间相交段 |
| [56 合并区间](<../../12_区间与扫描线/01_合并插入与交集/LT_0056_区间与扫描线_合并区间.md>) | 合并有交集的区间，维护当前最远右端 |
| [731 我的日程安排表 II](<../../12_区间与扫描线/03_日程与动态区间/LT_0731_区间与扫描线_我的日程安排表_II.md>) | 差分：允许双重预订、禁止三重。端点仍到 10^9，调用 1000 次。若维护每个已订区间再两两查重，需要额外记录双重区间，实现较碎。   覆盖次数随时间的变化可用差分数组描述：起点 +1、终点 -1。扫描有序时间点上的前缀和，一旦超过 2 便拒绝并回滚本次差分 |
| [1288 删除被覆盖区间](<../../12_区间与扫描线/01_合并插入与交集/LT_1288_区间与扫描线_删除被覆盖区间.md>) | 排序：判断区间是否被另一个完全覆盖。按左端升序、左端相同时右端降序排序后，靠前的区间不可能被后面更窄的区间盖住。只需维护已见最大右端：当前右端更大则不被覆盖。排序把二维包含变成一维右端比较 |
| [729 我的日程安排表 I](<../../12_区间与扫描线/03_日程与动态区间/LT_0729_区间与扫描线_我的日程安排表_I.md>) | 有序集合：日程不可重叠，端点可达 10^9，调用约 1000 次。每次与已预订区间线性比较可以通过，但查找插入点更适合有序结构 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/range-module/) · [美国站](https://leetcode.com/problems/range-module/) · [中文官方正文](https://leetcode.cn/problems/range-module/solutions/range-mo-kuai-by-leetcode-solution-4utf/)

官方正文列出 方法一：有序集合 / 有序映射。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0715.Range%20Module/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 12.01，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 2.0。

</details>
