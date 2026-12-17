# LT_0146_数据结构设计_LRU_缓存

[Java（3 解）](<java/LT0146LRUCache.java>) · [Python（3 解）](<python/lt0146_lru_cache.py>) · [C++（3 解）](<cpp/LT0146LRUCache.cpp>)

全局 **#0004 / 2000** · **90.63 分** · 中等 · 14_数据结构设计 / 01_缓存与版本索引

中国站 146 · 美国站 146 · LRU Cache · 设计、哈希表、链表、双向链表

[中国站](https://leetcode.cn/problems/lru-cache/) · [美国站](https://leetcode.com/problems/lru-cache/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

请你设计并实现一个满足 LRU (最近最少使用) 缓存 约束的数据结构。

实现 LRUCache 类：

LRUCache(int capacity) 以 正整数 作为容量 capacity 初始化 LRU 缓存
int get(int key) 如果关键字 key 存在于缓存中，则返回关键字的值，否则返回 -1 。
void put(int key, int value) 如果关键字 key 已经存在，则变更其数据值 value ；如果不存在，则向缓存中插入该组 key-value 。如果插入操作导致关键字数量超过 capacity ，则应该 逐出 最久未使用的关键字。

函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。

1 <= capacity <= 3000
0 <= key <= 10000
0 <= value <= 10^(5)
最多调用 2 * 10^(5) 次 get 和 put

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["LRUCache","put","put","get","put","get","put","get","get","get"]，参数 [[2],[1,1],[2,2],[1],[3,3],[2],[4,4],[1],[3],[4]]` | `[null,null,null,1,null,-1,null,-1,3,4]` |

容量为 2，写入键 1、2 后又读取 1，最近访问顺序变成 [1,2]。插入 3 淘汰 2，读取 2 未命中不会改变顺序，再插入 4 就淘汰 1。最后读 3、4 仍命中。

## 03 · 先想一个直接做法

用一个列表按最近访问时间排列。命中时找到旧位置，把该项挪到最前面，超出容量时删除末项。

## 04 · 找到瓶颈

找到列表中的键、从中间移走一项都可能耗时与容量成正比。只建一张键值表又无法直接知道谁最久未使用。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表 + 双向链表</summary>

$get$ / $put$ 都要 $O(1)$，淘汰最久未使用的键。哈希表能 $O(1)$ 查找，但不能单独维护使用顺序；数组或单向链表移动节点是 $O(n)$。调用次数达 $2× 10^5$。
哈希表存键到节点，双向链表按「最近使用在头、最久在尾」排列。访问或更新时把节点摘下再插到头部；容量满时删掉尾部前驱。查找与调整指针都是 $O(1)$。

我们可以用“哈希表”和“双向链表”实现一个 LRU 缓存。

- 哈希表：用于存储 key 和对应的节点位置。
- 双向链表：用于存储节点数据，按照访问时间排序。

当访问一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。这样就能保证链表尾部存储的就是最近最久未使用的节点，当节点数量大于缓存最大空间时就淘汰链表尾部的节点。

当插入一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。如果不存在，我们首先检查缓存是否已满，如果已满，则删除链表尾部的节点，将新的节点插入链表头部。

**对照 Java 的关键语句**

1. 表负责按键找到节点，双向链表负责把最近访问的节点移到表头。
2. 已有节点先脱链再放回头部，这次访问不新增键。
3. 尾哨兵之前的真实节点最久没有被访问，淘汰时还要删掉哈希索引。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `(2)` | `链表键序=[], size=0, capacity=2, cache={}` | — |
| `put(1, 1)` | `链表键序=[1], size=1, capacity=2, cache={1:节点(键=1,1)}` | — |
| `put(2, 2)` | `链表键序=[2,1], size=2, capacity=2, cache={1:节点(键=1,1),2:节点(键=2,2)}` | — |
| `get(1)` | `链表键序=[1,2], size=2, capacity=2, cache={1:节点(键=1,1),2:节点(键=2,2)}` | `1` |
| `put(3, 3)` | `链表键序=[3,1], size=2, capacity=2, cache={1:节点(键=1,1),3:节点(键=3,3)}` | — |
| `get(2)` | `链表键序=[3,1], size=2, capacity=2, cache={1:节点(键=1,1),3:节点(键=3,3)}` | `-1` |
| `put(4, 4)` | `链表键序=[4,3], size=2, capacity=2, cache={3:节点(键=3,3),4:节点(键=4,4)}` | — |
| `get(1)` | `链表键序=[4,3], size=2, capacity=2, cache={3:节点(键=3,3),4:节点(键=4,4)}` | `-1` |
| `get(3)` | `链表键序=[3,4], size=2, capacity=2, cache={3:节点(键=3,3),4:节点(键=4,4)}` | `3` |
| `get(4)` | `链表键序=[4,3], size=2, capacity=2, cache={3:节点(键=3,3),4:节点(键=4,4)}` | `4` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

让 Map 的值直接指向双向链表结点。头尾各放一个哨兵，所有真实结点都有前驱和后继，移动结点只需局部改指针。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表 + 双向链表**。

表负责按键找到节点，双向链表负责把最近访问的节点移到表头。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 什么情况说明 key 从未插入或已被淘汰？
2. 在改变最近使用顺序前，先解除原来的链接
3. 把命中节点移到最近使用的位置
4. 记入新节点，再判断是否超过容量

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Node {
    int key, val;
    Node prev, next;

    Node() {
    }

    Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class LRUCache {
    private int size;
    private int capacity;
    private Node head = new Node();
    private Node tail = new Node();
    private Map<Integer, Node> cache = new HashMap<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (/* TODO 1 · 什么情况说明 key 从未插入或已被淘汰？ */) {
            return -1;
        }
        Node node = cache.get(key);
        /* TODO 2 · 在改变最近使用顺序前，先解除原来的链接 */;
        /* TODO 3 · 把命中节点移到最近使用的位置 */;
        return node.val;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            removeNode(node);
            node.val = value;
            addToHead(node);
        } else {
            Node node = new Node(key, value);
            cache.put(key, node);
            addToHead(node);
            if (/* TODO 4 · 记入新节点，再判断是否超过容量 */) {
                node = /* TODO 5 · 两个哨兵之间，谁最久没被使用？ */;
                /* TODO 6 · 同步删除映射，注意使用被淘汰节点的键 */;
                removeNode(node);
                --size;
            }
        }
    }

    private void removeNode(Node node) {
        node.prev.next = /* TODO 7 · 让前一个节点绕开被删节点 */;
        node.next.prev = node.prev;
    }

    private void addToHead(Node node) {
        node.next = /* TODO 8 · 把原先的第一个真实节点接到新节点后面 */;
        node.prev = head;
        head.next = node;
        node.next.prev = node;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表 + 双向链表</summary>

```java
class Node {
    int key, val;
    Node prev, next;

    Node() {
    }

    Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class LRUCache {
    private int size;
    private int capacity;
    private Node head = new Node();
    private Node tail = new Node();
    private Map<Integer, Node> cache = new HashMap<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }
        Node node = cache.get(key);
        removeNode(node);
        addToHead(node);
        return node.val;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            removeNode(node);
            node.val = value;
            addToHead(node);
        } else {
            Node node = new Node(key, value);
            cache.put(key, node);
            addToHead(node);
            if (++size > capacity) {
                node = tail.prev;
                cache.remove(node.key);
                removeNode(node);
                --size;
            }
        }
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next = node;
        node.next.prev = node;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0146LRUCache`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.cache`。题目入口 `LRUCache`。各语言的实现编号见第 11 节。

`python3 run.py --id 146 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 146 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 哈希定位加双向链表维护最近使用顺序。
- get 命中也算最近使用；更新已有 key 不增加容量；淘汰尾部真实节点时同步删除 map 中的映射。

让 Map 的值直接指向双向链表结点。头尾各放一个哨兵，所有真实结点都有前驱和后继，移动结点只需局部改指针。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 双向链表 | 时间复杂度 O(1)，空间复杂度 O(capacity)。 |
| Java 2 · Python 2 · C++ 2 | 线性维护最近访问顺序 | 时间: O(n) for each put() and get() operation. 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 有序时间戳索引淘汰最旧项 | 容量 C。Java/C++ 单次 O(log C)，空间 O(C)。Python 堆惰性删除并定期重建，均摊 O(log C)，空间 O(C)。 |

## 12 · 解法与取舍

先对照 **哈希表 + 双向链表** 与 **线性维护最近访问顺序**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 + 双向链表 · 补充实现</summary>

```python
class NodeV1:
    def __init__(self, key: int = 0, val: int = 0):
        self.key = key
        self.val = val
        self.prev = None
        self.next = None

class LRUCacheV1:
    def __init__(self, capacity: int):
        self.size = 0
        self.capacity = capacity
        self.cache = {}
        self.head = NodeV1()
        self.tail = NodeV1()
        self.head.next = self.tail
        self.tail.prev = self.head

    def get(self, key: int) -> int:
        if key not in self.cache:
            return -1
        node = self.cache[key]
        self.remove_node(node)
        self.add_to_head(node)
        return node.val

    def put(self, key: int, value: int) -> None:
        if key in self.cache:
            node = self.cache[key]
            self.remove_node(node)
            node.val = value
            self.add_to_head(node)
        else:
            node = NodeV1(key, value)
            self.cache[key] = node
            self.add_to_head(node)
            self.size += 1
            if self.size > self.capacity:
                node = self.tail.prev
                self.cache.pop(node.key)
                self.remove_node(node)
                self.size -= 1

    def remove_node(self, node):
        node.prev.next = node.next
        node.next.prev = node.prev

    def add_to_head(self, node):
        node.next = self.head.next
        node.prev = self.head
        self.head.next = node
        node.next.prev = node

# Your LRUCacheV1 object will be instantiated and called as such:
# obj = LRUCacheV1(capacity)
# param_1 = obj.get(key)
# obj.put(key,value)
```

</details>

<details>
<summary>线性维护最近访问顺序</summary>

We store all `(key, value)` pairs in a list.
To follow LRU (Least Recently Used) behavior:

- Whenever we access a key, we move it to the end of the list (most recently used).
- When inserting a new key:
 - If the key already exists → update its value and move it to the end.
 - If the cache is full → remove the first element (least recently used).
 - Then add the new key at the end.

</details>

<details>
<summary>有序时间戳索引淘汰最旧项</summary>

每次命中或写入都给键盖上严格递增的时间戳。最早的有效时间戳对应淘汰对象。Python 允许同键留有旧堆项，超出容量常数倍时按活跃键重建。

</details>

## 13 · 面试追问

**容量为 1，连续写入两次同一个键，会把最新值挤掉吗？**

<details>
<summary>展开参考思路</summary>

不会。第二次写入应更新原结点并移到头部，元素个数保持为 1。只有插入全新键才递增 size 并检查是否需要淘汰。

</details>

## 14 · 英文回答

> The map points to list nodes. A cache hit moves the node to the front, and eviction removes the node just before the tail sentinel from both structures.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [460 LFU 缓存](<LT_0460_数据结构设计_LFU_缓存.md>) | 再按访问次数分桶，每个频率内维护 LRU |
| [981 基于时间的键值存储](<LT_0981_数据结构设计_基于时间的键值存储.md>) | 每个键保存按时间排序的历史，查找最后一个不晚于查询的值 |
| [432 全 O(1) 的数据结构](<../02_容器与交互设计/LT_0432_数据结构设计_全_O(1)_的数据结构.md>) | 双向计数桶连接相邻频率，单个键每次只增减一 |
| [716 最大栈](<../02_容器与交互设计/LT_0716_数据结构设计_最大栈.md>) | 双向链表 + 有序集合：除普通栈的入出栈与读顶外，还要 O(1) 或接近对数地读最大、并删除最近的那个最大值。仅用一个栈无法在中间删元；两个栈能取最大，却不能按节点摘除。   双向链表保持入栈顺序，任意节点都可以 O(1) 拆掉； |
| [380 O(1) 时间插入、删除和获取随机元素](<../02_容器与交互设计/LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 数组支持随机下标，哈希支持定位，删除与末尾交换 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/lru-cache/) · [美国站](https://leetcode.com/problems/lru-cache/) · [中文官方正文](https://leetcode.cn/problems/lru-cache/solutions/lruhuan-cun-ji-zhi-by-leetcode-solution/)

官方正文列出 方法一：哈希表 + 双向链表、如果 key 存在，先通过哈希表定位，再移到头部、添加进哈希表、删除哈希表中对应的项、如果 key 存在，先通过哈希表定位，再修改 value，并移到头部。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0146.LRU%20Cache/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lru-cache.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、ByteDance。F 频率 40.38，B 覆盖 14.25，C 官方清单 17.0，T 迁移 15.0，E 学习成本 4.0。

</details>
