# LT_0460_数据结构设计_LFU_缓存

[Java（3 解）](<java/LT0460LFUCache.java>) · [Python（3 解）](<python/lt0460_lfu_cache.py>) · [C++（3 解）](<cpp/LT0460LFUCache.cpp>)

全局 **#0265 / 2000** · **53.04 分** · 困难 · 14_数据结构设计 / 01_缓存与版本索引

中国站 460 · 美国站 460 · LFU Cache · 设计、哈希表、链表、双向链表

[中国站](https://leetcode.cn/problems/lfu-cache/) · [美国站](https://leetcode.com/problems/lfu-cache/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

请你为 最不经常使用（LFU） 缓存算法设计并实现数据结构。

实现 LFUCache 类：

LFUCache(int capacity) - 用数据结构的容量 capacity 初始化对象
int get(int key) - 如果键 key 存在于缓存中，则获取键的值，否则返回 -1 。
void put(int key, int value) - 如果键 key 已存在，则变更其值；如果键不存在，请插入键值对。当缓存达到其容量 capacity 时，则应该在插入新项之前，移除最不经常使用的项。在此问题中，当存在平局（即两个或更多个键具有相同使用频率）时，应该去除 最久未使用 的键。

为了确定最不常使用的键，可以为缓存中的每个键维护一个 使用计数器 。使用计数最小的键是最久未使用的键。

当一个键首次插入到缓存中时，它的使用计数器被设置为 1 (由于 put 操作)。对缓存中的键执行 get 或 put 操作，使用计数器的值将会递增。

函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。

1 <= capacity <= 10^(4)
0 <= key <= 10^(5)
0 <= value <= 10^(9)
最多调用 2 * 10^(5) 次 get 和 put 方法

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["LFUCache","put","put","get","put","get","get","put","get","get","get"]，参数 [[2],[1,1],[2,2],[1],[3,3],[2],[3],[4,4],[1],[3],[4]]` | `[null,null,null,1,null,-1,3,null,-1,3,4]` |

读取键 1 后，它的频率升到 2，插入键 3 就会淘汰频率为 1 的键 2。再读取键 3 后，键 1 和 3 的频率相同，插入键 4 时淘汰更久没被访问的键 1。

## 03 · 先想一个直接做法

给每个键保存值、访问频率和最后访问时间。缓存满时扫描所有键，先选频率最低的，平频再选时间最早的。

## 04 · 找到瓶颈

每次淘汰都要扫描容量大小的记录。按频率分组，组内按访问新旧排列，再单独维护最小频率，就可以直接取到要淘汰的节点。

## 05 · 推导算法

<details>
<summary>查看推导 · 双哈希表 + 双向链表</summary>

LFU 要在 $O(1)$ 内读写，容量满时淘汰频率最低且最久未用的键。单一哈希表能取值，不能同时维护频率与 LRU 次序。
键到结点的哈希表保证查找； $freq\to$ 双向链表存放同频结点，新结点插到链表头表示最近。另记 $minFreq$，淘汰时删该链表尾。
访问或更新后把结点移到 $freq+1$ 的链表；若原链表空且频率等于 $minFreq$，最小频率加一。新键频率为 $1$，最小频率重置为 $1$。

我们定义两个哈希表，其中：

- 哈希表 $map$：用于存储缓存的键值对，哈希表的键 $key$ 对应到缓存节点 $node$，方便 $O(1)$ 时间内获取缓存节点。
- 哈希表 $freqMap$：用于存储使用频率相同的缓存节点的双向链表，哈希表的键 $freq$ 对应到双向链表 $list$，方便 $O(1)$ 时间内获取使用频率相同的缓存节点的双向链表。

另外，我们还需要维护一个变量 $minFreq$，用于记录当前最小的使用频率，方便 $O(1)$ 时间内获取最小使用频率的缓存节点。

对于 $get(key)$ 操作：

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `(2)` | `capacity=2, min_freq=0, map={}, freq_map={}` | — |
| `put(1, 1)` | `capacity=2, min_freq=1, map={1:Node}` | — |
| `put(2, 2)` | `capacity=2, min_freq=1, map={1:Node,2:Node}` | — |
| `get(1)` | `capacity=2, min_freq=1, map={1:Node,2:Node}` | `1` |
| `put(3, 3)` | `capacity=2, min_freq=1, map={1:Node,3:Node}` | — |
| `get(2)` | `capacity=2, min_freq=1, map={1:Node,3:Node}` | `-1` |
| `get(3)` | `capacity=2, min_freq=2, map={1:Node,3:Node}` | `3` |
| `put(4, 4)` | `capacity=2, min_freq=1, map={3:Node,4:Node}` | — |
| `get(1)` | `capacity=2, min_freq=1, map={3:Node,4:Node}` | `-1` |
| `get(3)` | `capacity=2, min_freq=1, map={3:Node,4:Node}` | `3` |
| `get(4)` | `capacity=2, min_freq=2, map={3:Node,4:Node}` | `4` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

一次成功读取会改变两种次序。先把节点从旧频率链表摘下，再放到新频率链表头部。最低频率组的尾部始终是本轮淘汰候选。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **双哈希表 + 双向链表**。

新键频率为 $1$，最小频率重置为 $1$。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. map、key 满足什么条件可立即得出结果？
2. 更新 map 的键值映射，考虑 key、node
3. 从 freqMap 移除本轮不再需要的元素，考虑 freq
4. 更新 freqMap 的键值映射，考虑 freq、list

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class LFUCache {
    private final Map<Integer, Node> map;
    private final Map<Integer, DoublyLinkedList> freqMap;
    private final int capacity;
    private int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>(capacity, 1);
        freqMap = new HashMap<>();
    }

    public int get(int key) {
        if (capacity == 0) {
            return -1;
        }
        if (/* TODO 1 · map、key 满足什么条件可立即得出结果？ */) {
            return -1;
        }
        Node node = map.get(key);
        incrFreq(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            incrFreq(node);
            return;
        }
        if (map.size() == capacity) {
            DoublyLinkedList list = freqMap.get(minFreq);
            map.remove(list.removeLast().key);
        }
        Node node = new Node(key, value);
        addNode(node);
        /* TODO 2 · 更新 map 的键值映射，考虑 key、node */;
        minFreq = 1;
    }

    private void incrFreq(Node node) {
        int freq = node.freq;
        DoublyLinkedList list = freqMap.get(freq);
        list.remove(node);
        if (list.isEmpty()) {
            /* TODO 3 · 从 freqMap 移除本轮不再需要的元素，考虑 freq */;
            if (freq == minFreq) {
                minFreq++;
            }
        }
        node.freq++;
        addNode(node);
    }

    private void addNode(Node node) {
        int freq = node.freq;
        DoublyLinkedList list = freqMap.getOrDefault(freq, new DoublyLinkedList());
        list.addFirst(node);
        /* TODO 4 · 更新 freqMap 的键值映射，考虑 freq、list */;
    }

    private static class Node {
        int key;
        int value;
        int freq;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    private static class DoublyLinkedList {
        private final Node head;
        private final Node tail;

        public DoublyLinkedList() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);
            head.next = tail;
            tail.prev = head;
        }

        public void addFirst(Node node) {
            node.prev = head;
            node.next = /* TODO 5 · 用 head 推导 node.next 的取值 */;
            head.next.prev = node;
            head.next = node;
        }

        public Node remove(Node node) {
            node.next.prev = /* TODO 6 · 用 node 推导 node.next.prev 的取值 */;
            node.prev.next = node.next;
            node.next = null;
            node.prev = null;
            return node;
        }

        public Node removeLast() {
            return /* TODO 7 · 推导 removeLast 的返回值，考虑 tail */;
        }

        public boolean isEmpty() {
            return /* TODO 8 · 推导 isEmpty 的返回值，考虑 head、tail */;
        }
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 双哈希表 + 双向链表</summary>

```java
class LFUCache {
    private final Map<Integer, Node> map;
    private final Map<Integer, DoublyLinkedList> freqMap;
    private final int capacity;
    private int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>(capacity, 1);
        freqMap = new HashMap<>();
    }

    public int get(int key) {
        if (capacity == 0) {
            return -1;
        }
        if (!map.containsKey(key)) {
            return -1;
        }
        Node node = map.get(key);
        incrFreq(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            incrFreq(node);
            return;
        }
        if (map.size() == capacity) {
            DoublyLinkedList list = freqMap.get(minFreq);
            map.remove(list.removeLast().key);
        }
        Node node = new Node(key, value);
        addNode(node);
        map.put(key, node);
        minFreq = 1;
    }

    private void incrFreq(Node node) {
        int freq = node.freq;
        DoublyLinkedList list = freqMap.get(freq);
        list.remove(node);
        if (list.isEmpty()) {
            freqMap.remove(freq);
            if (freq == minFreq) {
                minFreq++;
            }
        }
        node.freq++;
        addNode(node);
    }

    private void addNode(Node node) {
        int freq = node.freq;
        DoublyLinkedList list = freqMap.getOrDefault(freq, new DoublyLinkedList());
        list.addFirst(node);
        freqMap.put(freq, list);
    }

    private static class Node {
        int key;
        int value;
        int freq;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    private static class DoublyLinkedList {
        private final Node head;
        private final Node tail;

        public DoublyLinkedList() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);
            head.next = tail;
            tail.prev = head;
        }

        public void addFirst(Node node) {
            node.prev = head;
            node.next = head.next;
            head.next.prev = node;
            head.next = node;
        }

        public Node remove(Node node) {
            node.next.prev = node.prev;
            node.prev.next = node.next;
            node.next = null;
            node.prev = null;
            return node;
        }

        public Node removeLast() {
            return remove(tail.prev);
        }

        public boolean isEmpty() {
            return head.next == tail;
        }
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0460LFUCache`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.cache`。题目入口 `LFUCache`。各语言的实现编号见第 11 节。

`python3 run.py --id 460 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 460 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 再按访问次数分桶，每个频率内维护 LRU。

一次成功读取会改变两种次序。先把节点从旧频率链表摘下，再放到新频率链表头部。最低频率组的尾部始终是本轮淘汰候选。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 双哈希表 + 双向链表 | 时间复杂度方面，操作 get 和 put 的时间复杂度都是 O(1)。空间复杂度 O(n)，其中 n 为缓存的容量。 |
| Java 2 · Python 2 · C++ 2 | Doubly 链表 | 时间: 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 枚举所有候选 | 时间: 空间: O(n) |

## 12 · 解法与取舍

先对照 **双哈希表 + 双向链表** 与 **Doubly 链表**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>双哈希表 + 双向链表 · 补充实现</summary>

```python
class NodeV1:
    def __init__(self, key: int, value: int) -> None:
        self.key = key
        self.value = value
        self.freq = 1
        self.prev = None
        self.next = None

class DoublyLinkedListV1:
    def __init__(self) -> None:
        self.head = NodeV1(-1, -1)
        self.tail = NodeV1(-1, -1)
        self.head.next = self.tail
        self.tail.prev = self.head

    def add_first(self, node: NodeV1) -> None:
        node.prev = self.head
        node.next = self.head.next
        self.head.next.prev = node
        self.head.next = node

    def remove(self, node: NodeV1) -> NodeV1:
        node.next.prev = node.prev
        node.prev.next = node.next
        node.next, node.prev = None, None
        return node

    def remove_last(self) -> NodeV1:
        return self.remove(self.tail.prev)

    def is_empty(self) -> bool:
        return self.head.next == self.tail

class LFUCacheV1:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.min_freq = 0
        self.map = defaultdict(NodeV1)
        self.freq_map = defaultdict(DoublyLinkedListV1)

    def get(self, key: int) -> int:
        if self.capacity == 0 or key not in self.map:
            return -1
        node = self.map[key]
        self.incr_freq(node)
        return node.value

    def put(self, key: int, value: int) -> None:
        if self.capacity == 0:
            return
        if key in self.map:
            node = self.map[key]
            node.value = value
            self.incr_freq(node)
            return
        if len(self.map) == self.capacity:
            ls = self.freq_map[self.min_freq]
            node = ls.remove_last()
            self.map.pop(node.key)
        node = NodeV1(key, value)
        self.add_node(node)
        self.map[key] = node
        self.min_freq = 1

    def incr_freq(self, node: NodeV1) -> None:
        freq = node.freq
        ls = self.freq_map[freq]
        ls.remove(node)
        if ls.is_empty():
            self.freq_map.pop(freq)
            if freq == self.min_freq:
                self.min_freq += 1
        node.freq += 1
        self.add_node(node)

    def add_node(self, node: NodeV1) -> None:
        freq = node.freq
        ls = self.freq_map[freq]
        ls.add_first(node)
        self.freq_map[freq] = ls

# Your LFUCacheV1 object will be instantiated and called as such:
# obj = LFUCacheV1(capacity)
# param_1 = obj.get(key)
# obj.put(key,value)
```

</details>

<details>
<summary>Doubly 链表</summary>

To achieve O(1) operations, we need fast access to a key's current node and to the least recently used node inside each frequency group. We use a hash map from frequency to a doubly linked list of cache nodes, and a separate key-to-node map for direct access. Each linked list maintains recency order within one frequency bucket, so the head is the eviction candidate for ties. We also track the current minimum frequency to quickly find which list to evict from.

</details>

<details>
<summary>枚举所有候选</summary>

An LFU (Least Frequently Used) cache evicts the element that has been accessed the fewest times. When there's a tie in frequency, we evict the least recently used among them. The simplest approach stores each key's value, frequency, and a timestamp. On eviction, we scan all entries to find the one with the minimum frequency (and earliest timestamp for ties).

</details>

## 13 · 面试追问

**最低频率组因一次访问变空时，为什么 minFreq 只加一就够了？**

<details>
<summary>展开参考思路</summary>

刚刚被访问的节点马上会进入频率加一的组，保证这个组非空。以前没有更低频率的节点，旧组又已经清空，因此新最小值恰好增加一。

</details>

## 14 · 英文回答

> I map each key to a node and each frequency to a doubly linked list ordered by recency. A hit moves the node to the front of the next frequency list. Eviction removes the tail of the minimum-frequency list.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [146 LRU 缓存](<LT_0146_数据结构设计_LRU_缓存.md>) | 哈希定位加双向链表维护最近使用顺序 |
| [432 全 O(1) 的数据结构](<../02_容器与交互设计/LT_0432_数据结构设计_全_O(1)_的数据结构.md>) | 双向计数桶连接相邻频率，单个键每次只增减一 |
| [981 基于时间的键值存储](<LT_0981_数据结构设计_基于时间的键值存储.md>) | 每个键保存按时间排序的历史，查找最后一个不晚于查询的值 |
| [1146 快照数组](<LT_1146_数据结构设计_快照数组.md>) | 按下标保存版本变更记录，snap 只推进版本号 |
| [716 最大栈](<../02_容器与交互设计/LT_0716_数据结构设计_最大栈.md>) | 双向链表 + 有序集合：除普通栈的入出栈与读顶外，还要 O(1) 或接近对数地读最大、并删除最近的那个最大值。仅用一个栈无法在中间删元；两个栈能取最大，却不能按节点摘除。   双向链表保持入栈顺序，任意节点都可以 O(1) 拆掉； |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/lfu-cache/) · [美国站](https://leetcode.com/problems/lfu-cache/) · [中文官方正文](https://leetcode.cn/problems/lfu-cache/solutions/lfuhuan-cun-by-leetcode-solution/)

官方正文列出 方法一：哈希表 + 平衡二叉树、方法二：双哈希表。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0460.LFU%20Cache/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lfu-cache.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 23.59，B 覆盖 12.45，C 官方清单 0.0，T 迁移 15.0，E 学习成本 2.0。

</details>
