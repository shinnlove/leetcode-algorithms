# LT_0460_数据结构设计_LFU_缓存

[Java（3 解）](<LT0460LFUCache.java>) · [Python（3 解）](<lt0460_lfu_cache.py>) · [C++（3 解）](<LT0460LFUCache.cpp>)

全局 **#0265 / 2000** · **53.04 分** · 困难 · 14_数据结构设计 / 01_缓存与版本索引

中国站 460 · 美国站 460 · LFU Cache · 设计、哈希表、链表、双向链表

## 题意与边界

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

输入 `[["LFUCache","put","put","get","put","get","get","put","get","get","get"],[[2],[1,1],[2,2],[1],[3,3],[2],[3],[4,4],[1],[3],[4]]]` → `[null,null,null,1,null,-1,3,null,-1,3,4]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 双哈希表 + 双向链表 | 时间复杂度方面，操作 get 和 put 的时间复杂度都是 O(1)。空间复杂度 O(n)，其中 n 为缓存的容量。 |
| Java 2 · Python 2 · C++ 2 | Doubly 链表 | 时间: 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 枚举所有候选 | 时间: 空间: O(n) |

### 双哈希表 + 双向链表

LFU 要在 $O(1)$ 内读写，容量满时淘汰频率最低且最久未用的键。单一哈希表能取值，不能同时维护频率与 LRU 次序。
键到结点的哈希表保证查找； $freq\to$ 双向链表存放同频结点，新结点插到链表头表示最近。另记 $minFreq$，淘汰时删该链表尾。
访问或更新后把结点移到 $freq+1$ 的链表；若原链表空且频率等于 $minFreq$，最小频率加一。新键频率为 $1$，最小频率重置为 $1$。

我们定义两个哈希表，其中：

- 哈希表 $map$：用于存储缓存的键值对，哈希表的键 $key$ 对应到缓存节点 $node$，方便 $O(1)$ 时间内获取缓存节点。
- 哈希表 $freqMap$：用于存储使用频率相同的缓存节点的双向链表，哈希表的键 $freq$ 对应到双向链表 $list$，方便 $O(1)$ 时间内获取使用频率相同的缓存节点的双向链表。

另外，我们还需要维护一个变量 $minFreq$，用于记录当前最小的使用频率，方便 $O(1)$ 时间内获取最小使用频率的缓存节点。

对于 $get(key)$ 操作：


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

### Doubly 链表

To achieve O(1) operations, we need fast access to a key's current node and to the least recently used node inside each frequency group. We use a hash map from frequency to a doubly linked list of cache nodes, and a separate key-to-node map for direct access. Each linked list maintains recency order within one frequency bucket, so the head is the eviction candidate for ties. We also track the current minimum frequency to quickly find which list to evict from.

### 枚举所有候选

An LFU (Least Frequently Used) cache evicts the element that has been accessed the fewest times. When there's a tie in frequency, we evict the least recently used among them. The simplest approach stores each key's value, frequency, and a timestamp. On eviction, we scan all entries to find the one with the minimum frequency (and earliest timestamp for ties).

## 手写时容易漏掉

- 再按访问次数分桶，每个频率内维护 LRU。

## 三语源码与本地验证

Java 类 `LT0460LFUCache`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.cache`。题目入口 `LFUCache`。每种语言的编号与上表一致。

`python3 run.py --id 460 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [146 LRU 缓存](<LT_0146_数据结构设计_LRU_缓存.md>) | 哈希定位加双向链表维护最近使用顺序 |
| [432 全 O(1) 的数据结构](<../02_容器与交互设计/LT_0432_数据结构设计_全_O(1)_的数据结构.md>) | 双向计数桶连接相邻频率，单个键每次只增减一 |
| [981 基于时间的键值存储](<LT_0981_数据结构设计_基于时间的键值存储.md>) | 每个键保存按时间排序的历史，查找最后一个不晚于查询的值 |
| [1146 快照数组](<LT_1146_数据结构设计_快照数组.md>) | 按下标保存版本变更记录，snap 只推进版本号 |
| [716 最大栈](<../02_容器与交互设计/LT_0716_数据结构设计_最大栈.md>) | 双向链表 + 有序集合：除普通栈的入出栈与读顶外，还要 O(1) 或接近对数地读最大、并删除最近的那个最大值。仅用一个栈无法在中间删元；两个栈能取最大，却不能按节点摘除。   双向链表保持入栈顺序，任意节点都可以 O(1) 拆掉； |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/lfu-cache/) · [美国站](https://leetcode.com/problems/lfu-cache/) · [中文官方正文](https://leetcode.cn/problems/lfu-cache/solutions/lfuhuan-cun-by-leetcode-solution/)

官方正文列出 方法一：哈希表 + 平衡二叉树、方法二：双哈希表。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0460.LFU%20Cache/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lfu-cache.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 23.59，B 覆盖 12.45，C 官方清单 0.0，T 迁移 15.0，E 学习成本 2.0。
