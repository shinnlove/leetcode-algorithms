# LT_0146_数据结构设计_LRU_缓存

[Java（3 解）](<LT0146LRUCache.java>) · [Python（3 解）](<lt0146_lru_cache.py>) · [C++（3 解）](<LT0146LRUCache.cpp>)

全局 **#0004 / 2000** · **90.63 分** · 中等 · 14_数据结构设计 / 01_缓存与版本索引

中国站 146 · 美国站 146 · LRU Cache · 设计、哈希表、链表、双向链表

## 题意与边界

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

输入 `[["LRUCache","put","put","get","put","get","put","get","get","get"],[[2],[1,1],[2,2],[1],[3,3],[2],[4,4],[1],[3],[4]]]` → `[null,null,null,1,null,-1,null,-1,3,4]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 双向链表 | 时间复杂度 O(1)，空间复杂度 O(capacity)。 |
| Java 2 · Python 2 · C++ 2 | 线性维护最近访问顺序 | 时间: O(n) for each put() and get() operation. 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 有序时间戳索引淘汰最旧项 | 容量 C。Java/C++ 单次 O(log C)，空间 O(C)。Python 堆惰性删除并定期重建，均摊 O(log C)，空间 O(C)。 |

### 哈希表 + 双向链表

$get$ / $put$ 都要 $O(1)$，淘汰最久未使用的键。哈希表能 $O(1)$ 查找，但不能单独维护使用顺序；数组或单向链表移动节点是 $O(n)$。调用次数达 $2× 10^5$。
哈希表存键到节点，双向链表按「最近使用在头、最久在尾」排列。访问或更新时把节点摘下再插到头部；容量满时删掉尾部前驱。查找与调整指针都是 $O(1)$。

我们可以用“哈希表”和“双向链表”实现一个 LRU 缓存。

- 哈希表：用于存储 key 和对应的节点位置。
- 双向链表：用于存储节点数据，按照访问时间排序。

当访问一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。这样就能保证链表尾部存储的就是最近最久未使用的节点，当节点数量大于缓存最大空间时就淘汰链表尾部的节点。

当插入一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。如果不存在，我们首先检查缓存是否已满，如果已满，则删除链表尾部的节点，将新的节点插入链表头部。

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

### 线性维护最近访问顺序

We store all `(key, value)` pairs in a list. 
To follow LRU (Least Recently Used) behavior:

- Whenever we access a key, we move it to the end of the list (most recently used).
- When inserting a new key:
 - If the key already exists → update its value and move it to the end.
 - If the cache is full → remove the first element (least recently used).
 - Then add the new key at the end.

### 有序时间戳索引淘汰最旧项

每次命中或写入都给键盖上严格递增的时间戳。最早的有效时间戳对应淘汰对象。Python 允许同键留有旧堆项，超出容量常数倍时按活跃键重建。

## 手写时容易漏掉

- 哈希定位加双向链表维护最近使用顺序。
- get 命中也算最近使用；更新已有 key 不增加容量；淘汰尾部真实节点时同步删除 map 中的映射。

## 三语源码与本地验证

Java 类 `LT0146LRUCache`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.cache`。题目入口 `LRUCache`。每种语言的编号与上表一致。

`python3 run.py --id 146 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [460 LFU 缓存](<LT_0460_数据结构设计_LFU_缓存.md>) | 再按访问次数分桶，每个频率内维护 LRU |
| [981 基于时间的键值存储](<LT_0981_数据结构设计_基于时间的键值存储.md>) | 每个键保存按时间排序的历史，查找最后一个不晚于查询的值 |
| [432 全 O(1) 的数据结构](<../02_容器与交互设计/LT_0432_数据结构设计_全_O(1)_的数据结构.md>) | 双向计数桶连接相邻频率，单个键每次只增减一 |
| [716 最大栈](<../02_容器与交互设计/LT_0716_数据结构设计_最大栈.md>) | 双向链表 + 有序集合：除普通栈的入出栈与读顶外，还要 O(1) 或接近对数地读最大、并删除最近的那个最大值。仅用一个栈无法在中间删元；两个栈能取最大，却不能按节点摘除。   双向链表保持入栈顺序，任意节点都可以 O(1) 拆掉； |
| [380 O(1) 时间插入、删除和获取随机元素](<../02_容器与交互设计/LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 数组支持随机下标，哈希支持定位，删除与末尾交换 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/lru-cache/) · [美国站](https://leetcode.com/problems/lru-cache/) · [中文官方正文](https://leetcode.cn/problems/lru-cache/solutions/lruhuan-cun-ji-zhi-by-leetcode-solution/)

官方正文列出 方法一：哈希表 + 双向链表、如果 key 存在，先通过哈希表定位，再移到头部、添加进哈希表、删除哈希表中对应的项、如果 key 存在，先通过哈希表定位，再修改 value，并移到头部。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0146.LRU%20Cache/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lru-cache.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、ByteDance。F 频率 40.38，B 覆盖 14.25，C 官方清单 17.0，T 迁移 15.0，E 学习成本 4.0。
