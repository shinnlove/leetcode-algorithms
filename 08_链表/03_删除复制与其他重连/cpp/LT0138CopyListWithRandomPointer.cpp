// LeetCode 138 · 随机链表的复制 / Copy List with Random Pointer · Medium
// 08_链表 / 03_删除复制与其他重连 · 全局 #74
// https://leetcode.cn/problems/copy-list-with-random-pointer/
// 哈希表 + 模拟、模拟（空间优化）、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0138.Copy%20List%20with%20Random%20Pointer/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/138.%20Copy%20List%20with%20Random%20Pointer
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 模拟
// 复制带随机指针的链表。随机指针可能指向任意节点或空，先复制 $next$ 再复制 $random$ 时，目标节点可能尚未建出。 $n≤ 1000$。 第一遍沿 $next$ 建新链，并用哈希表记下原节点到副本的映射；第二遍按映射接好 $random$。 我们可以定义一个虚拟头节点 $dummy$，用一个指针 $tail$ 指向虚拟头节点，然后遍历链表，将链表中的每个节点都复制一份，并将每个节点及其复制节点的对应关系存储在哈希表 $d$ 中，同时连接好复制节点的 $next$ 指针。 接下来再遍历链表，根据哈希表中存储的对应关系，将复制节点的 $random$ 指针连接好。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0138.Copy%20List%20with%20Random%20Pointer/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* next;
    Node* random;

    Node(int _val) {
        val = _val;
        next = NULL;
        random = NULL;
    }
};
*/

class Solution {
public:
    Node* copyRandomList(Node* head) {
        Node* dummy = new Node(0);
        Node* tail = dummy;
        unordered_map<Node*, Node*> d;
        for (Node* cur = head; cur; cur = cur->next) {
            Node* node = new Node(cur->val);
            tail->next = node;
            tail = node;
            d[cur] = node;
        }
        for (Node* cur = head; cur; cur = cur->next) {
            d[cur]->random = cur->random ? d[cur->random] : nullptr;
        }
        return dummy->next;
    }
};
}

// 解法 2 · 模拟（空间优化）
// 方法一的哈希表是 $O(n)$ 空间。把每个副本插在原节点后面，原节点与副本在链上相邻， $random$ 的对应关系变为 $cur.random.next$。拆链后得到复制链表，不再需要哈希表。 在方法一中，我们使用了额外的哈希表来存储原节点和复制节点的对应关系，我们也可以不使用额外的空间，具体做法如下： 1. 遍历原链表，对于每个节点，复制一个新节点并将其插入到原节点和原节点的下一个节点之间。 2. 再次遍历链表，根据原节点的 $random$ 指针，设置新节点的 $random$ 指针。 3. 最后将链表拆分为原链表和复制链表。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0138.Copy%20List%20with%20Random%20Pointer/README.md
namespace method2 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* next;
    Node* random;

    Node(int _val) {
        val = _val;
        next = NULL;
        random = NULL;
    }
};
*/

class Solution {
public:
    Node* copyRandomList(Node* head) {
        if (!head) {
            return nullptr;
        }
        Node* cur = head;
        while (cur != nullptr) {
            Node* node = new Node(cur->val);
            node->next = cur->next;
            cur->next = node;
            cur = node->next;
        }
        cur = head;
        while (cur != nullptr) {
            cur->next->random = cur->random == nullptr ? nullptr : cur->random->next;
            cur = cur->next->next;
        }
        cur = head;
        Node* ans = head->next;
        while (cur->next != nullptr) {
            Node* node = cur->next;
            cur->next = node->next;
            cur = node;
        }
        return ans;
    }
};
}

// 解法 3 · 哈希计数
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/138.%20Copy%20List%20with%20Random%20Pointer
namespace method3 {
class Solution {
 public:
  Node* copyRandomList(Node* head) {
    if (head == nullptr)
      return nullptr;
    if (const auto it = map.find(head); it != map.cend())
      return it->second;

    Node* newNode = new Node(head->val);
    map[head] = newNode;
    newNode->next = copyRandomList(head->next);
    newNode->random = copyRandomList(head->random);
    return newNode;
  }

 private:
  unordered_map<Node*, Node*> map;
};
}

using Solution = method1::Solution;
